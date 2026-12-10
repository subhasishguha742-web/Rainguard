package com.rainguard.worker;

/**
 * Tests the DB-state guard that AlarmReceiver.onReceive calls before
 * scheduling a revalidation worker. Extracted into [validateReminder] so we
 * can verify skip conditions without wiring up WorkManager fakes.
 */
@org.junit.runner.RunWith(value = org.robolectric.RobolectricTestRunner.class)
@org.robolectric.annotation.Config(sdk = {34})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0007J\b\u0010\n\u001a\u00020\tH\u0007J\b\u0010\u000b\u001a\u00020\tH\u0007J\b\u0010\f\u001a\u00020\tH\u0007J\b\u0010\r\u001a\u00020\tH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0011\u001a\u00020\tH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/rainguard/worker/AlarmReceiverTest;", "", "()V", "alertType", "", "repo", "Lcom/rainguard/data/Repository;", "stage", "guard accepts event that exists and stage not yet sent", "", "guard rejects cancelled event", "guard rejects unknown event id", "guard rejects when event marked ended", "guard rejects when stage already sent", "insertActiveEvent", "", "locationId", "setUp", "app_releaseUnitTest"})
public final class AlarmReceiverTest {
    private com.rainguard.data.Repository repo;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String alertType = "rain";
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String stage = "48h";
    
    public AlarmReceiverTest() {
        super();
    }
    
    @org.junit.Before()
    public final void setUp() {
    }
    
    private final long insertActiveEvent(long locationId) {
        return 0L;
    }
}