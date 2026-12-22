package com.rainguard.ui

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AlertsDiffUtilTest {

    private val diff = AlertsDiffUtil()

    private fun makeItem(
        id: String = "1",
        what: String = "Rain",
        startsAt: String = "6:00 PM",
        severity: String = "high_confidence",
        reminderStatus: String = "Will notify 10 min before",
        place: String = "Home"
    ) = AlertItem(id, what, startsAt, severity, reminderStatus, place)

    @Test
    fun areItemsTheSame_sameId_returnsTrue() {
        assertTrue(diff.areItemsTheSame(makeItem(id = "abc"), makeItem(id = "abc")))
    }

    @Test
    fun areItemsTheSame_differentId_returnsFalse() {
        assertFalse(diff.areItemsTheSame(makeItem(id = "abc"), makeItem(id = "def")))
    }

    @Test
    fun areContentsTheSame_identicalData_returnsTrue() {
        val item = makeItem()
        assertTrue(diff.areContentsTheSame(item, item))
    }

    @Test
    fun areContentsTheSame_differentWhat_returnsFalse() {
        val old = makeItem(what = "Rain")
        val new = makeItem(what = "Drizzle")
        assertFalse(diff.areContentsTheSame(old, new))
    }

    @Test
    fun areContentsTheSame_differentStartsAt_returnsFalse() {
        val old = makeItem(startsAt = "6:00 PM")
        val new = makeItem(startsAt = "7:00 PM")
        assertFalse(diff.areContentsTheSame(old, new))
    }

    @Test
    fun areContentsTheSame_differentSeverity_returnsFalse() {
        val old = makeItem(severity = "high_confidence")
        val new = makeItem(severity = "warning")
        assertFalse(diff.areContentsTheSame(old, new))
    }

    @Test
    fun areContentsTheSame_differentPlace_returnsFalse() {
        val old = makeItem(place = "Home")
        val new = makeItem(place = "Office")
        assertFalse(diff.areContentsTheSame(old, new))
    }
}
