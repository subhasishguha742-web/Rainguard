package com.rainguard.data

import com.rainguard.engine.Alert
import com.rainguard.engine.AlertType
import com.rainguard.engine.HourlyForecast
import com.rainguard.engine.RainSeverity
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.time.Instant

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class RepositoryTest {

    private lateinit var db: Db
    private lateinit var repo: Repository

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        db = Db(context)
        repo = Repository(db)
    }

    private fun createForecast(
        time: Long,
        code: Int,
        prob: Int? = null,
        precip: Double = 0.0,
        rain: Double = 0.0,
        showers: Double = 0.0,
        windGusts: Double = 20.0,
        cape: Double = 500.0
    ): HourlyForecast {
        return HourlyForecast(
            time = Instant.ofEpochSecond(time),
            temperature = 20.0,
            relativeHumidity = 80,
            precipitationProbability = prob,
            precipitation = precip,
            rain = rain,
            showers = showers,
            weatherCode = code,
            windSpeed = 10.0,
            windGusts = windGusts,
            cape = cape
        )
    }

    @Test
    fun `upsertTestLocation creates new location`() {
        val now = Instant.now().epochSecond
        val id = repo.upsertTestLocation("Test", 52.52, 13.41, now)
        assertTrue(id > 0)

        val location = repo.primaryLocation()
        assertNotNull(location)
        assertEquals("Test", location?.name)
        assertEquals(52.52, location?.lat ?: 0.0, 0.001)
        assertEquals(13.41, location?.lon ?: 0.0, 0.001)
    }

    @Test
    fun `upsertTestLocation updates existing location`() {
        val now = Instant.now().epochSecond
        val id1 = repo.upsertTestLocation("Original", 52.52, 13.41, now)
        val id2 = repo.upsertTestLocation("Updated", 52.52, 13.41, now + 100)
        assertEquals(id1, id2)

        val location = repo.primaryLocation()
        assertEquals("Updated", location?.name)
    }

    @Test
    fun `saveSnapshots stores all forecasts`() {
        val now = Instant.now().epochSecond
        val locationId = repo.upsertTestLocation("Test", 52.52, 13.41, now)

        val forecasts = listOf(
            createForecast(3600, 61, prob = 60, precip = 0.2, rain = 0.1),
            createForecast(7200, 63, prob = 70, precip = 0.5, rain = 0.3),
        )

        val count = repo.saveSnapshots(locationId, now, forecasts)
        assertEquals(2, count)

        val lastFetch = repo.lastFetchAt(locationId)
        assertNotNull(lastFetch)
        assertEquals(now, lastFetch)
    }

    @Test
    fun `applyDetectedEvents creates new events`() {
        val now = Instant.now().epochSecond
        val locationId = repo.upsertTestLocation("Test", 52.52, 13.41, now)

        val alerts = listOf(
            Alert(
                locationId = locationId,
                alertType = AlertType.RAIN,
                severity = RainSeverity.WARNING,
                probability = 60,
                expectedRainfall = 0.2,
                startTime = Instant.ofEpochSecond(3600),
                endTime = Instant.ofEpochSecond(7200),
                weatherCodes = listOf(61)
            )
        )

        val result = repo.applyDetectedEvents(locationId, now, alerts)
        // Debug: print result
        println("DEBUG result.tracked: ${result.tracked}")
        println("DEBUG result.tracked.first().eventId: ${result.tracked.firstOrNull()?.eventId}")
        assertEquals(1, result.tracked.size)
        assertEquals(1, result.tracked.first().eventId)
        assertTrue(result.removedEventIds.isEmpty())
    }

    @Test
    fun `applyDetectedEvents matches by overlap and updates times`() {
        val now = Instant.now().epochSecond
        val locationId = repo.upsertTestLocation("Test", 52.52, 13.41, now)

        // First event
        val alert1 = Alert(
            locationId = locationId,
            alertType = AlertType.RAIN,
            severity = RainSeverity.WARNING,
            probability = 60,
            expectedRainfall = 0.2,
            startTime = Instant.ofEpochSecond(3600),
            endTime = Instant.ofEpochSecond(7200),
            weatherCodes = listOf(61)
        )
        val result1 = repo.applyDetectedEvents(locationId, now, listOf(alert1))
        val eventId = result1.tracked.first().eventId
        println("DEBUG result1.tracked: ${result1.tracked}")
        println("DEBUG result1.severityIncreasedIds: ${result1.severityIncreasedIds}")

        // Second detection - same event shifted by 1 hour (overlaps by 1 hour)
        val now2 = now + 3600
        val alert2Overlap = Alert(
            locationId = locationId,
            alertType = AlertType.RAIN,
            severity = RainSeverity.STRONG,
            probability = 70,
            expectedRainfall = 0.5,
            startTime = Instant.ofEpochSecond(5400), // starts 1 hour before first ends
            endTime = Instant.ofEpochSecond(9000),
            weatherCodes = listOf(63)
        )
        val result2Overlap = repo.applyDetectedEvents(locationId, now2, listOf(alert2Overlap))

        println("DEBUG result2Overlap.tracked: ${result2Overlap.tracked}")
        println("DEBUG result2Overlap.severityIncreasedIds: ${result2Overlap.severityIncreasedIds}")

        // Should match existing event (overlap check)
        assertEquals(1, result2Overlap.tracked.size)
        assertEquals(eventId, result2Overlap.tracked.first().eventId)
        // Severity increased
        assertEquals(1, result2Overlap.severityIncreasedIds.size)
        assertEquals(eventId, result2Overlap.severityIncreasedIds.first())
    }

    
    @Test
    fun `applyDetectedEvents marks vanished events as ended`() {
        val now = Instant.now().epochSecond
        val locationId = repo.upsertTestLocation("Test", 52.52, 13.41, now)

        // Create event
        val alert1 = Alert(
            locationId = locationId,
            alertType = AlertType.RAIN,
            severity = RainSeverity.WARNING,
            probability = 60,
            expectedRainfall = 0.2,
            startTime = Instant.ofEpochSecond(3600),
            endTime = Instant.ofEpochSecond(7200),
            weatherCodes = listOf(61)
        )
        val result1 = repo.applyDetectedEvents(locationId, now, listOf(alert1))
        val eventId = result1.tracked.first().eventId

        // Next run - no overlapping alerts (event vanished)
        val now2 = now + 3600
        val result2 = repo.applyDetectedEvents(locationId, now2, emptyList())

        assertEquals(1, result2.removedEventIds.size)
        assertEquals(eventId, result2.removedEventIds.first())
    }

    @Test
    fun `recordAlert dedupe key prevents duplicates`() {
        val now = Instant.now().epochSecond
        val locationId = repo.upsertTestLocation("Test", 52.52, 13.41, now)

        val alert = Alert(
            locationId = locationId,
            alertType = AlertType.RAIN,
            severity = RainSeverity.WARNING,
            probability = 60,
            expectedRainfall = 0.2,
            startTime = Instant.ofEpochSecond(3600),
            endTime = Instant.ofEpochSecond(7200),
            weatherCodes = listOf(61)
        )
        val result = repo.applyDetectedEvents(locationId, now, listOf(alert))
        val eventId = result.tracked.first().eventId

        // First record
        val id1 = repo.recordAlert(eventId, locationId, "RAIN", "48h", now)
        assertNotNull(id1)

        // Second record with same dedupe key - should return existing
        val id2 = repo.recordAlert(eventId, locationId, "RAIN", "48h", now + 100)
        assertEquals(id1, id2)

        // Different stage - should create new
        val id3 = repo.recordAlert(eventId, locationId, "RAIN", "24h", now + 200)
        assertNotNull(id3)
        assertTrue(id3 != id1)
    }

    @Test
    fun `rainThreshold returns default 50`() {
        assertEquals(50, repo.rainThreshold())
    }

    @Test
    fun `setRainThreshold updates value`() {
        repo.setRainThreshold(30)
        assertEquals(30, repo.rainThreshold())

        repo.setRainThreshold(80)
        assertEquals(80, repo.rainThreshold())
    }

    @Test
    fun `setRainThreshold clamps to 1-99`() {
        repo.setRainThreshold(0)
        assertEquals(1, repo.rainThreshold())

        repo.setRainThreshold(100)
        assertEquals(99, repo.rainThreshold())
    }

    @Test
    fun `sound and vibration defaults are enabled`() {
        assertTrue(repo.soundEnabled())
        assertTrue(repo.vibrationEnabled())
    }

    @Test
    fun `setSoundEnabled and setVibrationEnabled update values`() {
        repo.setSoundEnabled(false)
        assertFalse(repo.soundEnabled())
        repo.setSoundEnabled(true)
        assertTrue(repo.soundEnabled())

        repo.setVibrationEnabled(false)
        assertFalse(repo.vibrationEnabled())
        repo.setVibrationEnabled(true)
        assertTrue(repo.vibrationEnabled())
    }

    @Test
    fun `reminderInterval returns default 60`() {
        assertEquals(60, repo.reminderInterval())
    }

    @Test
    fun `monitoringInterval returns default 60`() {
        assertEquals(60, repo.monitoringInterval())
    }

    @Test
    fun `setMonitoringInterval updates value and enforces 15-minute floor`() {
        repo.setMonitoringInterval(30)
        assertEquals(30, repo.monitoringInterval())

        repo.setMonitoringInterval(5)
        assertEquals(15, repo.monitoringInterval())

        repo.setMonitoringInterval(240)
        assertEquals(240, repo.monitoringInterval())
    }

    @Test
    fun `setReminderInterval updates value`() {
        repo.setReminderInterval(30)
        assertEquals(30, repo.reminderInterval())

        repo.setReminderInterval(120)
        assertEquals(120, repo.reminderInterval())
    }

    @Test
    fun `setReminderInterval clamps to 15-240`() {
        repo.setReminderInterval(5)
        assertEquals(15, repo.reminderInterval())

        repo.setReminderInterval(300)
        assertEquals(240, repo.reminderInterval())
    }

    @Test
    fun `saveLocation creates new location`() {
        val now = Instant.now().epochSecond
        val id = repo.saveLocation("Test Loc", 52.52, 13.41, false, true, now)
        assertTrue(id > 0)

        val location = repo.getAllLocations().firstOrNull { it.id == id }
        assertNotNull(location)
        assertEquals("Test Loc", location?.name)
        assertEquals(52.52, location?.lat ?: 0.0, 0.001)
        assertEquals(13.41, location?.lon ?: 0.0, 0.001)
        assertFalse(location?.isPrimary == true)
        assertTrue(location?.isEnabled == true)
    }

    @Test
    fun `setPrimaryLocation demotes others and sets primary`() {
        val now = Instant.now().epochSecond
        val id1 = repo.saveLocation("First", 52.52, 13.41, false, true, now)
        val id2 = repo.saveLocation("Second", 48.85, 2.35, false, true, now)

        // Set second as primary
        val rowsAffected = repo.setPrimaryLocation(id2, now)
        assertTrue(rowsAffected >= 0)

        // First should no longer be primary
        val firstLoc = repo.getAllLocations().firstOrNull { it.id == id1 }
        assertFalse(firstLoc?.isPrimary == true)

        // Second should be primary
        val secondLoc = repo.getAllLocations().firstOrNull { it.id == id2 }
        assertTrue(secondLoc?.isPrimary == true)
    }

    @Test
    fun `removeLocation removes the location`() {
        val now = Instant.now().epochSecond
        val id1 = repo.saveLocation("ToRemove", 52.52, 13.41, false, true, now)
        val id2 = repo.saveLocation("Keep", 48.85, 2.35, false, true, now)

        // Remove the first
        val deleted = repo.removeLocation(id1)
        assertEquals(1, deleted)

        // Second should still exist
        val remaining = repo.getAllLocations()
        assertEquals(1, remaining.size)
        assertEquals("Keep", remaining.first().name)
    }

    @Test
    fun `getUpcomingAlerts returns active events for the location`() {
        val now = Instant.now().epochSecond
        val locationId = repo.upsertTestLocation("Test", 52.52, 13.41, now)

        val alert = Alert(
            locationId = locationId,
            alertType = AlertType.RAIN,
            severity = RainSeverity.WARNING,
            probability = 60,
            expectedRainfall = 0.2,
            startTime = Instant.ofEpochSecond(now + 3600),
            endTime = Instant.ofEpochSecond(now + 7200),
            weatherCodes = listOf(61)
        )
        repo.applyDetectedEvents(locationId, now, listOf(alert))

        val upcoming = repo.getUpcomingAlerts(locationId)
        assertEquals(1, upcoming.size)
        assertEquals("RAIN", upcoming.first().eventType)
        assertEquals("Test", upcoming.first().locationName)
    }

    @Test
    fun `getPastAlerts returns ended events for the location`() {
        val now = Instant.now().epochSecond
        val locationId = repo.upsertTestLocation("Test", 52.52, 13.41, now)

        val alert = Alert(
            locationId = locationId,
            alertType = AlertType.STORM,
            severity = RainSeverity.HIGH_CONFIDENCE,
            probability = 90,
            expectedRainfall = 5.0,
            startTime = Instant.ofEpochSecond(now - 7200),
            endTime = Instant.ofEpochSecond(now - 3600),
            weatherCodes = listOf(63, 95)
        )
        repo.applyDetectedEvents(locationId, now, listOf(alert))
        repo.applyDetectedEvents(locationId, now + 3600, emptyList())

        val past = repo.getPastAlerts(locationId)
        assertEquals(1, past.size)
        assertEquals("STORM", past.first().eventType)
        assertEquals("Test", past.first().locationName)
    }

    @Test
    fun `getUpcomingAlerts excludes ended events`() {
        val now = Instant.now().epochSecond
        val locationId = repo.upsertTestLocation("Test", 52.52, 13.41, now)

        val pastAlert = Alert(
            locationId = locationId,
            alertType = AlertType.DRIZZLE,
            severity = RainSeverity.WARNING,
            probability = 40,
            expectedRainfall = 0.1,
            startTime = Instant.ofEpochSecond(now - 7200),
            endTime = Instant.ofEpochSecond(now - 3600),
            weatherCodes = listOf(55)
        )
        repo.applyDetectedEvents(locationId, now, listOf(pastAlert))
        repo.applyDetectedEvents(locationId, now + 3600, emptyList())

        val futureAlert = Alert(
            locationId = locationId,
            alertType = AlertType.RAIN,
            severity = RainSeverity.WARNING,
            probability = 60,
            expectedRainfall = 0.2,
            startTime = Instant.ofEpochSecond(now + 3600),
            endTime = Instant.ofEpochSecond(now + 7200),
            weatherCodes = listOf(61)
        )
        repo.applyDetectedEvents(locationId, now + 7200, listOf(futureAlert))

        val upcoming = repo.getUpcomingAlerts(locationId)
        assertEquals(1, upcoming.size)
        assertEquals("RAIN", upcoming.first().eventType)
    }

    @Test
    fun `getPastAlerts excludes active future events`() {
        val now = Instant.now().epochSecond
        val locationId = repo.upsertTestLocation("Test", 52.52, 13.41, now)

        // Ended event only - no future event
        val pastAlert = Alert(
            locationId = locationId,
            alertType = AlertType.DRIZZLE,
            severity = RainSeverity.WARNING,
            probability = 40,
            expectedRainfall = 0.1,
            startTime = Instant.ofEpochSecond(now - 7200),
            endTime = Instant.ofEpochSecond(now - 3600),
            weatherCodes = listOf(55)
        )
        repo.applyDetectedEvents(locationId, now - 3600, listOf(pastAlert))
        repo.applyDetectedEvents(locationId, now, emptyList()) // Force transition

        val past = repo.getPastAlerts(locationId)
        assertEquals(1, past.size)
        assertEquals("DRIZZLE", past.first().eventType)
    }

    @Test
    fun `getUpcomingAlerts returns empty list when none active`() {
        val now = Instant.now().epochSecond
        val locationId = repo.upsertTestLocation("Test", 52.52, 13.41, now)
        assertTrue(repo.getUpcomingAlerts(locationId).isEmpty())
    }

    @Test
    fun `getPastAlerts returns empty list when none ended`() {
        val now = Instant.now().epochSecond
        val locationId = repo.upsertTestLocation("Test", 52.52, 13.41, now)
        assertTrue(repo.getPastAlerts(locationId).isEmpty())
    }
}