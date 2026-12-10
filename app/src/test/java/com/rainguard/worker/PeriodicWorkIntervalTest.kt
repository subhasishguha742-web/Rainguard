package com.rainguard.worker

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.work.WorkInfo
import androidx.work.WorkManager
import androidx.work.testing.WorkManagerTestInitHelper
import com.rainguard.data.Db
import com.rainguard.data.Repository
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.time.Instant

/**
 * Verifies that changing the configured monitoring interval actually
 * reschedules the periodic work: schedulePeriodicWork() enqueues at the
 * DB-stored interval and the test WorkManager reports the new value.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28])
class PeriodicWorkIntervalTest {

    private val ctx: Context get() = ApplicationProvider.getApplicationContext()

    @Before
    fun setUp() {
        WorkManagerTestInitHelper.initializeTestWorkManager(ctx)
        val repo = Repository(Db(ctx))
        repo.upsertTestLocation("A", 52.0, 0.0, Instant.now().epochSecond)
    }

    private fun enqueued(): WorkInfo {
        val infos = WorkManager.getInstance(ctx)
            .getWorkInfosForUniqueWork(WeatherMonitorWorker.WORK_NAME).get()
        return infos.firstOrNull { it.state == WorkInfo.State.ENQUEUED }
            ?: error("no ENQUEUED work, states=${infos.map { it.state }}")
    }

    @Test
    fun `interval change reschedules the periodic work`() {
        val repo = Repository(Db(ctx))

        repo.setMonitoringInterval(60)
        BootReceiver.schedulePeriodicWork(ctx)
        assertEquals(60 * 60_000L, enqueued().periodicityInfo!!.repeatIntervalMillis)

        repo.setMonitoringInterval(90)
        BootReceiver.schedulePeriodicWork(ctx)
        assertEquals(90 * 60_000L, enqueued().periodicityInfo!!.repeatIntervalMillis)
    }
}
