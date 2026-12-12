package com.rainguard.ui

import android.Manifest
import android.app.AlertDialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.rainguard.R
import com.rainguard.data.Db
import com.rainguard.data.LocationRow
import com.rainguard.data.Repository
import com.rainguard.network.OpenMeteoClient
import com.rainguard.notification.NotificationHelper
import com.rainguard.worker.BootReceiver
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.List
import java.util.concurrent.TimeUnit

class AlertsActivity : AppCompatActivity() {

    private val repo = Repository(Db(this))
    private val client = OpenMeteoClient()

    companion object {
        private val LOC_PERM = 2002
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.alerts)

        // Check if permissions are already granted
        val notifGranted = NotificationHelper.ensureNotificationPermission(this)
        val locationGranted = checkLocationPermission()

        if (notifGranted && locationGranted) {
            // Both permissions granted, load weather data
            loadWeatherData()
            return
        }

        // Set up refresh button
        findViewById<View>(R.id.refreshBtn).setOnClickListener {
            loadWeatherData()
        }

        // Set up tab navigation click listeners
        findViewById<View>(R.id.tabHome).setOnClickListener {
            // Navigate to home
        }

        findViewById<View>(R.id.tabHourly).setOnClickListener {
            // Navigate to hourly
        }

        findViewById<View>(R.id.tabAlerts).setOnClickListener {
            // Already on alerts screen
        }

        findViewById<View>(R.id.tabSettings).setOnClickListener {
            // Navigate to settings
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

        // Load forecast for alerts
        Thread {
            val forecast = client.alertsForecast(primary.lat, primary.lon)
            runOnUiThread {
                if (forecast == null || forecast.isEmpty()) {
                    updateAlerts(null)
                    setState(LoadState.ERROR)
                } else {
                    updateAlerts(forecast)
                    setState(LoadState.LOADED)
                }
            }
        }.start()
    }

    private fun setState(state: LoadState) {
        currentState = state
        when (state) {
            LoadState.LOADING -> {
                findViewById<View>(R.id.loadingProgress).visibility = View.VISIBLE
                findViewById<View>(R.id.recyclerView).visibility = View.GONE
                findViewById<View>(R.id.errorState).visibility = View.GONE
                findViewById<View>(R.id.emptyState).visibility = View.GONE
                findViewById<View>(R.id.recyclerEmptyState).visibility = View.GONE
            }
            LoadState.LOADED -> {
                findViewById<View>(R.id.loadingProgress).visibility = View.GONE
                findViewById<View>(R.id.recyclerView).visibility = View.VISIBLE
                // Update adapter data
                val adapter = recyclerView.adapter as? AlertsAdapter
                adapter?.notifyDataSetChanged()
            }
            LoadState.ERROR -> {
                findViewById<View>(R.id.loadingProgress).visibility = View.GONE
                findViewById<View>(R.id.errorState).visibility = View.VISIBLE
                findViewById<View>(R.id.recyclerView).visibility = View.GONE
                findViewById<View>(R.id.emptyState).visibility = View.GONE
                findViewById<View>(R.id.recyclerEmptyState).visibility = View.GONE
            }
            LoadState.EMPTY -> {
                findViewById<View>(R.id.loadingProgress).visibility = View.GONE
                findViewById<View>(R.id.errorState).visibility = View.GONE
                findViewById<View>(R.id.recyclerView).visibility = View.GONE
                findViewById<View>(R.id.emptyState).visibility = View.VISIBLE
                findViewById<View>(R.id.recyclerEmptyState).visibility = View.GONE
            }
        }
    }

    private fun buildSummary(primary: LocationRow): String {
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

    private fun updateAlerts(alerts: List<AlertItem>?) {
        when (alerts) {
            null -> findViewById<TextView>(R.id.errorState).text = "Can't reach the weather right now"
            else -> {
                val adapter = AlertsAdapter(alerts)
                findViewById<RecyclerView>(R.id.recyclerView).adapter = adapter
            }
        }
    }

    private fun showNoPlaceState() {
        findViewById<TextView>(R.id.summaryText).text = "Add a place to get started"
        findViewById<TextView>(R.id.temperature).text = ""
        findViewById<View>(R.id.loadingProgress).visibility = View.GONE
        findViewById<View>(R.id.recyclerView).visibility = View.GONE
        findViewById<View>(R.id.errorState).visibility = View.GONE
        findViewById<View>(R.id.emptyState).visibility = View.VISIBLE
        findViewById<View>(R.id.recyclerEmptyState).visibility = View.GONE
    }

    // ---------- tab switch handling ----------

    private fun setupTabSwitch() {
        val upcomingRadio = findViewById<android.widget.RadioButton>(R.id.upcomingRadio)
        val pastRadio = findViewById<android.widget.RadioButton>(R.id.pastRadio)

        upcomingRadio.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                // Show upcoming alerts
                val alerts = getUpcomingAlerts()
                updateAlerts(alerts)
            }
        }

        pastRadio.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                // Show past alerts with place filter
                val place = findViewById<TextView>(R.id.placeFilter).text.toString()
                val alerts = getPastAlerts(place)
                updateAlerts(alerts)
            }
        }
    }

    private fun getUpcomingAlerts(): List<AlertItem> {
        // Query repository for upcoming alerts
        return repo.getUpcomingAlerts()
    }

    private fun getPastAlerts(placeFilter: String): List<AlertItem> {
        // Query repository for past alerts with place filter
        return repo.getPastAlerts(placeFilter)
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>,
                                            grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (grantResults.isNotEmpty() && grantResults.all { it == PackageManager.PERMISSION_GRANTED }) {
            loadWeatherData()
        } else {
            Toast.makeText(this, "Location permission not granted — saved locations keep being monitored", Toast.LENGTH_LONG).show()
        }
    }
}

/** Data class for alert items. */
data class AlertItem(
    val id: String,
    val what: String,  // rain type
    val startsAt: String,  // "around 4 PM"
    val severity: String,  // "moderate" + emoji
    val reminderStatus: String,  // "We'll remind you 6 hours before"
    val place: String  // location name
)

/** DiffUtil.ItemCallback for Alerts items with stable IDs. */
class AlertsDiffUtil : DiffUtil.ItemCallback<AlertsViewHolder>() {
    override fun areItemsTheSame(oldItem: AlertsViewHolder, newItem: AlertsViewHolder): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: AlertsViewHolder, newItem: AlertsViewHolder): Boolean {
        return oldItem.what == newItem.what &&
            oldItem.startsAt == newItem.startsAt &&
            oldItem.severity == newItem.severity &&
            oldItem.reminderStatus == newItem.reminderStatus
    }
}

/** ViewHolder for alerts cards with stable ID support. */
class AlertsViewHolder(view: View) : RecyclerView.ViewHolder(view) {
    val whatText: TextView = view.findViewById(R.id.whatText)
    val whenText: TextView = view.findViewById(R.id.whenText)
    val severityText: TextView = view.findViewById(R.id.severityText)
    val reminderText: TextView = view.findViewById(R.id.reminderText)
    val placeText: TextView = view.findViewById(R.id.placeText)

    init {
        view.setOnClickListener {
            val alert = alerts[adapterPosition]
            showDetailsDialog(it.context, alert)
        }
    }
}

/** Adapter for the alerts RecyclerView with DiffUtil support. */
class AlertsAdapter(private val alerts: List<AlertItem>) : RecyclerView.Adapter<AlertsViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AlertsViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.alerts_row, parent, false)
        return AlertsViewHolder(view)
    }

    override fun getItemId(position: Int): Long {
        // Return stable ID based on alert id
        return alerts[position].let { it.id.toLong() }
    }

    override fun getItemCount(): Int = alerts.size

    fun updateList(newAlerts: List<AlertItem>) {
        val diff = AlertsDiffUtil.calculateDiff(this, newAlerts)
        dispatchUpdates(diff)
    }

    private fun dispatchUpdates(diff: DiffUtil.DiffResult) {
        diff.runUpdates {
            this@AlertsAdapter.notifyItemChanged(position, payload)
        }
        diff.runRemoved { position ->
            notifyItemRemoved(position)
        }
        diff.runAdded { position ->
            notifyItemInserted(position)
        }
        diff.runMoved { oldPosition, newPosition ->
            notifyItemMoved(oldPosition, newPosition)
        }
    }
}

/** Shows details dialog for a tapped alerts card. */
fun showDetailsDialog(context: Context, alert: AlertItem) {
    val builder = AlertDialog.Builder(context)
    builder.setTitle("Alert Details")
    builder.setMessage("What: ${alert.what}\nWhen: ${alert.startsAt}\nSeverity: ${alert.severity}\nReminder: ${alert.reminderStatus}")
    builder.setPositiveButton("OK", DialogInterface.OnClickListener { _, _ -> })
    builder.show()
}