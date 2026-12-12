package com.rainguard.worker

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.rainguard.data.Db
import com.rainguard.data.Repository
import com.rainguard.engine.Alert
import com.rainguard.engine.DetectionEngine
import com.rainguard.engine.ReminderScheduler
import com.rainguard.network.OpenMeteoClient
import com.rainguard.notification.NotificationHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.Instant

/**
 * Periodic WorkManager job: for every enabled location, fetch → detect → store,
 * then send the reminder stages that are due and re-arm the one-shot alarms.
 * The plain-Kotlin layers (engine, network, data) carry all business logic;
 * this class only wires Android together.
 */
class WeatherMonitorWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    companion object {
        const val TAG = "WeatherMonitorWorker"
        const val WORK_NAME = "WeatherMonitorWork"
        // Debug input keys
        const val INPUT_DEBUG_THRESHOLD_OVERRIDE = "debug_threshold_override"
    }

    private val db = Db(applicationContext)
    private val repo = Repository(db)
    private val client = OpenMeteoClient()
    // Tracks per-event armed alarms so we can cancel them when an event disappears.
    // Keyed by eventId -> list of (stage, alertType, locationId) tuples.
    private val armedAlarms = mutableMapOf<Long, MutableList<Triple<String, String, Long>>>()

    override suspend fun doWork(): Result {
        val now = Instant.now().epochSecond
        val runId = repo.startRun(now)
        Log.d(TAG, "Worker started runId=$runId")

        val debugThresholdOverride = inputData.getInt(INPUT_DEBUG_THRESHOLD_OVERRIDE, -1)
        val engine = DetectionEngine {
            if (debugThresholdOverride >= 1) debugThresholdOverride else repo.rainThreshold()
        }
        val soundEnabled = repo.soundEnabled()
        val vibrationEnabled = repo.vibrationEnabled()

        // Monitor every enabled location. No saved location yet: end the run
        // without a location; the user adds one from the app.
        val locations = withContext(Dispatchers.IO) { repo.getAllLocations() }
            .filter { it.isEnabled }
        if (locations.isEmpty()) {
            Log.w(TAG, "No enabled locations, run ${runId} ended without a location")
            repo.finishRun(runId, now, true)
            return Result.success()
        }

        var failed = false
        for (loc in locations) {
            try {
                val forecast = client.fetchForecast(loc.lat, loc.lon)
                if (forecast == null) {
                    Log.w(TAG, "Forecast fetch failed after retries for location ${loc.id}")
                    failed = true
                    continue
                }
                repo.saveSnapshots(loc.id, now, forecast)
                val result = repo.applyDetectedEvents(loc.id, now, engine.detect(loc.id, forecast).alerts)
                Log.d(TAG, "Location ${loc.id}: tracked=${result.tracked.size}, " +
                    "severityIncreased=${result.severityIncreasedIds.size}, " +
                    "removed=${result.removedEventIds.size}")

                for (tracked in result.tracked) {
                    handleAlert(tracked.alert, tracked.eventId, now,
                        soundEnabled, vibrationEnabled)
                }

                // Cancel alarms for events that vanished this run.
                if (result.removedEventIds.isNotEmpty()) {
                    val cancelled = mutableSetOf<Long>()
                    for ((eventId, armed) in armedAlarms.toList()) {
                        if (eventId in result.removedEventIds) {
                            for ((stage, alertType, locationId) in armed) {
                                AlarmReceiver.cancelAlarm(applicationContext, stage, alertType, locationId, eventId)
                            }
                            armedAlarms.remove(eventId)
                            cancelled.add(eventId)
                        }
                    }
                    Log.d(TAG, "Cancelled alarms for ${cancelled.size} removed events")
                }
            } catch (e: Exception) {
                Log.e(TAG, "Location ${loc.id} failed", e)
                failed = true
            }
        }

        repo.finishRun(runId, now, !failed)
        return if (failed) Result.retry() else Result.success()
    }

    /**
     * One reminder decision per event:
     *  - a stage already due but not yet sent (late detection) is recorded and
     *    notified now, the nearest such stage only;
     *  - stages still ahead are re-armed as one-shot alarms in the same slot,
     *    so an event that changes or disappears is rescheduled on the next run
     *    and a stale alarm firing later just re-validates via the worker.
     */
    private fun handleAlert(
        alert: Alert,
        eventId: Long,
        now: Long,
        soundEnabled: Boolean,
        vibrationEnabled: Boolean
    ) {
        val sent = repo.sentStages(eventId, alert.locationId, alert.alertType.name)
        val startSec = alert.startTime.epochSecond

        val due = ReminderScheduler.nearestOverdueStage(startSec, now, sent)
        if (due != null) {
            // nearestOverdueStage only reports unsent stages, so recordAlert here
            // either inserts the stage or returns the row a duplicate slipped past.
            val id = repo.recordAlert(eventId, alert.locationId, alert.alertType.name, due, now)
            if (id != null) {
                val locName = repo.getLocationName(alert.locationId)
                NotificationHelper.showAlert(
                    applicationContext, alert, due, eventId, soundEnabled, vibrationEnabled, locName
                )
                Log.d(TAG, "Sent $due reminder for event $eventId (${alert.alertType})")
            }
        }

        for ((stage, fire) in ReminderScheduler.pendingAlarms(startSec, now, sent)) {
            setOneShotAlarm(applicationContext, stage, fire, alert.alertType.name, alert.locationId, eventId)
            Log.d(TAG, "Armed $stage alarm for event $eventId at ${Instant.ofEpochSecond(fire)}")
            armedAlarms.getOrPut(eventId) { mutableListOf() }.add(Triple(stage, alert.alertType.name, alert.locationId))
        }
    }

    private fun setOneShotAlarm(
        context: Context,
        stage: String,
        fireEpochSeconds: Long,
        alertType: String,
        locationId: Long,
        eventId: Long
    ) {
        val pendingIntent = AlarmReceiver.stageAlarm(context, stage, alertType, locationId, eventId)
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as android.app.AlarmManager
        alarmManager.setAndAllowWhileIdle(
            android.app.AlarmManager.RTC_WAKEUP,
            fireEpochSeconds * 1000L,
            pendingIntent
        )
    }
}
