package com.rainguard.worker

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequest
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

class BootReceiver : BroadcastReceiver() {

    companion object {
        const val TAG = "BootReceiver"
    }

    override fun onReceive(context: Context, intent: Intent) {
        Log.d(TAG, "Boot completed received")
        if (Intent.ACTION_BOOT_COMPLETED == intent.action) {
            schedulePeriodicWork(context)
        }
    }

    fun schedulePeriodicWork(context: Context) {
        val workRequest = PeriodicWorkRequest.Builder(WeatherMonitorWorker::class.java, 15, TimeUnit.MINUTES)
            .setInitialDelay(1, TimeUnit.MINUTES)
            .addTag("weather_monitor")
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            WeatherMonitorWorker.WORK_NAME,
            ExistingPeriodicWorkPolicy.UPDATE,
            workRequest
        )
        Log.d(TAG, "Periodic work scheduled")
    }
}