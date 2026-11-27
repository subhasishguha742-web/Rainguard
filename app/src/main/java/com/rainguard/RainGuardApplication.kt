package com.rainguard

import android.app.Application
import android.util.Log
import androidx.work.Configuration

class RainGuardApplication : Application(), Configuration.Provider {

    override fun onCreate() {
        super.onCreate()
        Log.d("RainGuard", "Application created")
    }

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setMinimumLoggingLevel(android.util.Log.DEBUG)
            .build()
}