package com.rainguard.ui

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.rainguard.R
import com.rainguard.data.Db
import com.rainguard.data.Repository
import com.rainguard.network.OpenMeteoClient
import com.rainguard.notification.NotificationHelper
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

class HourlyActivity : AppCompatActivity() {

    private val repo = Repository(Db(this))
    private val client = OpenMeteoClient()

    companion object {
        private val LOC_PERM = 2001
    }

    private lateinit var adapter: HourlyAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.hourly)

        val locationGranted = checkLocationPermission()

        if (!locationGranted) {
            showPermissionDeniedState()
            return
        }

        setupRecyclerView()
        loadWeatherData()
    }

    private fun checkLocationPermission(): Boolean {
        val fine = Manifest.permission.ACCESS_FINE_LOCATION
        val coarse = Manifest.permission.ACCESS_COARSE_LOCATION
        return ActivityCompat.checkSelfPermission(this, fine) == PackageManager.PERMISSION_GRANTED ||
            ActivityCompat.checkSelfPermission(this, coarse) == PackageManager.PERMISSION_GRANTED
    }

    private fun showPermissionDeniedState() {
        findViewById<android.widget.TextView>(R.id.errorState).text =
            "Location permission required — saved locations keep being monitored"
        findViewById<android.widget.TextView>(R.id.errorState).visibility = android.view.View.VISIBLE
    }

    private fun setupRecyclerView() {
        adapter = HourlyAdapter { item ->
            // No details dialog - simple list for now
        }
        findViewById<RecyclerView>(R.id.recyclerView).apply {
            layoutManager = LinearLayoutManager(this@HourlyActivity)
            adapter = this@HourlyActivity.adapter
        }
    }

    private fun loadWeatherData() {
        val locations = repo.getAllLocations()
        if (locations.isEmpty()) {
            findViewById<android.widget.TextView>(R.id.emptyState).visibility = android.view.View.VISIBLE
            return
        }

        val primary = locations.first { it.isPrimary }
        findViewById<android.widget.TextView>(R.id.errorState).visibility = android.view.View.GONE

        Thread {
            val forecast = client.fetchForecast(primary.lat, primary.lon)
            runOnUiThread {
                if (forecast == null || forecast.isEmpty()) {
                    findViewById<android.widget.TextView>(R.id.errorState).text = "Can't reach the weather"
                    findViewById<android.widget.TextView>(R.id.errorState).visibility = android.view.View.VISIBLE
                    findViewById<RecyclerView>(R.id.recyclerView).visibility = android.view.View.GONE
                    findViewById<android.widget.TextView>(R.id.emptyState).visibility = android.view.View.GONE
                } else {
                    val items = forecast.take(24).mapIndexed { index, hour ->
                        HourlyItem(
                            position = index,
                            time = formatTime(hour.time),
                            temp = "${hour.temperature.toInt()}°F",
                            condition = getCondition(hour.weatherCode),
                            precip = hour.precipitation,
                            wind = "${hour.windSpeed.toInt()} km/h"
                        )
                    }
                    adapter.submitList(items)
                    findViewById<RecyclerView>(R.id.recyclerView).visibility = android.view.View.VISIBLE
                    findViewById<android.widget.TextView>(R.id.emptyState).visibility =
                        if (items.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
                }
            }
        }.start()
    }

    private fun formatTime(instant: Instant): String {
        return instant.atZone(ZoneId.systemDefault())
            .format(DateTimeFormatter.ofPattern("h:mm a"))
    }

    private fun getCondition(code: Int): String = when {
        code in listOf(51, 53, 55, 56, 57) -> "Drizzle"
        code in listOf(61, 63, 65, 66, 67, 80, 81, 82) -> "Rain"
        code in listOf(95, 96, 99) -> "Storm"
        code in 0..3 -> "Clear"
        else -> "Cloudy"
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

/** Data class for hourly item display. */
data class HourlyItem(
    val position: Int,
    val time: String,
    val temp: String,
    val condition: String,
    val precip: Double,
    val wind: String
)

/** DiffUtil for hourly items. */
class HourlyDiff : DiffUtil.ItemCallback<HourlyItem>() {
    override fun areItemsTheSame(old: HourlyItem, new: HourlyItem): Boolean = old.position == new.position
    override fun areContentsTheSame(old: HourlyItem, new: HourlyItem): Boolean = old == new
}

/** Adapter using ListAdapter. */
class HourlyAdapter(
    private val onItemClick: (HourlyItem) -> Unit
) : ListAdapter<HourlyItem, HourlyViewHolder>(HourlyDiff()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HourlyViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_2, parent, false)
        return HourlyViewHolder(view, onItemClick)
    }

    override fun onBindViewHolder(holder: HourlyViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}

/** ViewHolder for hourly items. */
class HourlyViewHolder(
    view: View,
    private val onItemClick: (HourlyItem) -> Unit
) : RecyclerView.ViewHolder(view) {

    private val text1: TextView = view.findViewById(android.R.id.text1)
    private val text2: TextView = view.findViewById(android.R.id.text2)

    fun bind(item: HourlyItem) {
        text1.text = "${item.time} · ${item.temp} · ${item.condition}"
        text2.text = "Wind: ${item.wind}"
        itemView.setOnClickListener { onItemClick(item) }
    }
}
