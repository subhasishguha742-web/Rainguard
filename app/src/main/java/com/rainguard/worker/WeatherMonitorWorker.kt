package com.rainguard.worker

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.rainguard.notification.NotificationHelper

class WeatherMonitorWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    companion object {
        const val TAG = "WeatherMonitorWorker"
        const val WORK_NAME = "WeatherMonitorWork"
    }

    override suspend fun doWork(): Result {
        Log.d(TAG, "Worker started - app may be killed")

        try {
            // Post a test notification to prove background execution works
            NotificationHelper.showTestNotification(
                applicationContext,
                "WorkManager ran at ${java.time.Instant.now()} - app killed test"
            )
            Log.d(TAG, "Notification posted successfully")
            return Result.success()
        } catch (e: Exception) {
            Log.e(TAG, "Worker failed", e)
            return Result.failure()
        }
    }
}