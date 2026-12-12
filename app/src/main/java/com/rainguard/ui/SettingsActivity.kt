package com.rainguard.ui

import android.Manifest
import android.app.AlertDialog
import android.app.settings.SettingsEnums
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.CheckBox
import android.widget.CompoundButton
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.SeekBar
import android.widget.Spinner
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

class SettingsActivity : AppCompatActivity() {

    private val repo = Repository(Db(this))
    private val client = OpenMeteoClient()

    companion object {
        private val LOC_PERM = 2001
        private val INTERVALS = intArrayOf(15, 30, 60, 120, 240)
        private val SENSITIVITIES = intArrayOf(70, 50, 30)
        private val SENSITIVITY_LABELS = arrayOf("Low", "Normal", "High")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.settings)

        showNotificationStatus()
        bindPlaces()
        bindSettings()
    }

    private fun showNotificationStatus() {
        val granted = NotificationHelper.ensureNotificationPermission(this)
        findViewById<TextView>(R.id.notifStatus).text =
            if (granted) "Notifications: allowed" else "Notifications: blocked"
        findViewById<Button>(R.id.requestNotifBtn).visibility =
            if (granted) android.view.View.GONE else android.view.View.VISIBLE
    }

    private fun bindPlaces() {
        // Search button
        findViewById<Button>(R.id.searchBtn).setOnClickListener { searchLocations() }

        // GPS button
        findViewById<Button>(R.id.gpsBtn).setOnClickListener { startGpsFix() }

        // Locations list
        val adapter = android.widget.ArrayAdapter(
            this, android.R.layout.simple_list_item_1,
            repo.getAllLocations().map { row ->
                "${row.name}" +
                        (if (row.isPrimary) " ★" else "") +
                        (if (!row.isEnabled) " (paused)" else "")
            }
        )
        findViewById<android.widget.ListView>(R.id.locList).adapter = adapter
        findViewById<android.widget.ListView>(R.id.locList).setOnItemClickListener { _, _, position, _ ->
            val row = repo.getAllLocations()[position]
            locationActions(row)
        }
    }

    private fun locationActions(row: Repository.LocationRow) {
        AlertDialog.Builder(this)
            .setTitle(row.name)
            .setItems(arrayOf(
                "Make primary",
                if (row.isEnabled) "Pause monitoring" else "Resume monitoring",
                "Remove"
            )) { _, which ->
                when (which) {
                    0 -> repo.setPrimaryLocation(row.id, Instant.now().epochSecond)
                    1 -> repo.setLocationEnabled(row.id, !row.isEnabled)
                    2 -> {
                        AlertDialog.Builder(this)
                            .setTitle("Remove ${row.name}?")
                            .setMessage("This cannot be undone.")
                            .setPositiveButton("Remove") { _, _ ->
                                repo.removeLocation(row.id)
                                bindPlaces()
                            }
                            .setNegativeButton("Cancel", null)
                            .show()
                    }
                }
                bindPlaces()
            }
            .show()
    }

    private fun searchLocations() {
        val query = findViewById<EditText>(R.id.searchInput).text.toString().trim()
        if (query.isEmpty()) return
        status("Searching \"$query\"…")
        Thread {
            val hits = client.geocode(query)
            runOnUiThread {
                if (hits.isNullOrEmpty()) {
                    status("No places found for \"$query\"")
                    return@runOnUiThread
                }
                val labels = hits.map {
                    "${it.name}${if (it.admin1 != null) ", ${it.admin1}" else ""}" +
                            (if (it.country != null) ", ${it.country}" else "")
                }.toTypedArray()
                AlertDialog.Builder(this)
                    .setTitle("Add place")
                    .setItems(labels) { _, i ->
                        val hit = hits[i]
                        repo.saveLocation(
                            hit.name, hit.lat, hit.lon,
                            repo.getAllLocations().isEmpty(), true, Instant.now().epochSecond
                        )
                        status("Saved ${hit.name}")
                        bindPlaces()
                    }
                    .show()
            }
        }.start()
    }

    private fun startGpsFix() {
        val fine = Manifest.permission.ACCESS_FINE_LOCATION
        val coarse = Manifest.permission.ACCESS_COARSE_LOCATION
        if (ActivityCompat.checkSelfPermission(this, fine) != PackageManager.PERMISSION_GRANTED &&
            ActivityCompat.checkSelfPermission(this, coarse) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(this,
                arrayOf(fine, coarse), LOC_PERM)
            return
        }
        val manager = getSystemService(Context.LOCATION_SERVICE) as LocationManager
        try {
            val last = manager.getLastKnownLocation(LocationManager.GPS_PROVIDER)
            if (last != null) {
                saveFromGps(last)
                return
            }
            manager.requestSingleUpdate(LocationManager.GPS_PROVIDER,
                OneShotGpsListener(manager, ::saveFromGps), null)
            status("Getting one-shot GPS fix…")
        } catch (e: SecurityException) {
            status("Location unavailable — saved locations keep being monitored")
        }
    }

    private fun saveFromGps(loc: Location) {
        repo.saveLocation("My location", loc.latitude, loc.longitude, true, true,
            Instant.now().epochSecond)
        status("Saved \"My location\" at ${loc.latitude}, ${loc.longitude}")
        bindPlaces()
    }

    private fun bindSettings() {
        // Interval spinner (how often to check)
        val spinner = findViewById<Spinner>(R.id.intervalSpinner)
        spinner.adapter = android.widget.ArrayAdapter(
            this, android.R.layout.simple_spinner_item,
            INTERVALS.map { "$it min" }.toMutableList()
        )
        val currentInterval = repo.monitoringInterval()
        spinner.setSelection((0 until INTERVALS.size)
            .firstOrNull { INTERVALS[it] == currentInterval } ?: 2)
        spinner.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: android.view.View?, position: Int, id: Long) {
                val minutes = INTERVALS[position]
                repo.setMonitoringInterval(minutes)
                BootReceiver.schedulePeriodicWork(this@SettingsActivity)
                findViewById<TextView>(R.id.statusText).text =
                    "Checks every $minutes min — rescheduled"
            }
            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
        }

        // Rain sensitivity seekbar
        val sensitivityBar = findViewById<SeekBar>(R.id.sensitivityBar)
        sensitivityBar.max = 100
        val currentThreshold = repo.rainThreshold()
        sensitivityBar.progress = currentThreshold - 1
        updateSensitivityLabel(currentThreshold)
        sensitivityBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, progress: Int, fromUser: Boolean) =
                updateSensitivityLabel(progress + 1)
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar) =
                repo.setRainThreshold(sb.progress + 1)
        })

        // Sound toggle
        val soundCheck = findViewById<CheckBox>(R.id.soundCheck)
        soundCheck.setOnCheckedChangeListener { _, checked -> repo.setSoundEnabled(checked) }
        soundCheck.isChecked = repo.soundEnabled()

        // Vibration toggle
        val vibrationCheck = findViewById<CheckBox>(R.id.vibrationCheck)
        vibrationCheck.setOnCheckedChangeListener { _, checked -> repo.setVibrationEnabled(checked) }
        vibrationCheck.isChecked = repo.vibrationEnabled()
    }

    private fun updateSensitivityLabel(threshold: Int) {
        val label = when {
            threshold >= 60 -> "Low"
            threshold >= 30 -> "Normal"
            else -> "High"
        }
        findViewById<TextView>(R.id.sensitivityLabel).text = "Rain alert at ≥ $threshold% chance ($label)"
    }

    private fun status(msg: String) {
        findViewById<TextView>(R.id.statusText).text = msg
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>,
                                            grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        // Denied: keep monitoring the saved locations; nothing else to do.
        status("Location permission not granted — saved locations keep being monitored")
    }

    /** One GPS fix, then unregisters itself; reports to the caller on the UI thread. */
    class OneShotGpsListener(
        private val manager: LocationManager,
        private val onFix: (Location) -> Unit
    ) : android.location.LocationListener {

        override fun onLocationChanged(location: Location) = done(location)

        override fun onProviderEnabled(provider: String) {
            // No-op: requestSingleUpdate does not require provider-state callbacks.
        }

        override fun onProviderDisabled(provider: String) {
            manager.removeUpdates(this)
        }

        private fun done(location: Location) {
            manager.removeUpdates(this)
            android.os.Handler(android.os.Looper.getMainLooper()).post { onFix(location) }
        }
    }
}