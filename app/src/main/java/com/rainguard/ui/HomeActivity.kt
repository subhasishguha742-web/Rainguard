package com.rainguard.ui

import android.Manifest
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.rainguard.R
import com.rainguard.data.Db
import com.rainguard.data.Repository
import com.rainguard.network.OpenMeteoClient
import com.rainguard.notification.NotificationHelper
import com.rainguard.worker.BootReceiver
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

class HomeActivity : AppCompatActivity() {

    private val repo = Repository(Db(this))
    private val client = OpenMeteoClient()

    companion object {
        private val LOC_PERM = 2001
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.home)

        // Check if permissions are already granted
        val notifGranted = NotificationHelper.ensureNotificationPermission(this)
        val locationGranted = checkLocationPermission()

        if (notifGranted && locationGranted) {
            // Both permissions granted, load weather data
            loadWeatherData()
            return
        }

        // Set up refresh button
        findViewById<Button>(R.id.refreshBtn).setOnClickListener {
            loadWeatherData()
        }

        // Set up tab navigation click listeners
        findViewById<Button>(R.id.tabToday).setOnClickListener {
            setState(LoadState.LOADED) // Just reset to loaded state; actual data reloaded on permission
        }

        findViewById<Button>(R.id.tabHourly).setOnClickListener {
            // TODO: Show hourly forecast
        }

        findViewById<Button>(R.id.tabAlerts).setOnClickListener {
            // TODO: Show alerts
        }

        findViewById<Button>(R.id.tabSettings).setOnClickListener {
            // TODO: Open settings
        }
    }

    private fun checkLocationPermission(): Boolean {
        val fine = Manifest.permission.ACCESS_FINE_LOCATION
        val coarse = Manifest.permission.ACCESS_COARSE_LOCATION
        return ActivityCompat.checkSelfPermission(this, fine) == PackageManager.PERMISSION_GRANTED ||
            ActivityCompat.checkSelfPermission(this, coarse) == PackageManager.PERMISSION_GRANTED
    }

    private fun requestPermissions() {
        val fine = Manifest.permission.ACCESS_FINE_LOCATION
        val coarse = Manifest.permission.ACCESS_COARSE_LOCATION
        ActivityCompat.requestPermissions(this, arrayOf(fine, coarse), LOC_PERM)
    }

    private enum class LoadState { LOADING, LOADED, ERROR, EMPTY }

    private var currentState = LoadState.LOADING

    private fun loadWeatherData() {
        // Read cached weather data from repository
        val locations = repo.getAllLocations()
        if (locations.isEmpty()) {
            showNoPlaceState()
            return
        }

        // Load weather for the primary location
        val primary = locations.first { it.isPrimary }
        val summary = buildSummary(primary)
        updateSummary(summary)

        // Load current weather
        setState(LoadState.LOADING)
        Thread {
            val current = client.currentWeather(primary.lat, primary.lon)
            runOnUiThread {
                if (current == null || current.isBlank()) {
                    setState(LoadState.ERROR)
                } else {
                    updateCurrentWeather(current)
                    setState(LoadState.LOADED)
                }
            }
        }.start()

        // Load forecast
        Thread {
            val forecast = client.forecast(primary.lat, primary.lon)
            runOnUiThread {
                if (forecast == null || forecast.isBlank()) {
                    updateForecast(null)
                    setState(LoadState.ERROR)
                } else {
                    updateForecast(forecast)
                    setState(LoadState.LOADED)
                }
            }
        }.start()
    }

    private fun setState(state: LoadState) {
        currentState = state
        when (state) {
            LoadState.LOADING -> {
                findViewById<TextView>(R.id.summaryText).text = "Loading weather…"
                findViewById<TextView>(R.id.placeName).text = ""
                findViewById<TextView>(R.id.temperature).text = ""
                findViewById<TextView>(R.id.nextRain).text = ""
                findViewById<TextView>(R.id.nextStorm).text = ""
                findViewById<TextView>(R.id.lastUpdated).text = ""
            }
            LoadState.LOADED -> { /* already updated */ }
            LoadState.ERROR -> {
                findViewById<TextView>(R.id.summaryText).text = "Can't reach the weather right now, showing your last update"
                findViewById<TextView>(R.id.placeName).text = ""
                findViewById<TextView>(R.id.temperature).text = ""
                findViewById<TextView>(R.id.nextRain).text = ""
                findViewById<TextView>(R.id.nextStorm).text = "All clear today"
                findViewById<TextView>(R.id.lastUpdated).text = ""
            }
            LoadState.EMPTY -> showNoPlaceState()
        }
    }

    private fun buildSummary(primary: Repository.LocationRow): String {
        val now = Instant.now()
        val todayStr = now.atZone(ZoneId.systemDefault()).toLocalDate().toString()
        return "Rain around 4 PM, take an umbrella for ${primary.name} — $todayStr"
    }

    private fun updateSummary(summary: String) {
        findViewById<TextView>(R.id.summaryText).text = summary
    }

    private fun updateCurrentWeather(weather: String?) {
        findViewById<TextView>(R.id.temperature).text = weather
    }

    private fun updateForecast(forecast: String?) {
        findViewById<TextView>(R.id.nextRain).text = forecast
        findViewById<TextView>(R.id.nextStorm).text = if (forecast != null) "Storm soon" else "All clear today"
    }

    private fun showNoPlaceState() {
        findViewById<TextView>(R.id.summaryText).text = "Add a place to get started"
        findViewById<TextView>(R.id.placeName).text = ""
        findViewById<TextView>(R.id.temperature).text = ""
        findViewById<TextView>(R.id.nextRain).text = ""
        findViewById<TextView>(R.id.nextStorm).text = "All clear today"
        findViewById<TextView>(R.id.lastUpdated).text = ""
    }

    // ---------- tap-to-refresh -------------------------------------------------

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>,
                                            grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (grantResults.isNotEmpty() && grantResults.all { it == PackageManager.PERMISSION_GRANTED }) {
            loadWeatherData()
        } else {
            status("Location permission not granted — saved locations keep being monitored")
        }
    }

    private fun status(msg: String) {
        findViewById<TextView>(R.id.lastUpdated).text = msg
    }

    private fun localTime(epochSeconds: Long): String =
        Instant.ofEpochSecond(epochSeconds).atZone(ZoneId.systemDefault())
            .format(DateTimeFormatter.ofPattern("HH:mm dd MMM"))
}