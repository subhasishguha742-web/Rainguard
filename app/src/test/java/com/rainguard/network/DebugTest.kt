package com.rainguard.network

import com.rainguard.engine.HourlyForecast
import org.junit.Test
import java.time.Instant

class DebugTest {

    @Test
    fun `debug parse valid`() {
        val client = OpenMeteoClient()
        val VALID_JSON = """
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

        val forecasts = client.parseForecast(VALID_JSON)
        println("Forecasts: $forecasts")
        println("Size: ${forecasts?.size}")
        forecasts?.forEach { println(it) }
    }
}