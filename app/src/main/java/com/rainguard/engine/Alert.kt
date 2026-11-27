package com.rainguard.engine

import java.time.Instant
import java.time.ZoneId
import java.time.ZonedDateTime

enum class AlertType { DRIZZLE, RAIN, STORM }

enum class RainSeverity { WARNING, STRONG, HIGH_CONFIDENCE }
enum class StormSeverity { MODERATE, SEVERE }

data class Alert(
    val locationId: Long,
    val alertType: AlertType,
    val severity: Any, // RainSeverity or StormSeverity
    val probability: Int,        // max precipitation_probability in event
    val expectedRainfall: Double, // sum of precipitation in event (mm)
    val startTime: Instant,      // UTC
    val endTime: Instant,        // UTC
    val weatherCodes: List<Int>  // codes present in this event
) {
    val startZoned: ZonedDateTime = startTime.atZone(ZoneId.systemDefault())
    val endZoned: ZonedDateTime = endTime.atZone(ZoneId.systemDefault())
}