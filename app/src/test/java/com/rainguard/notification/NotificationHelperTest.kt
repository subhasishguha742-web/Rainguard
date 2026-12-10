package com.rainguard.notification

import android.app.NotificationManager
import androidx.test.core.app.ApplicationProvider
import com.rainguard.engine.Alert
import com.rainguard.engine.AlertType
import com.rainguard.engine.RainSeverity
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import java.time.Instant

/**
 * Verifies that NotificationHelper.showAlert respects the sound/vibration toggles.
 * Robolectric captures posted notifications in a shadow; we inspect the raw
 * Notification.sound (Uri) and Notification.vibrate (long[]) fields set by
 * builder.setSound() / setVibrate().
 */
@RunWith(RobolectricTestRunner::class)
// SDK 25: pre-channels (API 26), so setSound/setVibrate directly populate Notification fields.
@Config(sdk = [25])
class NotificationHelperTest {

    private val ctx get() = ApplicationProvider.getApplicationContext<android.content.Context>()
    private lateinit var manager: NotificationManager

    @Before
    fun setUp() {
        // Enable notifications so build() does not swallow actions.
        NotificationHelper.createChannels(ctx)
        manager = ctx.getSystemService(NotificationManager::class.java)!!
        shadowOf(manager).setNotificationsEnabled(true)
        // Robolectric's RingtoneManager shadow returns null for default ringtones;
        // give it a real Uri so setSound() has something to store.
        val m = org.robolectric.shadows.ShadowRingtoneManager::class.java
            .getDeclaredMethod(
                "setActualDefaultRingtoneUri",
                android.content.Context::class.java,
                Int::class.javaPrimitiveType,
                android.net.Uri::class.java
            )
        m.isAccessible = true
        m.invoke(null, ctx, android.media.RingtoneManager.TYPE_NOTIFICATION,
            android.net.Uri.parse("content://media/internal/audio/1"))
    }

    private val alert = Alert(
        locationId = 1L, alertType = AlertType.RAIN, severity = RainSeverity.WARNING,
        probability = 70, expectedRainfall = 1.0,
        startTime = Instant.now().plusSeconds(3600), endTime = Instant.now().plusSeconds(7200),
        weatherCodes = emptyList()
    )

    /** Rain severity ordinal is 1, so NOTIFICATION_ID_BASE(2000) + 1 = 2001. */
    private val rainNotifId = 2001

    @Test
    fun `sound disabled omits sound uri`() {
        val id = NotificationHelper.showAlert(ctx, alert, "48h", eventId = 1L,
            soundEnabled = false, vibrationEnabled = true)
        assertNotNull(id)
        val n = shadowOf(manager).getNotification(rainNotifId)
        assertNotNull(n)
        // When soundEnabled=false, builder never calls setSound(), so the sound field is null.
        assertNull(n.sound)
    }

    @Test
    fun `vibration disabled omits vibrate pattern`() {
        val id = NotificationHelper.showAlert(ctx, alert, "48h", eventId = 1L,
            soundEnabled = true, vibrationEnabled = false)
        assertNotNull(id)
        val n = shadowOf(manager).getNotification(rainNotifId)
        assertNotNull(n)
        // When vibrationEnabled=false, builder never calls setVibrate(), so vibrate is null.
        assertNull(n.vibrate)
    }

    @Test
    fun `both enabled sets sound and vibration`() {
        val id = NotificationHelper.showAlert(ctx, alert, "48h", eventId = 1L,
            soundEnabled = true, vibrationEnabled = true)
        assertNotNull(id)
        val n = shadowOf(manager).getNotification(rainNotifId)
        assertNotNull(n)
        assertNotNull(n.sound)
        assertNotNull(n.vibrate)
    }
}
