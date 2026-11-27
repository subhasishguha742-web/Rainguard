package com.rainguard.engine

import java.time.Instant
import java.time.ZoneOffset
import java.time.ZonedDateTime

data class HourlyForecast(
    val time: Instant,                    // UTC timestamp
    val temperature: Double,              // °C
    val relativeHumidity: Int,            // %
    val precipitationProbability: Int?,   // % (nullable - may be missing)
    val precipitation: Double,            // mm
    val rain: Double,                     // mm
    val showers: Double,                  // mm
    val weatherCode: Int,                 // WMO code
    val windSpeed: Double,                // km/h
    val windGusts: Double,                // km/h
    val cape: Double                      // J/kg
) {
    val zonedTime: ZonedDateTime = time.atZone(ZoneOffset.UTC)
}