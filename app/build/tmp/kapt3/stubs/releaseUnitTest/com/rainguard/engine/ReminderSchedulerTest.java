package com.rainguard.engine;

/**
 * The clock is injectable: every method takes `now` in epoch seconds, so the
 * scheduler is a pure function and runs on the JVM.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0007J\b\u0010\u000b\u001a\u00020\nH\u0007J\b\u0010\f\u001a\u00020\nH\u0007J\b\u0010\r\u001a\u00020\nH\u0007J\b\u0010\u000e\u001a\u00020\nH\u0007J\b\u0010\u000f\u001a\u00020\nH\u0007J\b\u0010\u0010\u001a\u00020\nH\u0007J\b\u0010\u0011\u001a\u00020\nH\u0007J\b\u0010\u0012\u001a\u00020\nH\u0007J\b\u0010\u0013\u001a\u00020\nH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/rainguard/engine/ReminderSchedulerTest;", "", "()V", "f1", "", "f24", "f48", "f6", "start", "mergedPendingAlarms keeps only future alarms within grace", "", "mergedPendingAlarms takes the earliest fire time per stage", "nearestOverdueStage respects the grace window", "nearestOverdueStage returns null only when all unsent stages are ahead", "nearestOverdueStage returns null when every unsent stage is beyond now", "nearestOverdueStage sends only the nearest applicable stage", "nearestOverdueStage skips already-sent stages entirely", "pendingAlarms drops sent and already-due stages", "pendingAlarms is empty once every unsent stage is due", "pendingAlarms lists all unsent stages still ahead of now", "app_releaseUnitTest"})
public final class ReminderSchedulerTest {
    private final long start = 10000000L;
    private final long f48 = 0L;
    private final long f24 = 0L;
    private final long f6 = 0L;
    private final long f1 = 0L;
    
    public ReminderSchedulerTest() {
        super();
    }
}