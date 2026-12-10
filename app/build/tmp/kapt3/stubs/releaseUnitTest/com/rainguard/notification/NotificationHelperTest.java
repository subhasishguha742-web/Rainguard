package com.rainguard.notification;

/**
 * Verifies that NotificationHelper.showAlert respects the sound/vibration toggles.
 * Shadows on the NotificationCompat.Builder let us inspect which actions were
 * scheduled without needing a real device.
 */
@org.junit.runner.RunWith(value = org.robolectric.RobolectricTestRunner.class)
@org.robolectric.annotation.Config(sdk = {34})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0007J\b\u0010\u0010\u001a\u00020\u000fH\u0007J\b\u0010\u0011\u001a\u00020\u000fH\u0007J\b\u0010\u0012\u001a\u00020\u000fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004\u00a2\u0006\u0004\n\u0002\u0010\f\u00a8\u0006\u0013"}, d2 = {"Lcom/rainguard/notification/NotificationHelperTest;", "", "()V", "alert", "Lcom/rainguard/engine/Alert;", "ctx", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "getCtx", "()Landroid/content/Context;", "shadow", "error/NonExistentClass", "Lerror/NonExistentClass;", "shadowRule", "both enabled sets sound and vibration", "", "setUp", "sound disabled omits uri action", "vibration disabled omits vibrate action", "app_releaseUnitTest"})
public final class NotificationHelperTest {
    private error.NonExistentClass shadow;
    @org.junit.Rule()
    @kotlin.jvm.JvmField()
    @org.jetbrains.annotations.NotNull()
    public final error.NonExistentClass shadowRule = null;
    @org.jetbrains.annotations.NotNull()
    private final com.rainguard.engine.Alert alert = null;
    
    public NotificationHelperTest() {
        super();
    }
    
    private final android.content.Context getCtx() {
        return null;
    }
    
    @org.junit.Before()
    public final void setUp() {
    }
}