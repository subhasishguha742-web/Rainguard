package com.rainguard.worker

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager

/**
 * Debug-only broadcast receiver to force a WeatherMonitorWorker run with optional threshold override.
 * Only compiled into debug builds (source set: debug/).
 *
 * Trigger via ADB:
 *   adb shell am broadcast -a com.rainguard.DEBUG_TRIGGER_WORKER \
 *       --ei threshold 30 \
 *       com.rainguard/com.rainguard.worker.DebugTriggerReceiver
 */
class DebugTriggerReceiver : BroadcastReceiver() {

    companion object {
        const val TAG = "DebugTriggerReceiver"
        const val ACTION_TRIGGER = "com.rainguard.DEBUG_TRIGGER_WORKER"
        const val EXTRA_THRESHOLD = "threshold"
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (ACTION_TRIGGER != intent.action) return

        val thresholdOverride = intent.getIntExtra(EXTRA_THRESHOLD, -1)
        Log.d(TAG, "Debug trigger received, thresholdOverride=$thresholdOverride")

        val workRequest = OneTimeWorkRequest.Builder(WeatherMonitorWorker::class.java)
            .setInputData(
                androidx.work.Data.Builder()
                    .putInt("debug_threshold_override", thresholdOverride)
                    .build()
            )
            .addTag("debug_trigger")
            .build()

        WorkManager.getInstance(context).enqueueUniqueWork(
            "debug_weather_monitor",
            androidx.work.ExistingWorkPolicy.REPLACE,
            workRequest
        )
        Log.d(TAG, "Debug worker enqueued")
    }
}