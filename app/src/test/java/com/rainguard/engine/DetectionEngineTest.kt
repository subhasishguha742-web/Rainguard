package com.rainguard.engine

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.Instant

class DetectionEngineTest {

    private val mutableThreshold = mutableListOf(50)

    private fun createForecast(
        time: Long,
        code: Int,
        prob: Int? = null,
        precip: Double = 0.0,
        rain: Double = 0.0,
        showers: Double = 0.0,
        windGusts: Double = 20.0,
        cape: Double = 500.0
    ): HourlyForecast {
        return HourlyForecast(
            time = Instant.ofEpochSecond(time),
            temperature = 20.0,
            relativeHumidity = 80,
            precipitationProbability = prob,
            precipitation = precip,
            rain = rain,
            showers = showers,
            weatherCode = code,
            windSpeed = 10.0,
            windGusts = windGusts,
            cape = cape
        )
    }

    @Test
    fun `threshold 49 should not alert`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 61, prob = 49) // Rain code, prob 49
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(0, result.alerts.size)
    }

    @Test
    fun `threshold 50 should alert`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 61, prob = 50) // Rain code, prob 50
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(1, result.alerts.size)
    }

    @Test
    fun `threshold 51 should alert`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 61, prob = 51) // Rain code, prob 51
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(1, result.alerts.size)
    }

    @Test
    fun `custom threshold 30 percent`() {
        val engine = DetectionEngine { 30 }
        // 3h apart so each hour is its own event, not merged
        val forecasts = listOf(
            createForecast(3600, 61, prob = 29), // Below 30
            createForecast(14400, 61, prob = 30), // At 30
            createForecast(25200, 61, prob = 31) // Above 30
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(2, result.alerts.size) // 30 and 31 alert
    }

    @Test
    fun `drizzle below custom threshold still alerts`() {
        val engine = DetectionEngine { 80 }
        val forecasts = listOf(
            createForecast(3600, 51, prob = 10) // Drizzle with very low prob
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(1, result.alerts.size)
        assertEquals(AlertType.DRIZZLE, result.alerts.first().alertType)
    }

    @Test
    fun `rain codes with null probability use fallback`() {
        val engine = DetectionEngine { 50 }
        // Test all rain codes with null probability
        val rainCodes = listOf(61, 63, 65, 66, 67, 80, 81, 82)
        // 3h apart so each hour stays its own event and counts separately
        val forecasts = rainCodes.map { code ->
            createForecast(3600L + rainCodes.indexOf(code) * 10800L, code, prob = null, rain = 0.1)
        }
        val result = engine.detect(1L, forecasts)
        assertEquals(rainCodes.size, result.alerts.size)
    }

    @Test
    fun `drizzle always alerts regardless of threshold`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 51, prob = 10) // Drizzle code, low prob
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(1, result.alerts.size)
        assertEquals(AlertType.DRIZZLE, result.alerts.first().alertType)
    }

    @Test
    fun `storm always alerts`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 95, prob = 10), // Storm code, low prob
            createForecast(3600, 99, prob = 5)     // Severe storm code
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(2, result.alerts.size)
    }

    @Test
    fun `rain without probability uses rain+showers fallback`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 61, prob = null, rain = 0.5) // No prob, but has rain
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(1, result.alerts.size)
    }

    @Test
    fun `rain without probability or precipitation`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 61, prob = null, rain = 0.0, showers = 0.0)
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(0, result.alerts.size)
    }

    @Test
    fun `consecutive qualifying hours merge into one event`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 61, prob = 60),
            createForecast(7200, 61, prob = 60) // 1 hour gap
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(1, result.alerts.size)
    }

    @Test
    fun `gap larger than 1 hour creates separate events`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 61, prob = 60),
            createForecast(14400, 61, prob = 60) // 3 hour gap
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(2, result.alerts.size)
    }

    @Test
    fun `mixed rain and drizzle hours merge into rain event`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 61, prob = 60),  // Rain
            createForecast(7200, 51, prob = 10)    // Drizzle, 1 hour gap
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(1, result.alerts.size)
        assertEquals(AlertType.RAIN, result.alerts.first().alertType)
    }

    @Test
    fun `storm stays separate from rain`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 61, prob = 60),   // Rain
            createForecast(7200, 95, prob = 10),    // Storm, 1 hour gap
            createForecast(10800, 63, prob = 70)   // Rain
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(3, result.alerts.size) // Storm stays separate
    }

    @Test
    fun `rain tier warning for 50-69 probability`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 61, prob = 55)
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(RainSeverity.WARNING, result.alerts.first().severity)
    }

    @Test
    fun `rain tier strong for 70-84 probability`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 61, prob = 75)
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(RainSeverity.STRONG, result.alerts.first().severity)
    }

    @Test
    fun `rain tier high confidence for 85+ probability`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 61, prob = 85)
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(RainSeverity.HIGH_CONFIDENCE, result.alerts.first().severity)
    }

    @Test
    fun `storm severity moderate for code 95 without factors`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 95, prob = 50, windGusts = 20.0, cape = 100.0)
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(StormSeverity.MODERATE, result.alerts.first().severity)
    }

    @Test
    fun `storm severity severe for code 96 99`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 96, prob = 50) // 96 = severe
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(StormSeverity.SEVERE, result.alerts.first().severity)
    }

    @Test
    fun `storm severity bumps with high gusts`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 95, prob = 50, windGusts = 100.0) // gusts >= 90
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(StormSeverity.SEVERE, result.alerts.first().severity)
    }

    @Test
    fun `storm severity bumps with high CAPE`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 95, prob = 50, windGusts = 20.0, cape = 1500.0) // cape >= 1000
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(StormSeverity.SEVERE, result.alerts.first().severity)
    }

    @Test
    fun `no alert for clear weather codes`() {
        val engine = DetectionEngine { 50 }
        val forecasts = listOf(
            createForecast(3600, 0), // Clear
            createForecast(7200, 1), // Mainly clear
            createForecast(10800, 2) // Partly cloudy
        )
        val result = engine.detect(1L, forecasts)
        assertEquals(0, result.alerts.size)
    }

    @Test
    fun `empty forecast list returns no alerts`() {
        val engine = DetectionEngine { 50 }
        val result = engine.detect(1L, emptyList())
        assertEquals(0, result.alerts.size)
    }

    @Test
    fun `changing threshold lambda between detect calls alters results`() {
        // Shared mutable provider lets us flip the threshold mid-test.
        val provider = mutableListOf(50)
        val engine = DetectionEngine { provider[0] }
        val forecasts = listOf(createForecast(3600, 61, prob = 55))

        // With threshold 50, prob 55 exceeds → one alert.
        assertEquals(1, engine.detect(1L, forecasts).alerts.size)

        // Raise threshold above the probability — alert vanishes.
        provider[0] = 60
        assertEquals(0, engine.detect(1L, forecasts).alerts.size)

        // Lower threshold again — alert returns.
        provider[0] = 50
        assertEquals(1, engine.detect(1L, forecasts).alerts.size)
    }
}