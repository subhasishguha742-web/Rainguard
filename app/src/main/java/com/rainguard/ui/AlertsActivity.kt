package com.rainguard.ui

import android.Manifest
import android.app.AlertDialog
import android.content.Context
import android.content.DialogInterface
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.rainguard.R
import com.rainguard.data.Db
import com.rainguard.data.Repository
import com.rainguard.engine.HourlyForecast
import com.rainguard.network.OpenMeteoClient
import com.rainguard.notification.NotificationHelper
import org.json.JSONObject
import java.time.Instant
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

class AlertsActivity : AppCompatActivity() {

    private val repo = Repository(Db(this))
    private val client = OpenMeteoClient()

    companion object {
        private val LOC_PERM = 2002
    }

    private lateinit var adapter: AlertsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.alerts)

        // Check if permissions are already granted
        val notifGranted = NotificationHelper.ensureNotificationPermission(this)
        val locationGranted = checkLocationPermission()

        if (!notifGranted || !locationGranted) {
            showPermissionDeniedState()
            return
        }

        setupRecyclerView()
        setupTabListeners()
        loadWeatherData()
    }

    private fun checkLocationPermission(): Boolean {
        val fine = Manifest.permission.ACCESS_FINE_LOCATION
        val coarse = Manifest.permission.ACCESS_COARSE_LOCATION
        return ActivityCompat.checkSelfPermission(this, fine) == PackageManager.PERMISSION_GRANTED ||
            ActivityCompat.checkSelfPermission(this, coarse) == PackageManager.PERMISSION_GRANTED
    }

    private fun showPermissionDeniedState() {
        findViewById<TextView>(R.id.errorState).text =
            "Location permission required — saved locations keep being monitored"
        findViewById<TextView>(R.id.errorState).visibility = View.VISIBLE
    }

    private fun setupRecyclerView() {
        adapter = AlertsAdapter { alertItem ->
            showDetailsDialog(this, alertItem)
        }
        findViewById<RecyclerView>(R.id.recyclerView).apply {
            layoutManager = LinearLayoutManager(this@AlertsActivity)
            adapter = this@AlertsActivity.adapter
        }
    }

    private fun setupTabListeners() {
        findViewById<RadioButton>(R.id.upcomingRadio).setOnCheckedChangeListener { _, _ ->
            loadUpcomingAlerts()
        }
        findViewById<RadioButton>(R.id.pastRadio).setOnCheckedChangeListener { _, _ ->
            loadPastAlerts()
        }
        // Start with upcoming
        loadUpcomingAlerts()
    }

    private fun loadWeatherData() {
        val locations = repo.getAllLocations()
        if (locations.isEmpty()) {
            findViewById<TextView>(R.id.emptyState).visibility = View.VISIBLE
            return
        }
        loadUpcomingAlerts()
    }

    private fun loadUpcomingAlerts() {
        val locations = repo.getAllLocations()
        if (locations.isEmpty()) return
        val primary = locations.first { it.isPrimary }
        val forecast = client.fetchForecast(primary.lat, primary.lon) ?: return

        // Convert forecasts to alert items
        val alertItems = forecast.mapIndexedNotNull { index, hour ->
            val precip = hour.precipitation + hour.rain + hour.showers
            if (precip > 0.1) {
                AlertItem(
                    id = "${primary.id}-${index}",
                    what = getAlertType(hour.weatherCode),
                    startsAt = formatTime(hour.time),
                    severity = getSeverity(hour),
                    reminderStatus = "Will notify ${hour.zonedTime.minute} min before",
                    place = primary.name
                )
            } else null
        }

        adapter.submitList(alertItems)
        findViewById<TextView>(R.id.errorState).visibility = View.GONE
        findViewById<TextView>(R.id.emptyState).visibility =
            if (alertItems.isEmpty()) View.VISIBLE else View.GONE
        findViewById<RecyclerView>(R.id.recyclerView).visibility =
            if (alertItems.isEmpty()) View.GONE else View.VISIBLE
    }

    private fun loadPastAlerts() {
        adapter.submitList(emptyList())
    }

    private fun getAlertType(code: Int): String = when {
        code in listOf(51, 53, 55, 56, 57) -> "Drizzle"
        code in listOf(61, 63, 65, 66, 67, 80, 81, 82) -> "Rain"
        code in listOf(95, 96, 99) -> "Storm"
        else -> "Weather"
    }

    private fun getSeverity(hour: HourlyForecast): String {
        val rain = hour.precipitation + hour.rain + hour.showers
        return when {
            hour.weatherCode in listOf(95, 96, 99) ->
                "severe"
            rain >= 0.5 -> "high_confidence"
            rain >= 0.1 -> "strong"
            else -> "warning"
        }
    }

    private fun formatTime(instant: Instant): String {
        return instant.atZone(ZoneId.systemDefault())
            .format(DateTimeFormatter.ofPattern("h:mm a"))
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>,
                                            grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (grantResults.isNotEmpty() && grantResults.all { it == PackageManager.PERMISSION_GRANTED }) {
            loadWeatherData()
        } else {
            Toast.makeText(this, "Location permission not granted — saved locations keep being monitored",
                Toast.LENGTH_LONG).show()
        }
    }
}

/** Data class for alert items displayed in the UI. */
data class AlertItem(
    val id: String,
    val what: String,
    val startsAt: String,
    val severity: String,
    val reminderStatus: String,
    val place: String
)

/** DiffUtil.ItemCallback for Alerts items with stable IDs. */
class AlertsDiffCallback : DiffUtil.ItemCallback<AlertItem>() {
    override fun areItemsTheSame(oldItem: AlertItem, newItem: AlertItem): Boolean = oldItem.id == newItem.id
    override fun areContentsTheSame(oldItem: AlertItem, newItem: AlertItem): Boolean = oldItem == newItem
}

/** Type alias so tests can import AlertsDiffUtil independently of Android views. */
typealias AlertsDiffUtil = AlertsDiffCallback

/** Adapter using ListAdapter for DiffUtil support. */
class AlertsAdapter(
    private val onItemClick: (AlertItem) -> Unit
) : ListAdapter<AlertItem, AlertsViewHolder>(AlertsDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AlertsViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_2, parent, false)
        return AlertsViewHolder(view, onItemClick)
    }

    override fun onBindViewHolder(holder: AlertsViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}

/** ViewHolder for alerts cards. */
class AlertsViewHolder(
    view: View,
    private val onItemClick: (AlertItem) -> Unit
) : RecyclerView.ViewHolder(view) {

    private val text1: TextView = view.findViewById(android.R.id.text1)
    private val text2: TextView = view.findViewById(android.R.id.text2)

    fun bind(item: AlertItem) {
        text1.text = "${item.what} • ${item.startsAt} • ${item.place}"
        text2.text = "${item.severity} • ${item.reminderStatus}"
        itemView.setOnClickListener { onItemClick(item) }
    }
}

/** Shows details dialog for a tapped alerts card. */
fun showDetailsDialog(context: Context, alert: AlertItem) {
    AlertDialog.Builder(context)
        .setTitle("Alert Details")
        .setMessage("Type: ${alert.what}\nWhen: ${alert.startsAt}\nSeverity: ${alert.severity}\nLocation: ${alert.place}")
        .setPositiveButton("OK", DialogInterface.OnClickListener { _, _ -> })
        .show()
}