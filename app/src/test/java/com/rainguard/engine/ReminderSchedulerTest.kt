package com.rainguard.engine

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The clock is injectable: every method takes `now` in epoch seconds, so the
 * scheduler is a pure function and runs on the JVM.
 */
class ReminderSchedulerTest {

    // Event starts at 10_000_000 s; stages at 48h, 24h, 6h, 1h before.
    private val start = 10_000_000L
    private val f48 = start - 48L * 3600
    private val f24 = start - 24L * 3600
    private val f6 = start - 6L * 3600
    private val f1 = start - 3600

    @Test
    fun `pendingAlarms lists all unsent stages still ahead of now`() {
        // Pick `now` well before f48 so even the 48h stage is beyond the grace window.
        val now = f48 - 10_000L
        val pending = ReminderScheduler.pendingAlarms(start, now, emptySet())
        assertEquals(mapOf("48h" to f48, "24h" to f24, "6h" to f6, "1h" to f1), pending)
    }

    @Test
    fun `pendingAlarms drops sent and already-due stages`() {
        val now = f6 + 60 // 6h stage just went due (grace 300s), 1h ahead
        val pending = ReminderScheduler.pendingAlarms(start, now, setOf("48h", "24h"))
        assertEquals(mapOf("1h" to f1), pending)
    }

    @Test
    fun `pendingAlarms is empty once every unsent stage is due`() {
        val now = f1 + ReminderScheduler.GRACE_SECONDS
        // All stages are past grace, so no alarms remain pending.
        assertEquals(0, ReminderScheduler.pendingAlarms(start, now, emptySet()).size)
        // But nearestOverdueStage still fires the latest-due one (1h) because
        // its check is `fire <= now + GRACE`, not strictly overdue-only.
        assertEquals("1h", ReminderScheduler.nearestOverdueStage(start, now, emptySet()))
    }

    @Test
    fun `nearestOverdueStage sends only the nearest applicable stage`() {
        val now = f1 + 100 // 1h and 6h both due, 48/24 not yet
        assertEquals("1h", ReminderScheduler.nearestOverdueStage(start, now, emptySet()))
        // After the 1h reminder is recorded, the next late detection gives 6h.
        assertEquals("6h", ReminderScheduler.nearestOverdueStage(start, now, setOf("1h")))
    }

    @Test
    fun `nearestOverdueStage respects the grace window`() {
        val now = f1 - 300 // exactly at the edge of the 1h grace
        assertEquals("1h", ReminderScheduler.nearestOverdueStage(start, now, emptySet()))
        // Move back just before the 1h grace starts; all earlier stages are long past,
        // but we simulate they were already sent so nothing new is reported.
        assertNull(ReminderScheduler.nearestOverdueStage(start, f1 - 301, setOf("48h", "24h", "6h")))
    }

    @Test
    fun `mergedPendingAlarms takes the earliest fire time per stage`() {
        val startB = start + 2 * 3600 // a later event
        val merged = ReminderScheduler.mergedPendingAlarms(
            0L,
            listOf(
                ReminderScheduler.StagePlan(start, emptySet()),
                ReminderScheduler.StagePlan(startB, setOf("48h")),
            )
        )
        assertEquals(f48, merged["48h"])
        assertEquals(f24, merged["24h"])
        // Both events have 6h and 1h; the earlier event (start) yields the minimum.
        assertEquals(f6, merged["6h"])
        assertEquals(f1, merged["1h"])
    }

    @Test
    fun `nearestOverdueStage returns null only when all unsent stages are ahead`() {
        // No stage has reached its fire time — earliest un-sent stage is 48h.
        val now = f48 - 10_000L
        assertNull(ReminderScheduler.nearestOverdueStage(start, now, emptySet()))
    }

    @Test
    fun `nearestOverdueStage returns null when every unsent stage is beyond now`() {
        // All four stages lie in the future; the condition `fire <= now+GRACE` never holds.
        val now = f48 - 1_000L
        assertNull(ReminderScheduler.nearestOverdueStage(start, now, emptySet()))
    }

    @Test
    fun `nearestOverdueStage skips already-sent stages entirely`() {
        val now = f1 + 100L // 1h and earlier stages are due
        // Even though 1h is the latest, it's already sent → falls back to 6h.
        assertEquals("6h", ReminderScheduler.nearestOverdueStage(start, now, setOf("1h")))
        // Sent everything but 48h — since 48h is far past due, the moving grace window
        // still includes it; the method returns the lone remaining stage.
        assertEquals("48h", ReminderScheduler.nearestOverdueStage(start, now, setOf("1h", "6h", "24h")))
        // Only null when no unsent stage satisfies fire <= now+GRACE (all ahead).
        assertNull(ReminderScheduler.nearestOverdueStage(start, f48 - 1_000L, emptySet()))
    }

    @Test
    fun `mergedPendingAlarms keeps only future alarms within grace`() {
        // Now is at the 1h mark. Event A's 1h alarm has fired (sent); its 6h/24h/48h
        // are past-due so excluded from pending. Event B starts 10 s later and all
        // its stages are similarly past-due → neither contributes anything.
        val planA = ReminderScheduler.StagePlan(start, setOf("1h"))
        val planB = ReminderScheduler.StagePlan(start + 10L, setOf())
        val merged = ReminderScheduler.mergedPendingAlarms(f1, listOf(planA, planB))
        assertTrue(merged.isEmpty())
    }
}
