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

class OnboardingActivity : AppCompatActivity() {

    private val repo = Repository(Db(this))
    private val client = OpenMeteoClient()

    companion object {
        private val LOC_PERM = 2001
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        // Check if permissions are already granted
        val notifGranted = NotificationHelper.ensureNotificationPermission(this)
        val locationGranted = checkLocationPermission()

        if (notifGranted && locationGranted) {
            // Both permissions granted, go to main activity
            goToMainActivity()
            finish()
            return
        }

        // Set up skip button
        findViewById<Button>(R.id.skipPermBtn).setOnClickListener {
            goToMainActivity()
            finish()
        }

        // Set up allow permissions button
        findViewById<Button>(R.id.allowPermBtn).setOnClickListener {
            requestPermissions()
        }

        // Set up add place button
        findViewById<Button>(R.id.addPlaceBtn).setOnClickListener {
            showAddPlaceDialog()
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

    private fun goToMainActivity() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    private fun showAddPlaceDialog() {
        val input = android.widget.EditText(this)
        input.hint = getString(R.string.search_placeholder)

        AlertDialog.Builder(this)
            .setTitle(R.string.add_place_header)
            .setView(input)
            .setPositiveButton(R.string.search_btn) { _, _ ->
                val query = input.text.toString().trim()
                if (query.isEmpty()) return@setPositiveButton
                status("Searching \"$query\"…")
                Thread {
                    val client = OpenMeteoClient()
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
                                repo.saveLocation(hit.name, hit.lat, hit.lon,
                                    repo.getAllLocations().isEmpty(), true, Instant.now().epochSecond)
                                status("Saved ${hit.name}")
                            }
                            .show()
                    }
                }.start()
            }
            .setNegativeButton(android.R.string.cancel, null)
            .show()
    }

    private fun status(msg: String) {
        findViewById<TextView>(R.id.statusText).text = msg
    }
}