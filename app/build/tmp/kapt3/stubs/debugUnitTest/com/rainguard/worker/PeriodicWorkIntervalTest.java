package com.rainguard.worker;

/**
 * Verifies that changing the configured monitoring interval actually
 * reschedules the periodic work: schedulePeriodicWork() enqueues at the
 * DB-stored interval and the test WorkManager reports the new value.
 */
@org.junit.runner.RunWith(value = org.robolectric.RobolectricTestRunner.class)
@org.robolectric.annotation.Config(sdk = {28})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\nH\u0007J\b\u0010\u000b\u001a\u00020\nH\u0007R\u0014\u0010\u0003\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\f"}, d2 = {"Lcom/rainguard/worker/PeriodicWorkIntervalTest;", "", "()V", "ctx", "Landroid/content/Context;", "getCtx", "()Landroid/content/Context;", "enqueued", "Landroidx/work/WorkInfo;", "interval change reschedules the periodic work", "", "setUp", "app_debugUnitTest"})
public final class PeriodicWorkIntervalTest {
    
    public PeriodicWorkIntervalTest() {
        super();
    }
    
    private final android.content.Context getCtx() {
        return null;
    }
    
    @org.junit.Before()
    public final void setUp() {
    }
    
    private final androidx.work.WorkInfo enqueued() {
        return null;
    }
}