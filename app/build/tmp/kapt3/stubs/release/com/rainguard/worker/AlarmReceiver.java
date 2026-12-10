package com.rainguard.worker;

/**
 * One-shot stage-reminder alarm. The receiver only enqueues a revalidation run
 * of the periodic worker; the worker re-checks against latest data and sends
 * the one stage that is due. No exact-alarm permission needed: everything is
 * setAndAllowWhileIdle.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016\u00a8\u0006\n"}, d2 = {"Lcom/rainguard/worker/AlarmReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "app_release"})
public final class AlarmReceiver extends android.content.BroadcastReceiver {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TAG = "AlarmReceiver";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_STAGE = "com.rainguard.worker.ACTION_STAGE_REMINDER";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_STAGE = "stage";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_ALERT_TYPE = "alert_type";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_LOCATION_ID = "location_id";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_EVENT_ID = "event_id";
    private static final int BASE_REQUEST_CODE = 48000;
    @org.jetbrains.annotations.NotNull()
    public static final com.rainguard.worker.AlarmReceiver.Companion Companion = null;
    
    public AlarmReceiver() {
        super();
    }
    
    @java.lang.Override()
    public void onReceive(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    android.content.Intent intent) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J.\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013J.\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013J.\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/rainguard/worker/AlarmReceiver$Companion;", "", "()V", "ACTION_STAGE", "", "BASE_REQUEST_CODE", "", "KEY_ALERT_TYPE", "KEY_EVENT_ID", "KEY_LOCATION_ID", "KEY_STAGE", "TAG", "cancelAlarm", "", "context", "Landroid/content/Context;", "stage", "alertType", "locationId", "", "eventId", "stageAlarm", "Landroid/app/PendingIntent;", "validateReminder", "", "repo", "Lcom/rainguard/data/Repository;", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        /**
         * One PendingIntent per (stage, alert type, location, event). Including
         * [KEY_EVENT_ID] prevents collisions between different events sharing
         * the same stage/alert/location triple. FLAG_UPDATE_CURRENT allows the
         * alarm to be re-armed if its fire time shifts.
         */
        @org.jetbrains.annotations.NotNull()
        public final android.app.PendingIntent stageAlarm(@org.jetbrains.annotations.NotNull()
        android.content.Context context, @org.jetbrains.annotations.NotNull()
        java.lang.String stage, @org.jetbrains.annotations.NotNull()
        java.lang.String alertType, long locationId, long eventId) {
            return null;
        }
        
        /**
         * Cancel a previously armed alarm identified by the same key.
         */
        public final void cancelAlarm(@org.jetbrains.annotations.NotNull()
        android.content.Context context, @org.jetbrains.annotations.NotNull()
        java.lang.String stage, @org.jetbrains.annotations.NotNull()
        java.lang.String alertType, long locationId, long eventId) {
        }
        
        /**
         * Guard used by [onReceive] before enqueuing the revalidation worker.
         * Extracted for unit-testability: returns true only when the event
         * still exists and the stage hasn't been sent yet.
         */
        public final boolean validateReminder(@org.jetbrains.annotations.NotNull()
        com.rainguard.data.Repository repo, long eventId, long locationId, @org.jetbrains.annotations.NotNull()
        java.lang.String alertType, @org.jetbrains.annotations.NotNull()
        java.lang.String stage) {
            return false;
        }
    }
}