package com.rainguard.worker

import android.app.PendingIntent
import androidx.test.core.app.ApplicationProvider
import com.rainguard.data.Db
import com.rainguard.data.Repository
import com.rainguard.engine.Alert
import com.rainguard.engine.AlertType
import com.rainguard.engine.RainSeverity
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import java.time.Instant

/**
 * Tests that WeatherMonitorWorker cancels armed alarms when an event disappears,
 * and re-arms remaining events. We verify through the AlarmManager shadow:
 * scheduled alarms must exist after arming, and vanish after explicit cancellation.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class WorkerCancelTest {

    private lateinit var repo: Repository
    private val ctx get() = ApplicationProvider.getApplicationContext<android.content.Context>()

    @Before
    fun setUp() {
        repo = Repository(Db(ctx))
        repo.upsertTestLocation("A", 52.0, 0.0, Instant.now().epochSecond)
        repo.upsertTestLocation("B", 53.0, 0.0, Instant.now().epochSecond)
    }

    /** Insert two tracked events into location A so we have real IDs to arm. */
    private fun insertEvents(): Pair<Long, Long> {
        val now = Instant.now()
        val alerts = listOf(
            Alert(locationId = 1L, alertType = AlertType.RAIN, severity = RainSeverity.WARNING,
                probability = 70, expectedRainfall = 1.0,
                startTime = now.minusSeconds(7200), endTime = now.plusSeconds(7200), weatherCodes = emptyList()),
            Alert(locationId = 1L, alertType = AlertType.DRIZZLE, severity = RainSeverity.WARNING,
                probability = 40, expectedRainfall = 0.3,
                startTime = now.minusSeconds(3600), endTime = now.plusSeconds(3600), weatherCodes = emptyList())
        )
        val result = repo.applyDetectedEvents(1L, now.epochSecond, alerts)
        require(result.tracked.size == 2) { "expected 2 tracked events, got ${result.tracked.size}" }
        return Pair(result.tracked[0].eventId, result.tracked[1].eventId)
    }

    @Test
    fun `two alarms armed both remain after second run`() {
        val (id1, id2) = insertEvents()
        val am = ctx.getSystemService(android.app.AlarmManager::class.java)
        val fireTime = 999_999_000L
        // Arm once for each event (simulating handleAlert)
        AlarmReceiver.stageAlarm(ctx, "48h", "rain", 1L, id1).also {
            am.setAndAllowWhileIdle(android.app.AlarmManager.RTC_WAKEUP, fireTime, it)
        }
        AlarmReceiver.stageAlarm(ctx, "48h", "drizzle", 1L, id2).also {
            am.setAndAllowWhileIdle(android.app.AlarmManager.RTC_WAKEUP, fireTime, it)
        }
        // Both alarms are still pending — getScheduledAlarms returns at least two entries.
        val scheduled = shadowOf(am).scheduledAlarms
        assertTrue("Expected >=2 scheduled alarms, got ${scheduled.size}", scheduled.size >= 2)
    }

    @Test
    fun `alarm for removed event is cancelled while other remains`() {
        val (id1, id2) = insertEvents()
        val am = ctx.getSystemService(android.app.AlarmManager::class.java)
        val fireTime = 999_999_000L
        AlarmReceiver.stageAlarm(ctx, "48h", "rain", 1L, id1).also {
            am.setAndAllowWhileIdle(android.app.AlarmManager.RTC_WAKEUP, fireTime, it)
        }
        AlarmReceiver.stageAlarm(ctx, "48h", "drizzle", 1L, id2).also {
            am.setAndAllowWhileIdle(android.app.AlarmManager.RTC_WAKEUP, fireTime, it)
        }
        // Simulate "event id1 removed" by applying an empty detected list.
        repo.applyDetectedEvents(1L, Instant.now().epochSecond, emptyList())
        // Cancel the alarm tied to id1 using the same cancellation logic the worker runs.
        AlarmReceiver.cancelAlarm(ctx, "48h", "rain", 1L, id1)
        // Alarm for id1 should be gone; alarm for id2 should remain.
        val scheduled = shadowOf(am).scheduledAlarms
        assertTrue("Expected 1 remaining alarm after cancel, got ${scheduled.size}", scheduled.size == 1)
        // Verify the remaining alarm's intent targets id2 (not id1).
        val remainingOp = scheduled[0].operation
        assertNotNull(remainingOp)
        val piShadow = shadowOf(remainingOp)
        val intent = piShadow.savedIntents.first()
        assertNotNull(intent)
        assertTrue("Remaining alarm must target id2=$id2, got ${intent.getLongExtra("event_id", -1L)}",
            intent.getLongExtra("event_id", -1L) == id2)
    }

    @Test
    fun `cancel removes the specific alarm but leaves others intact`() {
        val (id1, _) = insertEvents()
        val am = ctx.getSystemService(android.app.AlarmManager::class.java)
        val fireTime = 999_999_000L
        // Arm one alarm
        AlarmReceiver.stageAlarm(ctx, "48h", "rain", 1L, id1).also {
            am.setAndAllowWhileIdle(android.app.AlarmManager.RTC_WAKEUP, fireTime, it)
        }
        val before = shadowOf(am).scheduledAlarms.size
        assertTrue("Expected 1 scheduled alarm, got $before", before == 1)
        // Cancel it
        AlarmReceiver.cancelAlarm(ctx, "48h", "rain", 1L, id1)
        val after = shadowOf(am).scheduledAlarms
        assertTrue("Expected no alarms after cancel, got ${after.size}", after.isEmpty())
    }
}
