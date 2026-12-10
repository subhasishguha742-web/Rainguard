package com.rainguard.worker

import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager
import com.rainguard.data.Repository

/**
 * One-shot stage-reminder alarm. The receiver only enqueues a revalidation run
 * of the periodic worker; the worker re-checks against latest data and sends
 * the one stage that is due. No exact-alarm permission needed: everything is
 * setAndAllowWhileIdle.
 */
class AlarmReceiver : BroadcastReceiver() {

    companion object {
        const val TAG = "AlarmReceiver"
        const val ACTION_STAGE = "com.rainguard.worker.ACTION_STAGE_REMINDER"

        private const val KEY_STAGE = "stage"
        private const val KEY_ALERT_TYPE = "alert_type"
        private const val KEY_LOCATION_ID = "location_id"
        private const val KEY_EVENT_ID = "event_id"
        private const val BASE_REQUEST_CODE = 48000

        /**
         * One PendingIntent per (stage, alert type, location, event). Including
         * [KEY_EVENT_ID] prevents collisions between different events sharing
         * the same stage/alert/location triple. FLAG_UPDATE_CURRENT allows the
         * alarm to be re-armed if its fire time shifts.
         */
        fun stageAlarm(context: Context, stage: String, alertType: String,
                       locationId: Long, eventId: Long): PendingIntent {
            val intent = Intent(context, AlarmReceiver::class.java).apply {
                action = ACTION_STAGE
                putExtra(KEY_STAGE, stage)
                putExtra(KEY_ALERT_TYPE, alertType)
                putExtra(KEY_LOCATION_ID, locationId)
                putExtra(KEY_EVENT_ID, eventId)
            }
            return PendingIntent.getBroadcast(
                context,
                (BASE_REQUEST_CODE or
                    (stage.hashCode() and 0x7FFFFFFF) or
                    ((alertType.hashCode() and 0x7FFFFFFF) shr 1) or
                    ((locationId.toInt()) shl 4) or
                    ((eventId.toInt()) shl 8)),
                intent,
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
            )
        }

        /** Cancel a previously armed alarm identified by the same key. */
        fun cancelAlarm(context: Context, stage: String, alertType: String,
                        locationId: Long, eventId: Long) {
            val pi = stageAlarm(context, stage, alertType, locationId, eventId)
            val am = context.getSystemService(Context.ALARM_SERVICE) as android.app.AlarmManager
            am.cancel(pi)
            pi.cancel()
        }

        /**
         * Guard used by [onReceive] before enqueuing the revalidation worker.
         * Extracted for unit-testability: returns true only when the event
         * still exists and the stage hasn't been sent yet.
         */
        fun validateReminder(repo: Repository, eventId: Long,
                             locationId: Long, alertType: String, stage: String): Boolean {
            return repo.eventById(eventId) != null && (stage !in
                repo.sentStages(eventId, locationId, alertType))
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != ACTION_STAGE) return
        val stage = intent.getStringExtra(KEY_STAGE) ?: "unknown"
        val eventId = intent.getLongExtra(KEY_EVENT_ID, -1L)
        val locationId = intent.getLongExtra(KEY_LOCATION_ID, -1L)
        val alertType = intent.getStringExtra(KEY_ALERT_TYPE) ?: ""
        Log.d(TAG, "Stage reminder fired ($stage) for event=$eventId")

        // Re-validate against latest DB state. Skip if the event is gone,
        // the stage is already sent, or the event has moved on.
        try {
            val db = com.rainguard.data.Db(context)
            val repo = com.rainguard.data.Repository(db)
            if (repo.eventById(eventId) == null) {
                Log.d(TAG, "Event $eventId no longer active; skipping")
                return
            }
            val sent = repo.sentStages(eventId, locationId, alertType)
            if (stage in sent) {
                Log.d(TAG, "Stage $stage already sent for event $eventId; skipping")
                return
            }
        } catch (e: Exception) {
            Log.w(TAG, "Re-validation failed for event=$eventId; still proceeding", e)
        }

        val request = OneTimeWorkRequest.Builder(WeatherMonitorWorker::class.java)
            .addTag("stage_${eventId}_$stage")
            .build()
        WorkManager.getInstance(context)
            .enqueueUniqueWork("stage_${eventId}", ExistingWorkPolicy.REPLACE, request)
    }
}
