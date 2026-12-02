package com.rainguard.network

import com.rainguard.engine.HourlyForecast
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.time.Instant

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class OpenMeteoClientTest {

    // Valid minimal response from Open-Meteo
    private val VALID_JSON = """
        {
            "hourly": {
                "time": ["2024-01-15T12:00:00Z", "2024-01-15T13:00:00Z"],
                "temperature_2m": [20.5, 21.0],
                "relative_humidity_2m": [80, 75],
                "precipitation_probability": [60, 70],
                "precipitation": [0.2, 0.5],
                "rain": [0.1, 0.3],
                "showers": [0.1, 0.2],
                "weather_code": [61, 63],
                "wind_speed_10m": [10.0, 12.0],
                "wind_gusts_10m": [20.0, 25.0],
                "cape": [100.0, 200.0]
            }
        }
    """.trimIndent()

    // Response missing optional precipitation_probability
    private val MISSING_PROB_JSON = """
        {
            "hourly": {
                "time": ["2024-01-15T12:00:00Z"],
                "temperature_2m": [20.5],
                "relative_humidity_2m": [80],
                "precipitation": [0.2],
                "rain": [0.1],
                "showers": [0.1],
                "weather_code": [61],
                "wind_speed_10m": [10.0],
                "wind_gusts_10m": [20.0],
                "cape": [100.0]
            }
        }
    """.trimIndent()

    // Invalid JSON
    private val INVALID_JSON = """{"hourly": {"time": ["invalid"}}}"""

    // Response with null precipitation_probability entries
    private val NULL_PROB_JSON = """
        {
            "hourly": {
                "time": ["2024-01-15T12:00:00Z", "2024-01-15T13:00:00Z"],
                "temperature_2m": [20.5, 21.0],
                "relative_humidity_2m": [80, 75],
                "precipitation_probability": [60, null],
                "precipitation": [0.2, 0.5],
                "rain": [0.1, 0.3],
                "showers": [0.1, 0.2],
                "weather_code": [61, 63],
                "wind_speed_10m": [10.0, 12.0],
                "wind_gusts_10m": [20.0, 25.0],
                "cape": [100.0, 200.0]
            }
        }
    """.trimIndent()

    @Test
    fun `parse valid response returns all fields`() {
        val client = OpenMeteoClient()
        val forecasts = client.parseForecast(VALID_JSON)
        println("DEBUG: forecasts = $forecasts")
        println("DEBUG: size = ${forecasts?.size}")
        forecasts?.forEach { println("DEBUG: $it") }
        assertNotNull(forecasts)
        assertEquals(2, forecasts!!.size)

        forecasts?.let {
            val first = it[0]
            assertEquals(Instant.parse("2024-01-15T12:00:00Z"), first.time)
            assertEquals(20.5, first.temperature, 0.001)
            assertEquals(80, first.relativeHumidity)
            assertEquals(60, first.precipitationProbability ?: -1)
            assertEquals(0.2, first.precipitation, 0.001)
            assertEquals(0.1, first.rain, 0.001)
            assertEquals(0.1, first.showers, 0.001)
            assertEquals(61, first.weatherCode)
            assertEquals(10.0, first.windSpeed, 0.001)
            assertEquals(20.0, first.windGusts, 0.001)
            assertEquals(100.0, first.cape, 0.001)
        }
    }

    @Test
    fun `parse missing precipitation_probability returns null for prob`() {
        val client = OpenMeteoClient()
        val forecasts = client.parseForecast(MISSING_PROB_JSON)
        assertNotNull(forecasts)
        assertEquals(1, forecasts!!.size)
        assertNull(forecasts!![0].precipitationProbability)
    }

    @Test
    fun `parse null precipitation_probability entry returns null for that hour`() {
        val client = OpenMeteoClient()
        val forecasts = client.parseForecast(NULL_PROB_JSON)
        assertNotNull(forecasts)
        assertEquals(2, forecasts!!.size)
        assertEquals(60, forecasts!![0].precipitationProbability ?: -1)
        assertNull(forecasts!![1].precipitationProbability)
    }

    @Test
    fun `parse invalid json returns null`() {
        val client = OpenMeteoClient()
        val forecasts = client.parseForecast(INVALID_JSON)
        assertNull(forecasts)
    }

    @Test
    fun `parse empty hourly array returns null`() {
        val client = OpenMeteoClient()
        val forecasts = client.parseForecast("""{"hourly": {"time": []}}""")
        assertNull(forecasts)
    }

    @Test
    fun `parse missing hourly object returns null`() {
        val client = OpenMeteoClient()
        val forecasts = client.parseForecast("""{"daily": {}}""")
        assertNull(forecasts)
    }

    @Test
    fun `parse geocode results`() {
        val client = OpenMeteoClient()
        val json = """
            {"results": [
                {"name": "Köln", "latitude": 50.93, "longitude": 6.96,
                 "admin1": "Nordrhein-Westfalen", "country": "Germany"},
                {"name": "Colonia", "latitude": 25.47, "longitude": 112.45}
            ]}
        """.trimIndent()
        val hits = client.parseGeocode(json)
        assertNotNull(hits)
        assertEquals(2, hits!!.size)
        assertEquals("Köln", hits[0].name)
        assertEquals(50.93, hits[0].lat, 0.0001)
        assertEquals("Nordrhein-Westfalen", hits[0].admin1)
        assertEquals("Germany", hits[0].country)
        assertNull(hits[1].admin1) // missing fields become null, not ""
        assertNull(hits[1].country)
    }

    @Test
    fun `parse geocode empty or malformed returns null`() {
        val client = OpenMeteoClient()
        assertEquals(emptyList<OpenMeteoClient.GeocodeHit>(), client.parseGeocode("""{"results": []}""")) // empty but valid results
        assertNull(client.parseGeocode("""{"status": "OK"}""")) // no results array
        assertNull(client.parseGeocode("not json"))
    }

    @Test
    fun `geocode failure returns null`() {
        // No network in unit tests: inject a connect that always fails.
        val client = OpenMeteoClient(
            connect = { throw java.io.IOException("no network in tests") }
        )
        assertNull(client.geocode("New York"))
    }

    @Test
    fun `forecast url contains correct parameters`() {
        val client = OpenMeteoClient()
        val url = client.forecastUrl(52.52, 13.41)
        assertTrue(url.contains("latitude=52.52"))
        assertTrue(url.contains("longitude=13.41"))
        assertTrue(url.contains("forecast_days=3"))
        assertTrue(url.contains("timezone=UTC"))
        assertTrue(url.contains("wind_speed_unit=kmh"))
        assertTrue(url.contains("temperature_2m"))
        assertTrue(url.contains("precipitation_probability"))
}
}