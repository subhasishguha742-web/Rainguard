package com.rainguard.engine

enum class WeatherType {
    NONE,
    DRIZZLE,
    RAIN,
    STORM
}

object WeatherCode {
    // WMO weather codes: https://open-meteo.com/en/docs#weathervariable
    private val DRIZZLE_CODES = listOf(51, 53, 55, 56, 57)
    private val RAIN_CODES = listOf(61, 63, 65, 66, 67, 80, 81, 82)
    private val STORM_CODES = listOf(95, 96, 99)

    fun classify(code: Int): WeatherType {
        return when {
            code in DRIZZLE_CODES -> WeatherType.DRIZZLE
            code in RAIN_CODES -> WeatherType.RAIN
            code in STORM_CODES -> WeatherType.STORM
            else -> WeatherType.NONE
        }
    }

    fun isDrizzle(code: Int) = code in DRIZZLE_CODES
    fun isRain(code: Int) = code in RAIN_CODES
    fun isStorm(code: Int) = code in STORM_CODES
}