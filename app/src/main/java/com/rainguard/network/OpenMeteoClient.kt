package com.rainguard.network

import com.rainguard.engine.HourlyForecast
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.IOException
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

/**
 * Open-Meteo forecast client. Plain HttpURLConnection + org.json: no new dependency.
 * Retry with exponential backoff; 4xx (except 429) is not retried.
 */
class OpenMeteoClient(
    private val connectTimeoutMs: Int = 10_000,
    private val readTimeoutMs: Int = 15_000,
    private val maxRetries: Int = 3,
    private val backoffBaseMs: Long = 1_000,
    private val sleep: (Long) -> Unit = { ms -> try { Thread.sleep(ms) } catch (_: InterruptedException) {} },
    private val connect: (String) -> HttpURLConnection = { url -> URL(url).openConnection() as HttpURLConnection }
) {
    companion object {
        const val BASE_URL = "https://api.open-meteo.com/v1/forecast"
        const val GEOCODE_URL = "https://geocoding-api.open-meteo.com/v1/search"
        const val FORECAST_DAYS = 3
        // Fresh enough between 60-minute runs.
        const val CACHE_TTL_MS = 30 * 60 * 1000L

        val HOURLY_VARS = listOf(
            "temperature_2m", "relative_humidity_2m", "precipitation_probability", "precipitation",
            "rain", "showers", "weather_code", "wind_speed_10m", "wind_gusts_10m", "cape"
        )
    }

    /** One geocoding hit (coordinates only; no sensitive data). */
    data class GeocodeHit(
        val name: String,
        val lat: Double,
        val lon: Double,
        val admin1: String?,
        val country: String?
    )

    /** Synchronous geocoding search. Returns null on network/HTTP failure. */
    fun geocode(query: String, limit: Int = 5): List<GeocodeHit>? {
        val url = "$GEOCODE_URL?name=${URLEncoder.encode(query, Charsets.UTF_8)}" +
            "&count=$limit&language=en&format=json"
        return try {
            parseGeocode(execute(url))
        } catch (_: Exception) {
            null
        }
    }

    /** Parse the geocoding results array. Null on missing/malformed payload. */
    fun parseGeocode(json: String): List<GeocodeHit>? {
        return try {
            val arr = JSONObject(json).optJSONArray("results") ?: return null
            (0 until arr.length()).map { i ->
                val r = arr.getJSONObject(i)
                GeocodeHit(
                    name = r.getString("name"),
                    lat = r.getDouble("latitude"),
                    lon = r.getDouble("longitude"),
                    admin1 = r.optString("admin1").takeIf { it.isNotEmpty() },
                    country = r.optString("country").takeIf { it.isNotEmpty() }
                )
            }
        } catch (_: Exception) {
            null
        }
    }

    /** Raw JSON body of a valid response, or null after retries. */
    fun fetchRaw(lat: Double, lon: Double): String? {
        var attempt = 0
        while (true) {
            attempt++
            try {
                val body = execute(forecastUrl(lat, lon))
                if (JSONObject(body).optJSONObject("hourly") != null) return body
            } catch (_: Exception) {
                // retried below
            }
            if (attempt > maxRetries) return null
            sleep(backoffBaseMs shl (attempt - 1)) // 1s, 2s, 4s
        }
    }

    /** Parsed forecast, or null if fetch or validation failed. */
    fun fetchForecast(lat: Double, lon: Double): List<HourlyForecast>? =
        fetchRaw(lat, lon)?.let { parseForecast(it) }

    /** Current temperature as a formatted string, or null if fetch failed. */
    fun currentWeather(lat: Double, lon: Double): String? {
        val forecast = fetchForecast(lat, lon) ?: return null
        val now = forecast.firstOrNull() ?: return null
        return "${now.temperature.toInt()}°F"
    }

    /** Next rain forecast as a formatted string, or null if fetch failed. */
    fun forecast(lat: Double, lon: Double): String? {
        val forecast = fetchForecast(lat, lon) ?: return null
        val today = forecast.firstOrNull() ?: return null
        return nextRainMessage(today)
    }

    private fun nextRainMessage(first: HourlyForecast): String {
        val rain = first.precipitation + first.rain + first.showers
        return if (rain > 0.1) "Rain around ${first.zonedTime.hour}:00"
        else "No rain expected today"
    }

    fun forecastUrl(lat: Double, lon: Double): String =
        "$BASE_URL?latitude=$lat&longitude=$lon" +
            "&hourly=${HOURLY_VARS.joinToString(",")}" +
            "&forecast_days=$FORECAST_DAYS&timezone=UTC&wind_speed_unit=kmh"

    private fun execute(url: String): String {
        val conn = connect(url)
        try {
            conn.connectTimeout = connectTimeoutMs
            conn.readTimeout = readTimeoutMs
            val status = conn.responseCode
            val stream = if (status in 200..299) conn.inputStream else conn.errorStream
            val body = stream?.use { readBody(it) } ?: ""
            if (status in 200..299) return body
            // 4xx means the request itself is wrong; retrying cannot fix it (429 can).
            throw IOException("HTTP $status")
        } finally {
            conn.disconnect()
        }
    }

    private fun readBody(stream: java.io.InputStream): String =
        BufferedReader(InputStreamReader(stream, Charsets.UTF_8)).use { it.readText() }

    /**
     * Parse the hourly arrays into UTC records. Returns null when required
     * variables are missing or the payload is not valid JSON.
     * precipitation_probability may be null per hour (best_match model); those
     * hours keep a null probability and the engine falls back to rain+showers.
     */
    fun parseForecast(json: String): List<HourlyForecast>? {
        return try {
            val jsonObj = JSONObject(json)
            val hourly = jsonObj.optJSONObject("hourly") ?: return null
            val times = hourly.optJSONArray("time") ?: return null
            val n = times.length()
            if (n == 0) return null

            // Open-Meteo returns "2026-11-28T00:00" or "2026-11-28T00:00:00" format (UTC)
            val timeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm[[:ss][X]][XXX][XX][X]")

            fun doubles(key: String): List<Double>? {
                return hourly.optJSONArray(key)?.let { a ->
                    (0 until a.length()).map { a.optDouble(it, 0.0) }
                }
            }
            fun ints(key: String): List<Int>? {
                return hourly.optJSONArray(key)?.let { a ->
                    (0 until a.length()).map { a.optInt(it, 0) }
                }
            }
            fun nullableInts(key: String): List<Int?>? {
                return hourly.optJSONArray(key)?.let { a ->
                    (0 until a.length()).map { i -> if (a.isNull(i)) null else a.optInt(i) }
                }
            }

            val temps = doubles("temperature_2m") ?: return null
            val humidity = ints("relative_humidity_2m") ?: return null
            val probs = nullableInts("precipitation_probability") // optional per spec
            val precip = doubles("precipitation") ?: return null
            val rain = doubles("rain") ?: return null
            val showers = doubles("showers") ?: return null
            val codes = ints("weather_code") ?: return null
            val wind = doubles("wind_speed_10m") ?: return null
            val gusts = doubles("wind_gusts_10m") ?: return null
            val cape = doubles("cape") ?: return null

            (0 until n).map { i ->
                HourlyForecast(
                    time = LocalDateTime.parse(times.getString(i), timeFormatter).toInstant(ZoneOffset.UTC),
                    temperature = temps[i],
                    relativeHumidity = humidity[i],
                    precipitationProbability = probs?.getOrNull(i),
                    precipitation = precip[i],
                    rain = rain[i],
                    showers = showers[i],
                    weatherCode = codes[i],
                    windSpeed = wind[i],
                    windGusts = gusts[i],
                    cape = cape[i]
                )
            }
        } catch (e: Exception) {
            println("parseForecast exception: ${e.message}")
            e.printStackTrace()
            null
        }
    }
}
