package com.rainguard.ui

import com.rainguard.ui.HourlyAdapter.HourlyForecast
import org.junit.Test
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue

class HourlyDiffUtilTest {

    @Test
    fun `areItemsTheSame returns true for same epoch second`() {
        val old = HourlyViewHolder_(newHourlyRow(3600))
        val new_ = HourlyViewHolder_(newHourlyRow(3600))
        assertTrue(HourlyDiffUtil.areItemsTheSame(old, new_))
    }

    @Test
    fun `areItemsTheSame returns false for different epoch second`() {
        val old = HourlyViewHolder_(newHourlyRow(3600))
        val new_ = HourlyViewHolder_(newHourlyRow(7200))
        assertFalse(HourlyDiffUtil.areItemsTheSame(old, new_))
    }

    @Test
    fun `areContentsTheSame returns true for identical data`() {
        val old = HourlyViewHolder_(newHourlyRow(3600, "6 PM", "Rain likely", "68°F", "0.2in", "10 km/h"))
        val new_ = HourlyViewHolder_(newHourlyRow(3600, "6 PM", "Rain likely", "68°F", "0.2in", "10 km/h"))
        assertTrue(HourlyDiffUtil.areContentsTheSame(old, new_))
    }

    @Test
    fun `areContentsTheSame returns false for different condition`() {
        val old = HourlyViewHolder_(newHourlyRow(3600, "6 PM", "Rain likely", "68°F", "0.2in", "10 km/h"))
        val new_ = HourlyViewHolder_(newHourlyRow(3600, "6 PM", "Dry", "68°F", "0.2in", "10 km/h"))
        assertFalse(HourlyDiffUtil.areContentsTheSame(old, new_))
    }

    @Test
    fun `areContentsTheSame returns false for different temperature`() {
        val old = HourlyViewHolder_(newHourlyRow(3600, "6 PM", "Rain likely", "68°F", "0.2in", "10 km/h"))
        val new_ = HourlyViewHolder_(newHourlyRow(3600, "6 PM", "Rain likely", "72°F", "0.2in", "10 km/h"))
        assertFalse(HourlyDiffUtil.areContentsTheSame(old, new_))
    }

    @Test
    fun `areContentsTheSame returns false for different wind`() {
        val old = HourlyViewHolder_(newHourlyRow(3600, "6 PM", "Rain likely", "68°F", "0.2in", "10 km/h"))
        val new_ = HourlyViewHolder_(newHourlyRow(3600, "6 PM", "Rain likely", "68°F", "0.2in", "20 km/h"))
        assertFalse(HourlyDiffUtil.areContentsTheSame(old, new_))
    }

    @Test
    fun `areContentsTheSame returns false for different amount`() {
        val old = HourlyViewHolder_(newHourlyRow(3600, "6 PM", "Rain likely", "68°F", "0.2in", "10 km/h"))
        val new_ = HourlyViewHolder_(newHourlyRow(3600, "6 PM", "Rain likely", "68°F", "0.5in", "10 km/h"))
        assertFalse(HourlyDiffUtil.areContentsTheSame(old, new_))
    }

    private fun newHourlyRow(
        epochSecond: Long = 3600,
        timeLabel: String = "6 PM",
        condition: String = "Rain likely",
        temperature: String = "68°F",
        amount: String = "0.2in",
        wind: String = "10 km/h"
    ): HourlyForecast = HourlyForecast(
        hourEpochSecond = epochSecond,
        timeLabel = timeLabel,
        condition = condition,
        temperature = temperature,
        amount = amount,
        wind = wind
    )
}