package com.rainguard.ui

import android.Manifest
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ListView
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
import java.time.ZoneId
import java.time.format.DateTimeFormatter

class MainActivity : AppCompatActivity() {

    companion object {
        /** Extra a notification passes so the app opens on that event. */
        const val EXTRA_EVENT_ID = "event_id"

        private val INTERVALS = intArrayOf(15, 30, 60, 120, 240)
        private val LOC_PERM = 2001
    }

    private val repo = Repository(Db(this))
    private val client = OpenMeteoClient()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        showNotificationStatus()
        showEvent(intent?.getLongExtra(EXTRA_EVENT_ID, -1L) ?: -1L)
        bindSettings()
        bindLocations()

        findViewById<Button>(R.id.gpsBtn).setOnClickListener { startGpsFix() }
        findViewById<Button>(R.id.searchBtn).setOnClickListener { searchLocations() }
        findViewById<Button>(R.id.requestNotifBtn).setOnClickListener {
            if (NotificationHelper.ensureNotificationPermission(this)) {
                showNotificationStatus()
            }
        }
    }

    // ---------- tap-to-event -------------------------------------------------

    private fun showEvent(eventId: Long) {
        val text = findViewById<TextView>(R.id.eventText)
        if (eventId < 0) {
            text.visibility = TextView.GONE
            return
        }
        val e = repo.eventById(eventId)
        if (e == null) {
            text.visibility = TextView.GONE
            return
        }
        text.visibility = TextView.VISIBLE
        text.text = "${e.eventType} ${e.severity} for ${e.locationName}: " +
            "${e.probability}% chance, ~${String.format("%.1f", e.expectedRain)}mm at " +
            localTime(e.startEpoch)
    }

    private fun showNotificationStatus() {
        val granted = NotificationHelper.ensureNotificationPermission(this)
        findViewById<TextView>(R.id.notifStatus).text =
            if (granted) "Notifications: allowed" else "Notifications: blocked"
        findViewById<Button>(R.id.requestNotifBtn).visibility =
            if (granted) TextView.GONE else TextView.VISIBLE
    }

    // ---------- settings -----------------------------------------------------

    private fun bindSettings() {
        val spinner = findViewById<Spinner>(R.id.intervalSpinner)
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item,
            INTERVALS.map { "$it min" }.toMutableList())
        spinner.setSelection((0 until INTERVALS.size)
            .firstOrNull { INTERVALS[it] == repo.monitoringInterval() } ?: 2)
        spinner.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: android.view.View?, position: Int, id: Long) {
                val minutes = INTERVALS[position]
                repo.setMonitoringInterval(minutes)
                BootReceiver.schedulePeriodicWork(this@MainActivity)
                findViewById<TextView>(R.id.statusText).text =
                    "Checks every $minutes min — rescheduled"
            }
            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
        }

        val bar = findViewById<SeekBar>(R.id.thresholdBar)
        val threshold = repo.rainThreshold()
        bar.progress = threshold - 1
        updateThresholdLabel(threshold)
        bar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, progress: Int, fromUser: Boolean) =
                updateThresholdLabel(progress + 1)
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar) =
                repo.setRainThreshold(sb.progress + 1)
        })

        val soundCheck = findViewById<CheckBox>(R.id.soundCheck)
        soundCheck.setOnCheckedChangeListener { _, checked -> repo.setSoundEnabled(checked) }
        soundCheck.isChecked = repo.soundEnabled()
        val vibrationCheck = findViewById<CheckBox>(R.id.vibrationCheck)
        vibrationCheck.setOnCheckedChangeListener { _, checked -> repo.setVibrationEnabled(checked) }
        vibrationCheck.isChecked = repo.vibrationEnabled()
    }

    private fun updateThresholdLabel(threshold: Int) {
        findViewById<TextView>(R.id.thresholdLabel).text =
            "Rain alert at ≥ $threshold% chance"
    }

    // ---------- saved locations ----------------------------------------------

    private fun bindLocations() {
        findViewById<ListView>(R.id.locList).adapter =
            ArrayAdapter(this, android.R.layout.simple_list_item_1,
                repo.getAllLocations().map { row ->
                    "${row.name}" +
                        (if (row.isPrimary) " ★" else "") +
                        (if (!row.isEnabled) " (paused)" else "")
                })
        findViewById<ListView>(R.id.locList).setOnItemClickListener { _, _, position, _ ->
            val row = repo.getAllLocations()[position]
            locationActions(row)
        }
    }

    private fun locationActions(row: Repository.LocationRow) {
        AlertDialog.Builder(this)
            .setTitle(row.name)
            .setItems(arrayOf("Make primary",
                    if (row.isEnabled) "Pause monitoring" else "Resume monitoring",
                    "Remove")) { _, which ->
                when (which) {
                    0 -> repo.setPrimaryLocation(row.id, Instant.now().epochSecond)
                    1 -> repo.setLocationEnabled(row.id, !row.isEnabled)
                    2 -> repo.removeLocation(row.id)
                }
                bindLocations()
            }
            .show()
    }

    /** One-shot GPS fix via the platform LocationManager — never continuous. */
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
        bindLocations()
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
                    "${it.name}${if (it.admin1 != null)", ${it.admin1}" else ""}" +
                        (if (it.country != null) ", ${it.country}" else "")
                }.toTypedArray()
                AlertDialog.Builder(this)
                    .setTitle("Add place")
                    .setItems(labels) { _, i ->
                        val hit = hits[i]
                        repo.saveLocation(hit.name, hit.lat, hit.lon,
                            repo.getAllLocations().isEmpty(), true, Instant.now().epochSecond)
                        status("Saved ${hit.name}")
                        bindLocations()
                    }
                    .show()
            }
        }.start()
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>,
                                            grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        // Denied: keep monitoring the saved locations; nothing else to do.
        status("Location permission not granted — saved locations keep being monitored")
    }

    private fun status(msg: String) {
        findViewById<TextView>(R.id.statusText).text = msg
    }

    private fun localTime(epochSeconds: Long): String =
        Instant.ofEpochSecond(epochSeconds).atZone(ZoneId.systemDefault())
            .format(DateTimeFormatter.ofPattern("HH:mm dd MMM"))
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
