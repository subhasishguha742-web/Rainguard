package com.rainguard.worker;

/**
 * Tests that WeatherMonitorWorker cancels armed alarms when an event disappears,
 * and re-arms remaining events. We verify through the AlarmManager shadow:
 * scheduled alarms must exist after arming, and vanish after explicit cancellation.
 */
@org.junit.runner.RunWith(value = org.robolectric.RobolectricTestRunner.class)
@org.robolectric.annotation.Config(sdk = {34})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0007J\b\u0010\f\u001a\u00020\u000bH\u0007J\u0014\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0007J\b\u0010\u0011\u001a\u00020\u000bH\u0007R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/rainguard/worker/WorkerCancelTest;", "", "()V", "ctx", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "getCtx", "()Landroid/content/Context;", "repo", "Lcom/rainguard/data/Repository;", "alarm for removed event is cancelled while other remains", "", "cancel removes the specific alarm but leaves others intact", "insertEvents", "Lkotlin/Pair;", "", "setUp", "two alarms armed both remain after second run", "app_debugUnitTest"})
public final class WorkerCancelTest {
    private com.rainguard.data.Repository repo;
    
    public WorkerCancelTest() {
        super();
    }
    
    private final android.content.Context getCtx() {
        return null;
    }
    
    @org.junit.Before()
    public final void setUp() {
    }
    
    /**
     * Insert two tracked events into location A so we have real IDs to arm.
     */
    private final kotlin.Pair<java.lang.Long, java.lang.Long> insertEvents() {
        return null;
    }
}