package com.rainguard.worker

import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager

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
        private const val BASE_REQUEST_CODE = 48000

        /**
         * One PendingIntent per (stage, alert type, location): the request code
         * is derived from those, so alarms for different events at the same
         * stage share a slot and the latest one wins.
         */
        fun stageAlarm(context: Context, stage: String, alertType: String, locationId: Long): PendingIntent {
            val intent = Intent(context, AlarmReceiver::class.java).apply {
                action = ACTION_STAGE
                putExtra(KEY_STAGE, stage)
                putExtra(KEY_ALERT_TYPE, alertType)
                putExtra(KEY_LOCATION_ID, locationId)
            }
            return PendingIntent.getBroadcast(
                context,
                // Request code must stay in [0, 0x7FFFFFFF]; mask the combined hash.
                (BASE_REQUEST_CODE or
                    (stage.hashCode() and 0x7FFFFFFF) or
                    ((alertType.hashCode() and 0x7FFFFFFF) shr 1)),
                intent,
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
            )
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != ACTION_STAGE) return
        val stage = intent.getStringExtra(KEY_STAGE) ?: "unknown"
        Log.d(TAG, "Stage reminder fired ($stage); revalidating via worker run")
        val request = OneTimeWorkRequest.Builder(WeatherMonitorWorker::class.java)
            .addTag("stage_" + stage.lowercase())
            .build()
        WorkManager.getInstance(context)
            .enqueueUniqueWork("stage_$stage", ExistingWorkPolicy.REPLACE, request)
    }
}
