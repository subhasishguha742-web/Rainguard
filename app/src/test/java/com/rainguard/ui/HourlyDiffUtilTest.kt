package com.rainguard.ui

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HourlyDiffUtilTest {

    private val diff = HourlyDiff()

    private fun makeItem(
        position: Int = 0,
        time: String = "6:00 PM",
        temp: String = "68°F",
        condition: String = "Rain likely",
        precip: Double = 0.2,
        wind: String = "10 km/h"
    ) = HourlyItem(position, time, temp, condition, precip, wind)

    @Test
    fun areItemsTheSame_samePosition_returnsTrue() {
        assertTrue(diff.areItemsTheSame(makeItem(position = 5), makeItem(position = 5)))
    }

    @Test
    fun areItemsTheSame_differentPosition_returnsFalse() {
        assertFalse(diff.areItemsTheSame(makeItem(position = 5), makeItem(position = 10)))
    }

    @Test
    fun areContentsTheSame_identicalData_returnsTrue() {
        val item = makeItem()
        assertTrue(diff.areContentsTheSame(item, item))
    }

    @Test
    fun areContentsTheSame_differentCondition_returnsFalse() {
        val old = makeItem(condition = "Rain likely")
        val new = makeItem(condition = "Dry")
        assertFalse(diff.areContentsTheSame(old, new))
    }

    @Test
    fun areContentsTheSame_differentTemperature_returnsFalse() {
        val old = makeItem(temp = "68°F")
        val new = makeItem(temp = "72°F")
        assertFalse(diff.areContentsTheSame(old, new))
    }

    @Test
    fun areContentsTheSame_differentWind_returnsFalse() {
        val old = makeItem(wind = "10 km/h")
        val new = makeItem(wind = "20 km/h")
        assertFalse(diff.areContentsTheSame(old, new))
    }

    @Test
    fun areContentsTheSame_differentPrecip_returnsFalse() {
        val old = makeItem(precip = 0.2)
        val new = makeItem(precip = 0.5)
        assertFalse(diff.areContentsTheSame(old, new))
    }

    @Test
    fun areContentsTheSame_differentTime_returnsFalse() {
        val old = makeItem(time = "6:00 PM")
        val new = makeItem(time = "7:00 PM")
        assertFalse(diff.areContentsTheSame(old, new))
    }
}
