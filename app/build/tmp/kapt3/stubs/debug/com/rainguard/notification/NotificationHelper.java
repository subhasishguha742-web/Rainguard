package com.rainguard.notification;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0004H\u0002J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0018H\u0002JM\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u00112\b\b\u0002\u0010\u001f\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u0004\u00a2\u0006\u0002\u0010 R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006!"}, d2 = {"Lcom/rainguard/notification/NotificationHelper;", "", "()V", "CHANNEL_DRIZZLE", "", "CHANNEL_DRIZZLE_NAME", "CHANNEL_RAIN", "CHANNEL_RAIN_NAME", "CHANNEL_STORM", "CHANNEL_STORM_NAME", "NOTIFICATION_ID_BASE", "", "createChannels", "", "context", "Landroid/content/Context;", "ensureNotificationPermission", "", "getMessage", "alert", "Lcom/rainguard/engine/Alert;", "placeName", "getPriority", "alertType", "Lcom/rainguard/engine/AlertType;", "getTitle", "showAlert", "stage", "eventId", "", "soundEnabled", "vibrationEnabled", "(Landroid/content/Context;Lcom/rainguard/engine/Alert;Ljava/lang/String;JZZLjava/lang/String;)Ljava/lang/Integer;", "app_debug"})
public final class NotificationHelper {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_RAIN = "rainguard_rain";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_DRIZZLE = "rainguard_drizzle";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_STORM = "rainguard_storm";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_RAIN_NAME = "Rain Alerts";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_DRIZZLE_NAME = "Drizzle Alerts";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_STORM_NAME = "Storm Alerts";
    private static final int NOTIFICATION_ID_BASE = 2000;
    @org.jetbrains.annotations.NotNull()
    public static final com.rainguard.notification.NotificationHelper INSTANCE = null;
    
    private NotificationHelper() {
        super();
    }
    
    /**
     * Request POST_NOTIFICATIONS permission on Android 13+. Returns true if granted or not needed.
     */
    public final boolean ensureNotificationPermission(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    public final void createChannels(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    /**
     * Show notification for an alert. Returns the notification ID used.
     * Pass sound/vibration settings from Repository (stored in SQLite).
     * Checks POST_NOTIFICATIONS permission on Android 13+.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer showAlert(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.rainguard.engine.Alert alert, @org.jetbrains.annotations.Nullable()
    java.lang.String stage, long eventId, boolean soundEnabled, boolean vibrationEnabled, @org.jetbrains.annotations.NotNull()
    java.lang.String placeName) {
        return null;
    }
    
    private final java.lang.String getTitle(com.rainguard.engine.AlertType alertType) {
        return null;
    }
    
    private final java.lang.String getMessage(com.rainguard.engine.Alert alert, java.lang.String placeName) {
        return null;
    }
    
    private final int getPriority(com.rainguard.engine.AlertType alertType) {
        return 0;
    }
}