package com.rainguard.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.rainguard.engine.AlertType
import com.rainguard.ui.MainActivity

object NotificationHelper {
    // Three channels by alert type
    private const val CHANNEL_RAIN = "rainguard_rain"
    private const val CHANNEL_DRIZZLE = "rainguard_drizzle"
    private const val CHANNEL_STORM = "rainguard_storm"

    private const val CHANNEL_RAIN_NAME = "Rain Alerts"
    private const val CHANNEL_DRIZZLE_NAME = "Drizzle Alerts"
    private const val CHANNEL_STORM_NAME = "Storm Alerts"

    private const val NOTIFICATION_ID_BASE = 2000

    /** Request POST_NOTIFICATIONS permission on Android 13+. Returns true if granted or not needed. */
    fun ensureNotificationPermission(context: Context): Boolean {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) { // Android 13+
            val permission = "android.permission.POST_NOTIFICATIONS"
            val granted = ActivityCompat.checkSelfPermission(context, permission)
            return granted == PackageManager.PERMISSION_GRANTED
        }
        return true // Not required on older versions
    }

    fun createChannels(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return

        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Rain channel - HIGH importance (sound + vibration by default)
        if (manager.getNotificationChannel(CHANNEL_RAIN) == null) {
            val channel = NotificationChannel(
                CHANNEL_RAIN,
                CHANNEL_RAIN_NAME,
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Alerts for rain events (probability ≥ threshold)"
                enableVibration(true)
            }
            manager.createNotificationChannel(channel)
        }

        // Drizzle channel - DEFAULT importance (less intrusive)
        if (manager.getNotificationChannel(CHANNEL_DRIZZLE) == null) {
            val channel = NotificationChannel(
                CHANNEL_DRIZZLE,
                CHANNEL_DRIZZLE_NAME,
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Alerts for light drizzle (always alerts regardless of threshold)"
                enableVibration(true)
            }
            manager.createNotificationChannel(channel)
        }

        // Storm channel - HIGH importance (critical weather, but not MAX to avoid intrusive behavior)
        if (manager.getNotificationChannel(CHANNEL_STORM) == null) {
            val channel = NotificationChannel(
                CHANNEL_STORM,
                CHANNEL_STORM_NAME,
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Critical alerts for thunderstorms"
                enableVibration(true)
                enableLights(true)
                lockscreenVisibility = NotificationCompat.VISIBILITY_PUBLIC
            }
            manager.createNotificationChannel(channel)
        }
    }

    /**
     * Show notification for an alert. Returns the notification ID used.
     * Pass sound/vibration settings from Repository (stored in SQLite).
     * Checks POST_NOTIFICATIONS permission on Android 13+.
     */
    fun showAlert(
        context: Context,
        alert: com.rainguard.engine.Alert,
        stage: String?,
        eventId: Long,
        soundEnabled: Boolean = true,
        vibrationEnabled: Boolean = true,
        placeName: String = "this location"
    ): Int? {
        if (!ensureNotificationPermission(context)) {
            return null // Permission denied, silently skip
        }

        createChannels(context)

        val channelId = when (alert.alertType) {
            AlertType.RAIN -> CHANNEL_RAIN
            AlertType.DRIZZLE -> CHANNEL_DRIZZLE
            AlertType.STORM -> CHANNEL_STORM
        }

        val message = StringBuilder(getMessage(alert, placeName))
        if (stage != null) message.append(" (").append(stage).append(" reminder)")
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            putExtra(MainActivity.EXTRA_EVENT_ID, eventId)
        }
        val pendingIntent = PendingIntent.getActivity(
            context, 0, intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val builder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(getTitle(alert.alertType))
            .setContentText(message.toString())
            .setPriority(getPriority(alert.alertType))
            .setCategory(NotificationCompat.CATEGORY_REMINDER)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)

        if (soundEnabled) {
            builder.setSound(
                android.media.RingtoneManager.getDefaultUri(android.media.RingtoneManager.TYPE_NOTIFICATION)
            )
        }
        if (vibrationEnabled) {
            builder.setVibrate(longArrayOf(0, 250, 250, 250))
        }

        val notificationId = NOTIFICATION_ID_BASE + alert.alertType.ordinal
        NotificationManagerCompat.from(context).notify(notificationId, builder.build())
        return notificationId
    }

    private fun getTitle(alertType: AlertType): String = when (alertType) {
        AlertType.RAIN -> "Rain Alert"
        AlertType.DRIZZLE -> "Drizzle Alert"
        AlertType.STORM -> "⚡ Thunderstorm Alert"
    }

    private fun getMessage(alert: com.rainguard.engine.Alert, placeName: String): String =
        "Rain expected at $placeName around " +
        "${alert.startZoned.format(java.time.format.DateTimeFormatter.ofPattern("h a"))}. Take an umbrella."

    private fun getPriority(alertType: AlertType): Int = when (alertType) {
        AlertType.RAIN -> NotificationCompat.PRIORITY_HIGH
        AlertType.DRIZZLE -> NotificationCompat.PRIORITY_DEFAULT
        AlertType.STORM -> NotificationCompat.PRIORITY_HIGH
    }
}