package com.rainguard.worker

import androidx.test.core.app.ApplicationProvider
import com.rainguard.data.Repository
import com.rainguard.engine.Alert
import com.rainguard.engine.AlertType
import com.rainguard.engine.RainSeverity
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.time.Instant

/**
 * Tests the DB-state guard that AlarmReceiver.onReceive calls before
 * scheduling a revalidation worker. Extracted into [validateReminder] so we
 * can verify skip conditions without wiring up WorkManager fakes.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class AlarmReceiverTest {

    private lateinit var repo: Repository
    private val alertType = "rain"
    private val stage = "48h"

    @Before
    fun setUp() {
        val ctx = ApplicationProvider.getApplicationContext<android.content.Context>()
        repo = Repository(com.rainguard.data.Db(ctx))
        // Seed a fresh location so rows reference a real location_id.
        repo.upsertTestLocation("Test", 0.0, 0.0, Instant.now().epochSecond)
    }

    @Test
    fun `guard rejects unknown event id`() {
        assertFalse(AlarmReceiver.validateReminder(repo, 999L, 1L, alertType, stage))
    }

    @Test
    fun `guard accepts event that exists and stage not yet sent`() {
        val eventId = insertActiveEvent(locationId = 1L)
        assertTrue(AlarmReceiver.validateReminder(repo, eventId, 1L, alertType, stage))
    }

    @Test
    fun `guard rejects when stage already sent`() {
        val eventId = insertActiveEvent(locationId = 1L)
        repo.recordAlert(eventId, 1L, alertType, stage, System.currentTimeMillis())
        assertFalse(AlarmReceiver.validateReminder(repo, eventId, 1L, alertType, stage))
    }

    private fun insertActiveEvent(locationId: Long): Long {
        val now = Instant.now()
        val alert = Alert(
            locationId = locationId,
            alertType = AlertType.RAIN,
            severity = RainSeverity.WARNING,
            probability = 60,
            expectedRainfall = 0.2,
            startTime = now.minusSeconds(3600),
            endTime = now.plusSeconds(3600),
            weatherCodes = listOf(61)
        )
        return repo.applyDetectedEvents(locationId, now.epochSecond, listOf(alert)).tracked.first().eventId
    }
}
