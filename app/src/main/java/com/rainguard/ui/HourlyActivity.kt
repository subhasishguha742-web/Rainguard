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

class HourlyActivity : AppCompatActivity() {

    private val repo = Repository(Db(this))
    private val client = OpenMeteoClient()

    companion object {
        private val LOC_PERM = 2001
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.hourly)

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
            // Already on hourly screen
        }

        findViewById<View>(R.id.tabAlerts).setOnClickListener {
            // Navigate to alerts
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

        // Load forecast for hourly data
        Thread {
            val forecast = client.hourlyForecast(primary.lat, primary.lon)
            runOnUiThread {
                if (forecast == null || forecast.isEmpty()) {
                    updateHourly(null)
                    setState(LoadState.ERROR)
                } else {
                    updateHourly(forecast)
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
                val adapter = recyclerView.adapter as? HourlyAdapter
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

    private fun updateHourly(forecast: List<HourlyForecast>?) {
        when (forecast) {
            null -> findViewById<TextView>(R.id.errorState).text = "Can't reach the weather right now"
            else -> {
                val adapter = HourlyAdapter(forecast)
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

    // ---------- tap-to-refresh ----------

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

/** DiffUtil.ItemCallback for Hourly forecast items with stable IDs. */
class HourlyDiffUtil : DiffUtil.ItemCallback<HourlyViewHolder>() {
    override fun areItemsTheSame(oldItem: HourlyViewHolder, newItem: HourlyViewHolder): Boolean {
        return oldItem.hourEpoch == newItem.hourEpoch
    }

    override fun areContentsTheSame(oldItem: HourlyViewHolder, newItem: HourlyViewHolder): Boolean {
        return oldItem.condition == newItem.condition &&
            oldItem.temperature == newItem.temperature &&
            oldItem.wind == newItem.wind &&
            oldItem.amount == newItem.amount
    }
}

/** ViewHolder for hourly forecast rows with stable ID support. */
class HourlyViewHolder(view: View) : RecyclerView.ViewHolder(view) {
    val timeText: TextView = view.findViewById(R.id.timeText)
    val emojiText: TextView = view.findViewById(R.id.emojiText)
    val conditionText: TextView = view.findViewById(R.id.conditionText)
    val temperatureText: TextView = view.findViewById(R.id.temperatureText)
    val windText: TextView = view.findViewById(R.id.windText)

    init {
        view.setOnClickListener {
            val forecast = forecasts[adapterPosition]
            showDetailsDialog(it.context, forecast)
        }
    }
}

/** Adapter for the hourly RecyclerView with DiffUtil support. */
class HourlyAdapter(private val forecasts: List<HourlyForecast>) : RecyclerView.Adapter<HourlyViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HourlyViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.hourly_row, parent, false)
        return HourlyViewHolder(view)
    }

    override fun getItemId(position: Int): Long {
        // Return stable ID based on the hour epoch second
        return forecasts[position].hourEpochSecond
    }

    override fun getItemCount(): Int = forecasts.size

    fun updateList(newForecasts: List<HourlyForecast>) {
        val diff = HourlyDiffUtil.calculateDiff(this, newForecasts)
        dispatchUpdates(diff)
    }

    private fun dispatchUpdates(diff: DiffUtil.DiffResult) {
        diff.runUpdates {
            this@HourlyAdapter.notifyItemChanged(position, payload)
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

/** Data class for hourly forecast items. */
data class HourlyForecast(
    val hourEpochSecond: Long,
    val timeLabel: String,
    val condition: String,  // "Rain likely" or "Dry"
    val temperature: String,  // e.g. "68°F"
    val amount: String,  // rainfall amount
    val wind: String  // wind speed/direction
)

/** Shows details dialog for a tapped hourly row. */
fun showDetailsDialog(context: Context, forecast: HourlyForecast) {
    val builder = AlertDialog.Builder(context)
    builder.setTitle("Hourly Details")
    builder.setMessage("Amount: ${forecast.amount}\nWind: ${forecast.wind}")
    builder.setPositiveButton("OK", DialogInterface.OnClickListener { _, _ -> })
    builder.show()
}