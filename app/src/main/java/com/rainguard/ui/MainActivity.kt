package com.rainguard.ui

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.rainguard.R
import com.rainguard.worker.BootReceiver
import com.rainguard.worker.WeatherMonitorWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequest
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val statusText = findViewById<TextView>(R.id.statusText)
        statusText.text = "RainGuard - Ready to test WorkManager\n\nTap 'Start Test' to schedule a 15-min periodic worker"

        findViewById<android.widget.Button>(R.id.startTestBtn).setOnClickListener {
            scheduleTestWork()
            statusText.text = "Test work scheduled! Kill app and wait ~15 minutes."
        }

        findViewById<android.widget.Button>(R.id.stopTestBtn).setOnClickListener {
            stopTestWork()
            statusText.text = "Test work cancelled."
        }
    }

    private fun scheduleTestWork() {
        val workRequest = PeriodicWorkRequest.Builder(WeatherMonitorWorker::class.java, 15, TimeUnit.MINUTES)
            .addTag("weather_monitor_test")
            .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            WeatherMonitorWorker.WORK_NAME,
            ExistingPeriodicWorkPolicy.UPDATE,
            workRequest
        )
        Log.d("MainActivity", "Test work scheduled")
    }

    private fun stopTestWork() {
        WorkManager.getInstance(this).cancelUniqueWork(WeatherMonitorWorker.WORK_NAME)
        Log.d("MainActivity", "Test work cancelled")
    }
}