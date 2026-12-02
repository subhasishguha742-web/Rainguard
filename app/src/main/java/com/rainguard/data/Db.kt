package com.rainguard.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.rainguard.data.Migrations.SCHEMA_VERSION

/**
 * Plain SQLiteOpenHelper. Room is in the build script but unused; the spec's
 * tables map 1:1 to hand-written SQL, which keeps the APK smaller.
 * All timestamps UTC epoch millis. Migrations are versioned below.
 */
class Db(context: Context) : SQLiteOpenHelper(context, "rainguard.db", null, SCHEMA_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        // Fresh install: apply V1 + V2 (which adds thunderstorm_probability but doesn't drop it).
        // Old Android SQLite (<3.35) doesn't support DROP COLUMN, so we keep the column as ignored.
        Migrations.apply(db, 1)
        Migrations.apply(db, 2)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        (oldVersion + 1..newVersion).forEach { v -> Migrations.apply(db, v) }
    }
}

object Migrations {
    const val SCHEMA_VERSION = 3

    /** Version 1: initial schema. */
    private val V1 = listOf(
        """CREATE TABLE locations(
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            name TEXT NOT NULL,
            latitude REAL NOT NULL,
            longitude REAL NOT NULL,
            is_primary INTEGER NOT NULL DEFAULT 0,
            is_enabled INTEGER NOT NULL DEFAULT 1,
            created_at INTEGER NOT NULL)""",
        """CREATE TABLE weather_snapshots(
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            location_id INTEGER NOT NULL REFERENCES locations(id),
            forecast_time INTEGER NOT NULL,
            fetched_at INTEGER NOT NULL,
            temperature REAL,
            precipitation_probability INTEGER,
            precipitation REAL,
            weather_code INTEGER,
            wind_speed REAL,
            wind_gusts REAL,
            raw_data TEXT)""",
        """CREATE TABLE weather_events(
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            location_id INTEGER NOT NULL REFERENCES locations(id),
            event_type TEXT NOT NULL,
            start_time INTEGER NOT NULL,
            end_time INTEGER NOT NULL,
            max_probability INTEGER NOT NULL,
            expected_precipitation REAL NOT NULL,
            severity TEXT NOT NULL,
            status TEXT NOT NULL DEFAULT 'active',
            created_at INTEGER NOT NULL,
            updated_at INTEGER NOT NULL)""",
        """CREATE TABLE alerts(
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            event_id INTEGER NOT NULL REFERENCES weather_events(id),
            location_id INTEGER NOT NULL REFERENCES locations(id),
            alert_type TEXT NOT NULL,
            reminder_stage TEXT NOT NULL,
            sent_at INTEGER NOT NULL,
            delivery_status TEXT NOT NULL)""",
        """CREATE TABLE settings(
            id INTEGER PRIMARY KEY CHECK(id = 1),
            monitoring_interval INTEGER NOT NULL DEFAULT 60,
            rain_threshold INTEGER NOT NULL DEFAULT 50,
            reminder_interval INTEGER NOT NULL DEFAULT 60,
            sound_enabled INTEGER NOT NULL DEFAULT 1,
            vibration_enabled INTEGER NOT NULL DEFAULT 1,
            gps_enabled INTEGER NOT NULL DEFAULT 1,
            temperature_unit TEXT NOT NULL DEFAULT 'C')""",
        "INSERT INTO settings(id, monitoring_interval, rain_threshold, reminder_interval, sound_enabled, vibration_enabled, gps_enabled, temperature_unit) VALUES(1, 60, 50, 60, 1, 1, 1, 'C')",
        """CREATE TABLE monitor_runs(
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            started_at INTEGER NOT NULL,
            completed_at INTEGER,
            status TEXT NOT NULL,
            error_message TEXT)""",
        """CREATE INDEX idx_snapshots_loc_time ON weather_snapshots(location_id, forecast_time)""",
        """CREATE INDEX idx_events_loc_status_start ON weather_events(location_id, status, start_time)""",
        """CREATE UNIQUE INDEX idx_alerts_dedupe ON alerts(event_id, location_id, alert_type, reminder_stage)"""
    )

    /** Version 2: add thunderstorm_probability column (no DROP COLUMN - unsupported on old SQLite).
     * Column is kept as ignored; fresh installs and V1→V2 upgrades produce identical schema. */
    private val V2 = listOf(
        "ALTER TABLE weather_snapshots ADD COLUMN thunderstorm_probability INTEGER"
    )

    /** Version 3: ensure reminder_interval column on settings.
     *  Guarded: V1 already creates it, so the ALTER runs only where missing. */
    private val V3 = listOf(
        "ALTER TABLE settings ADD COLUMN reminder_interval INTEGER NOT NULL DEFAULT 60"
    )

    fun apply(db: SQLiteDatabase, version: Int) {
        when (version) {
            1 -> V1.forEach { db.execSQL(it) }
            2 -> V2.forEach { db.execSQL(it) }
            3 -> addColumnIfMissing(db, "settings", "reminder_interval", V3)
        }
    }

    /** Add each column in `ddl` only if not already present (constant table name, safe). */
    private fun addColumnIfMissing(db: SQLiteDatabase, table: String, column: String, ddl: List<String>) {
        val exists = db.rawQuery(
            "SELECT 1 FROM pragma_table_info('$table') WHERE name = ?",
            arrayOf(column)
        ).use { it.moveToFirst() }
        if (!exists) ddl.forEach { db.execSQL(it) }
    }
}
