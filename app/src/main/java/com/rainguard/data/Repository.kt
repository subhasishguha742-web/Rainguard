package com.rainguard.data

import android.content.ContentValues
import com.rainguard.engine.Alert
import com.rainguard.engine.HourlyForecast
import com.rainguard.engine.RainSeverity
import com.rainguard.engine.StormSeverity
import java.time.Instant
import java.time.temporal.ChronoUnit

/**
 * Repository over the plain SQLiteOpenHelper. Worker and UI call only this
 * class, never the DB directly. Parameterized queries only.
 * All timestamps stored as UTC epoch seconds.
 */
class Repository(private val db: Db) {

    data class LocationRow(
        val id: Long, val name: String, val lat: Double, val lon: Double,
        val isPrimary: Boolean = false, val isEnabled: Boolean = true
    )

    /** A detected alert plus the id of its row in weather_events. */
    data class TrackedEvent(val alert: Alert, val eventId: Long)

    /** Everything the worker needs after persisting one run. */
    data class RunResult(
        val locationId: Long,
        val tracked: List<TrackedEvent>,
        val severityIncreasedIds: List<Long>,
        val removedEventIds: List<Long>
    )

    // ---------- locations ---------------------------------------------------

    /** One configurable test location. Idempotent on (lat, lon). */
    fun upsertTestLocation(name: String, lat: Double, lon: Double, now: Long): Long {
        val dbw = db.writableDatabase
        val existing = dbw.rawQuery(
            "SELECT id FROM locations WHERE latitude = ? AND longitude = ? LIMIT 1",
            arrayOf(lat.toString(), lon.toString())
        ).use { if (it.moveToFirst()) it.getLong(0) else -1L }
        return if (existing < 0) {
            dbw.insert("locations", null, ContentValues().apply {
                put("name", name); put("latitude", lat); put("longitude", lon)
                put("is_primary", 1); put("is_enabled", 1); put("created_at", now)
            })
        } else {
            dbw.update("locations", ContentValues().apply { put("name", name) },
                "id = ?", arrayOf(existing.toString()))
            existing
        }
    }

    fun primaryLocation(): LocationRow? =
        db.writableDatabase.rawQuery(
            "SELECT id, name, latitude, longitude FROM locations WHERE is_primary = 1 LIMIT 1",
            arrayOf()
        ).use {
            if (!it.moveToFirst()) null
            else LocationRow(it.getLong(0), it.getString(1), it.getDouble(2), it.getDouble(3))
        }

    /** Get location name by id; returns "this location" if not found. */
    fun getLocationName(locationId: Long): String {
        val name = db.writableDatabase.rawQuery(
            "SELECT name FROM locations WHERE id = ?",
            arrayOf(locationId.toString())
        ).use { if (it.moveToFirst()) it.getString(0) else null }
        return name ?: "this location"
    }

    // ---------- snapshots -----------------------------------------------------

    fun lastFetchAt(locationId: Long): Long? =
        db.writableDatabase.rawQuery(
            "SELECT MAX(fetched_at) FROM weather_snapshots WHERE location_id = ?",
            arrayOf(locationId.toString())
        ).use { if (it.moveToFirst()) (if (it.isNull(0)) null else it.getLong(0)) else null }

    /**
     * Replace the whole hourly snapshot set for a location (delete + reinsert
     * in one transaction) — the API response is always the full 3-day range.
     */
    fun saveSnapshots(locationId: Long, fetchedAt: Long, forecasts: List<HourlyForecast>): Int {
        val dbw = db.writableDatabase
        dbw.beginTransaction()
        try {
            dbw.delete("weather_snapshots", "location_id = ?", arrayOf(locationId.toString()))
            val ins = dbw.compileStatement(
                "INSERT INTO weather_snapshots(location_id, forecast_time, fetched_at, temperature, " +
                    "precipitation_probability, precipitation, weather_code, wind_speed, wind_gusts) " +
                    "VALUES(?,?,?,?,?,?,?,?,?)"
            )
            forecasts.forEach { f ->
                ins.clearBindings()
                ins.bindLong(1, locationId)
                ins.bindLong(2, f.time.epochSecond)
                ins.bindLong(3, fetchedAt)
                ins.bindDouble(4, f.temperature)
                if (f.precipitationProbability == null) ins.bindNull(5)
                else ins.bindLong(5, f.precipitationProbability.toLong())
                ins.bindDouble(6, f.precipitation)
                ins.bindLong(7, f.weatherCode.toLong())
                ins.bindDouble(8, f.windSpeed)
                ins.bindDouble(9, f.windGusts)
                ins.executeInsert()
            }
            ins.close()
            dbw.setTransactionSuccessful()
            dbw.endTransaction()
            return forecasts.size
        } finally {
            if (dbw.inTransaction()) dbw.endTransaction()
        }
    }

    /** Snapshot whose forecast hour contains `now` (for the late-detection alert). */
    fun snapshotAt(locationId: Long, now: Long): HourlyForecast? {
        val c = db.writableDatabase.rawQuery(
            "SELECT forecast_time, temperature, precipitation_probability, precipitation, " +
                "weather_code, wind_speed, wind_gusts FROM weather_snapshots " +
                "WHERE location_id = ? AND forecast_time <= ? AND forecast_time > ? " +
                "ORDER BY forecast_time DESC LIMIT 1",
            arrayOf(locationId.toString(), now.toString(), (now - 3600).toString())
        )
        c.use {
            if (!it.moveToFirst()) return null
            return HourlyForecast(
                time = Instant.ofEpochSecond(it.getLong(0)),
                temperature = it.getDouble(1),
                relativeHumidity = 0, // not stored; unused for current-weather alerts
                precipitationProbability = if (it.isNull(2)) null else it.getInt(2),
                precipitation = it.getDouble(3),
                rain = 0.0, showers = 0.0, // not stored; drizzle path falls back to weather_code
                weatherCode = it.getInt(4),
                windSpeed = it.getDouble(5),
                windGusts = it.getDouble(6),
                cape = 0.0 // not stored
            )
        }
    }

    // ---------- events ----------------------------------------------------------

    /**
     * Persist detected alerts. Identity = (location, event_type, time overlap),
     * so a shifted forecast updates the same row instead of creating a new one.
     * Active events that no longer match are marked 'ended' (history kept).
     */
    fun applyDetectedEvents(locationId: Long, now: Long,
                            detected: List<Alert>): RunResult {
        val dbw = db.writableDatabase
        val existing = dbw.rawQuery(
            "SELECT id, event_type, start_time, end_time, severity FROM weather_events " +
                "WHERE location_id = ? AND status = 'active'",
            arrayOf(locationId.toString())
        ).use { list ->
            buildList {
                while (list.moveToNext())
                    add(EventRow(list.getLong(0), list.getString(1), list.getLong(2),
                        list.getLong(3), list.getString(4)))
            }
        }

        val tracked = mutableListOf<TrackedEvent>()
        val increased = mutableListOf<Long>()
        val matched = mutableSetOf<Long>()

        for (a in detected) {
            val match = existing.firstOrNull {
                it.type == a.alertType.name && it.start < a.endTime.epochSecond && it.end > a.startTime.epochSecond
            }
            if (match == null) {
                val id = dbw.insert("weather_events", null,
                    eventValues(locationId, now, a).apply { put("status", "active") })
                tracked += TrackedEvent(a, id)
            } else {
                matched += match.id
                val rowState = dbw.rawQuery(
                    "SELECT start_time, end_time, max_probability, expected_precipitation, " +
                        "severity FROM weather_events WHERE id = ?",
                    arrayOf(match.id.toString())
                ).use { c ->
                    if (!c.moveToFirst()) null
                    else Triple(c.getLong(0), c.getLong(1),
                        Pair(c.getInt(2), Pair(c.getDouble(3), c.getString(4))))
                }
                val changed = rowState == null ||
                    rowState.first != a.startTime.epochSecond ||
                    rowState.second != a.endTime.epochSecond ||
                    rowState.third.first != a.probability ||
                    Math.abs(rowState.third.second.first - a.expectedRainfall) > 1e-6 ||
                    rowState.third.second.second != severityName(a.severity)
                if (changed) {
                    dbw.update("weather_events",
                        eventValues(locationId, now, a).apply { put("status", "active") },
                        "id = ?", arrayOf(match.id.toString()))
                }
                if (rowState?.third?.second?.second?.let { rank(it) < rank(severityName(a.severity)) } == true) {
                    increased += match.id
                }
                tracked += TrackedEvent(a, match.id)
            }
        }

        // Events whose forecast window no longer has the same type: keep history.
        val removed = existing.map { it.id }.filter { it !in matched }
        if (removed.isNotEmpty()) {
            val ph = removed.joinToString(",") { "?" }
            dbw.update("weather_events",
                ContentValues().apply { put("status", "ended"); put("updated_at", now) },
                "id IN ($ph) AND status = 'active'",
                removed.map { it.toString() }.toTypedArray())
        }

        return RunResult(locationId, tracked, increased, removed)
    }

    private data class EventRow(val id: Long, val type: String,
                                val start: Long, val end: Long, val severity: String)

    private fun eventValues(locationId: Long, now: Long, a: Alert) =
        ContentValues().apply {
            put("location_id", locationId)
            put("event_type", a.alertType.name)
            put("start_time", a.startTime.epochSecond)
            put("end_time", a.endTime.epochSecond)
            put("max_probability", a.probability)
            put("expected_precipitation", a.expectedRainfall)
            put("severity", severityName(a.severity))
            put("updated_at", now)
            put("created_at", a.startTime.epochSecond)
        }

    // ---------- alerts (dedupe key: event_id, location_id, alert_type, stage) ---

    /** Upcoming events: active events whose [start_time] is in the future, ordered by start time. */
    data class AlertRow(
        val id: Long, val eventType: String, val severity: String,
        val probability: Int, val expectedRain: Double,
        val startEpoch: Long, val endEpoch: Long, val locationName: String
    )

    /** Get upcoming (un-ended, future) alerts for a location. */
    fun getUpcomingAlerts(locationId: Long): List<AlertRow> =
        db.writableDatabase.rawQuery(
            "SELECT e.id, e.event_type, e.severity, e.max_probability, " +
                "e.expected_precipitation, e.start_time, e.end_time, " +
                "COALESCE(l.name, 'this location') AS location_name " +
                "FROM weather_events e " +
                "LEFT JOIN locations l ON l.id = e.location_id " +
                "WHERE e.location_id = ? AND e.status = 'active' " +
                "AND e.end_time > ? " +
                "ORDER BY e.start_time ASC",
            arrayOf(locationId.toString(), Instant.now().epochSecond.toString())
        ).use {
            buildList {
                while (it.moveToNext()) {
                    add(AlertRow(
                        it.getLong(0),
                        it.getString(1),
                        it.getString(2),
                        it.getInt(3),
                        it.getDouble(4),
                        it.getLong(5),
                        it.getLong(6),
                        it.getString(7)
                    ))
                }
            }
        }

    /** Get ended/processed alerts for a location (history). */
    fun getPastAlerts(locationId: Long): List<AlertRow> =
        db.writableDatabase.rawQuery(
            "SELECT e.id, e.event_type, e.severity, e.max_probability, " +
                "e.expected_precipitation, e.start_time, e.end_time, " +
                "COALESCE(l.name, 'this location') AS location_name " +
                "FROM weather_events e " +
                "LEFT JOIN locations l ON l.id = e.location_id " +
                "WHERE e.location_id = ? AND e.status = 'ended' " +
                "ORDER BY e.end_time DESC",
            arrayOf(locationId.toString())
        ).use {
            buildList {
                while (it.moveToNext()) {
                    add(AlertRow(
                        it.getLong(0),
                        it.getString(1),
                        it.getString(2),
                        it.getInt(3),
                        it.getDouble(4),
                        it.getLong(5),
                        it.getLong(6),
                        it.getString(7)
                    ))
                }
            }
        }

    /**
     * Record a reminder. Returns the row id, or null when a row with the same
     * (event, location, type, stage) already exists — the caller must not send
     * a second notification in that case.
     */
    fun recordAlert(eventId: Long, locationId: Long, alertType: String,
                    stage: String, now: Long): Long? {
        val dbw = db.writableDatabase
        val cur = dbw.rawQuery(
            "SELECT id FROM alerts WHERE event_id = ? AND location_id = ? AND " +
                "alert_type = ? AND reminder_stage = ? LIMIT 1",
            arrayOf(eventId.toString(), locationId.toString(), alertType, stage)
        )
        cur.use {
            if (it.moveToFirst()) return it.getLong(0)
        }
        return dbw.insert("alerts", null, ContentValues().apply {
            put("event_id", eventId)
            put("location_id", locationId)
            put("alert_type", alertType)
            put("reminder_stage", stage)
            put("sent_at", now)
            put("delivery_status", "sent")
        }).takeIf { it >= 0 }
    }

    fun sentStages(eventId: Long, locationId: Long, alertType: String): Set<String> =
        db.writableDatabase.rawQuery(
            "SELECT reminder_stage FROM alerts WHERE event_id = ? AND location_id = ? " +
                "AND alert_type = ?",
            arrayOf(eventId.toString(), locationId.toString(), alertType)
        ).use { buildSet { while (it.moveToNext()) add(it.getString(0)) } }

    // ---------- settings -------------------------------------------------------

    fun monitoringInterval(): Int = settingValue("monitoring_interval", 60)
    fun rainThreshold(): Int = settingValue("rain_threshold", 50)
    fun reminderInterval(): Int = settingValue("reminder_interval", 60)
    fun soundEnabled(): Boolean = settingValue("sound_enabled", 1) == 1
    fun vibrationEnabled(): Boolean = settingValue("vibration_enabled", 1) == 1

    fun setMonitoringInterval(minutes: Int) {
        // Enforce the WorkManager 15-minute floor at the trust boundary.
        val value = minutes.coerceAtLeast(15)
        db.writableDatabase.update(
            "settings",
            ContentValues().apply { put("monitoring_interval", value) },
            "id = 1", null
        )
    }

    fun setRainThreshold(percent: Int) {
        db.writableDatabase.update(
            "settings",
            ContentValues().apply { put("rain_threshold", percent.coerceIn(1, 99)) },
            "id = 1", null
        )
    }

    fun setSoundEnabled(enabled: Boolean) {
        db.writableDatabase.update(
            "settings",
            ContentValues().apply { put("sound_enabled", if (enabled) 1 else 0) },
            "id = 1", null
        )
    }

    fun setVibrationEnabled(enabled: Boolean) {
        db.writableDatabase.update(
            "settings",
            ContentValues().apply { put("vibration_enabled", if (enabled) 1 else 0) },
            "id = 1", null
        )
    }

    /** Save a location with primary/enabled flags. Returns the new row id. */
    fun saveLocation(name: String, lat: Double, lon: Double, isPrimary: Boolean, isEnabled: Boolean, now: Long): Long {
        val dbw = db.writableDatabase
        val existing = dbw.rawQuery(
            "SELECT id FROM locations WHERE latitude = ? AND longitude = ? AND is_primary = 1 LIMIT 1",
            arrayOf(lat.toString(), lon.toString())
        ).use { if (it.moveToFirst()) it.getLong(0) else -1L }

        val values = ContentValues().apply {
            put("name", name)
            put("latitude", lat)
            put("longitude", lon)
            put("is_enabled", if (isEnabled) 1 else 0)
            put("created_at", now)
        }
        return if (existing >= 0) {
            dbw.update("locations", values, "id = ?", arrayOf(existing.toString()))
            existing
        } else {
            dbw.insert("locations", null, values)
        }
    }

    /** Set a location as primary (demotes any existing primary). */
    fun setPrimaryLocation(id: Long, now: Long): Int {
        val dbw = db.writableDatabase
        // Demote all existing primaries
        dbw.update("locations",
            ContentValues().apply { put("is_primary", 0) },
            "is_primary = 1", null)
        // Set this one as primary
        return dbw.update("locations",
            ContentValues().apply { put("is_primary", 1) },
            "id = ?", arrayOf(id.toString()))
    }

    /** Remove a location by id. Returns number of rows deleted. */
    fun removeLocation(id: Long): Int {
        val dbw = db.writableDatabase
        return dbw.delete("locations", "id = ?", arrayOf(id.toString()))
    }

    /** Toggle monitoring for one location. */
    fun setLocationEnabled(id: Long, enabled: Boolean) {
        db.writableDatabase.update("locations",
            ContentValues().apply { put("is_enabled", if (enabled) 1 else 0) },
            "id = ?", arrayOf(id.toString()))
    }

    data class EventInfo(
        val eventType: String, val severity: String, val probability: Int,
        val expectedRain: Double, val startEpoch: Long, val locationName: String
    )

    /** Display row for a notification's event, or null when it no longer exists. */
    fun eventById(id: Long): EventInfo? =
        db.writableDatabase.rawQuery(
            "SELECT e.event_type, e.severity, e.max_probability, e.expected_precipitation, " +
                "e.start_time, COALESCE(l.name, '') FROM weather_events e " +
                "LEFT JOIN locations l ON l.id = e.location_id WHERE e.id = ?" +
                " AND e.status NOT IN ('ended','cancelled')",
            arrayOf(id.toString())
        ).use {
            if (!it.moveToFirst()) null
            else EventInfo(it.getString(0), it.getString(1), it.getInt(2),
                it.getDouble(3), it.getLong(4), it.getString(5))
        }

    /** Get all locations with their primary/enabled status. */
    fun getAllLocations(): List<LocationRow> =
        db.writableDatabase.rawQuery(
            "SELECT id, name, latitude, longitude, is_primary, is_enabled FROM locations",
            arrayOf()
        ).use { c ->
            buildList {
                while (c.moveToNext()) {
                    add(LocationRow(
                        c.getLong(0), c.getString(1), c.getDouble(2), c.getDouble(3),
                        c.getInt(4) == 1, c.getInt(5) == 1
                    ))
                }
            }
        }

    fun setReminderInterval(minutes: Int) {
        val value = minutes.coerceAtLeast(15).coerceAtMost(240)
        db.writableDatabase.update(
            "settings",
            ContentValues().apply { put("reminder_interval", value) },
            "id = 1", null
        )
    }

    private fun settingValue(column: String, fallback: Int): Int =
        db.writableDatabase.rawQuery(
            "SELECT $column FROM settings WHERE id = 1", arrayOf()
        ).use { if (it.moveToFirst()) it.getInt(0) else fallback }

    // ---------- monitor_runs -----------------------------------------------------

    fun startRun(now: Long): Long =
        db.writableDatabase.insert("monitor_runs", null,
            ContentValues().apply { put("started_at", now); put("status", "running") })

    fun finishRun(runId: Long, now: Long, success: Boolean, error: String? = null) {
        db.writableDatabase.update("monitor_runs",
            ContentValues().apply {
                put("completed_at", now)
                put("status", if (success) "success" else "failed")
                put("error_message", error)
            },
            "id = ?", arrayOf(runId.toString()))
    }

    private fun severityName(sev: Any): String = when (sev) {
        RainSeverity.WARNING -> "warning"
        RainSeverity.STRONG -> "strong"
        RainSeverity.HIGH_CONFIDENCE -> "high_confidence"
        StormSeverity.MODERATE -> "moderate"
        StormSeverity.SEVERE -> "severe"
        else -> "unknown"
    }

    private fun rank(name: String): Int = when (name) {
        "warning" -> 1
        "strong" -> 2
        "high_confidence" -> 3
        "moderate" -> 4
        "severe" -> 5
        else -> 0
    }
}