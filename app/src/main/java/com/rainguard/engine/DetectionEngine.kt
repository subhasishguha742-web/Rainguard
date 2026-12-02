package com.rainguard.engine

import java.time.Instant

class DetectionEngine(
    private val rainThresholdProvider: () -> Int = { 50 }
) {

    data class DetectionResult(
        val alerts: List<Alert>
    )

    fun detect(locationId: Long, forecasts: List<HourlyForecast>): DetectionResult {
        val qualifyingHours = forecasts.mapNotNull { forecast ->
            val weatherType = WeatherCode.classify(forecast.weatherCode)
            val prob = forecast.precipitationProbability ?: -1

            val qualifies = when (weatherType) {
                WeatherType.DRIZZLE -> true // Always alerts, ignores threshold
                WeatherType.RAIN -> prob >= rainThresholdProvider() || (prob < 0 && (forecast.rain > 0 || forecast.showers > 0))
                WeatherType.STORM -> true // Always alerts
                WeatherType.NONE -> false
            }

            if (qualifies) {
                QualifyingHour(forecast, weatherType, prob)
            } else null
        }

        val events = groupIntoEvents(qualifyingHours)
        val alerts = events.map { event -> event.toAlert(rainThresholdProvider(), locationId) }

        return DetectionResult(alerts)
    }

    private data class QualifyingHour(
        val forecast: HourlyForecast,
        val weatherType: WeatherType,
        val probability: Int
    )

    private data class Event(
        val hours: List<QualifyingHour>,
        val weatherType: WeatherType,
        val startTime: Instant
    ) {
        fun toAlert(threshold: Int, locationId: Long): Alert {
            val sortedHours = hours.sortedBy { it.forecast.time }
            val start = sortedHours.first().forecast.time
            val end = sortedHours.last().forecast.time.plusSeconds(3600) // end of last hour

            val maxProb = sortedHours.maxOf { it.probability }
            val totalRainfall = sortedHours.sumOf { it.forecast.precipitation }
            val codes = sortedHours.map { it.forecast.weatherCode }.distinct()

            val (alertType, severity) = when (weatherType) {
                WeatherType.DRIZZLE -> AlertType.DRIZZLE to "DRIZZLE"
                WeatherType.RAIN -> {
                    val sev = when {
                        maxProb >= 85 -> RainSeverity.HIGH_CONFIDENCE
                        maxProb >= 70 -> RainSeverity.STRONG
                        else -> RainSeverity.WARNING
                    }
                    AlertType.RAIN to sev
                }
                WeatherType.STORM -> {
                    // Storm severity: code-based (95 moderate, 96/99 severe), bumped by gusts/CAPE
                    val hasSevereCode = codes.any { it == 96 || it == 99 }
                    val maxGust = sortedHours.maxOf { it.forecast.windGusts }
                    val maxCape = sortedHours.maxOf { it.forecast.cape }

                    val sev = when {
                        hasSevereCode || maxGust >= 90 || maxCape >= 1000 -> StormSeverity.SEVERE
                        else -> StormSeverity.MODERATE
                    }
                    AlertType.STORM to sev
                }
                else -> AlertType.RAIN to RainSeverity.WARNING
            }

            return Alert(
                locationId = locationId,
                alertType = alertType,
                severity = severity,
                probability = maxProb.coerceAtLeast(0),
                expectedRainfall = totalRainfall,
                startTime = start,
                endTime = end,
                weatherCodes = codes
            )
        }
    }

    private fun groupIntoEvents(hours: List<QualifyingHour>): List<Event> {
        if (hours.isEmpty()) return emptyList()

        val sorted = hours.sortedBy { it.forecast.time }
        val events = mutableListOf<Event>()
        var currentEventHours = mutableListOf<QualifyingHour>()
        var currentType: WeatherType? = null
        var eventStart: Instant = sorted.first().forecast.time

        for (hour in sorted) {
            if (currentEventHours.isEmpty()) {
                currentEventHours.add(hour)
                currentType = hour.weatherType
                eventStart = hour.forecast.time
            } else {
                val lastHour = currentEventHours.last()
                val gapHours = (hour.forecast.time.epochSecond - lastHour.forecast.time.epochSecond) / 3600

                val sameType = hour.weatherType == currentType
                val mergeableTypes = (hour.weatherType == WeatherType.RAIN && currentType == WeatherType.DRIZZLE) ||
                                   (hour.weatherType == WeatherType.DRIZZLE && currentType == WeatherType.RAIN)
                val stormStaysSeparate = hour.weatherType == WeatherType.STORM || currentType == WeatherType.STORM

                val shouldMerge = gapHours <= 1 && (sameType || mergeableTypes) && !stormStaysSeparate

                if (shouldMerge) {
                    currentEventHours.add(hour)
                    // If merging rain + drizzle, resulting type is RAIN
                    if (mergeableTypes) currentType = WeatherType.RAIN
                } else {
                    events.add(Event(currentEventHours.toList(), currentType!!, eventStart))
                    currentEventHours = mutableListOf(hour)
                    currentType = hour.weatherType
                    eventStart = hour.forecast.time
                }
            }
        }

        if (currentEventHours.isNotEmpty()) {
            events.add(Event(currentEventHours.toList(), currentType!!, eventStart))
        }

        return events
    }
}
