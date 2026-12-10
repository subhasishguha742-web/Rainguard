package com.rainguard.engine;

/**
 * Stage-reminder decisions as pure functions over epoch seconds, so the "clock"
 * is injectable via `now` and JUnit runs on the JVM. Stages fire 48/24/6/1h
 * before an event's start time.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J(\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\r\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006J&\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013J0\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R#\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0016"}, d2 = {"Lcom/rainguard/engine/ReminderScheduler;", "", "()V", "GRACE_SECONDS", "", "STAGES", "", "Lkotlin/Pair;", "", "getSTAGES", "()Ljava/util/List;", "mergedPendingAlarms", "", "now", "plans", "Lcom/rainguard/engine/ReminderScheduler$StagePlan;", "nearestOverdueStage", "eventStart", "sent", "", "pendingAlarms", "StagePlan", "app_release"})
public final class ReminderScheduler {
    
    /**
     * Stage name -> offset in seconds before event start, farthest first.
     */
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<kotlin.Pair<java.lang.String, java.lang.Long>> STAGES = null;
    
    /**
     * Tolerance window: a stage whose fire time is within this of `now` counts as due.
     */
    public static final long GRACE_SECONDS = 300L;
    @org.jetbrains.annotations.NotNull()
    public static final com.rainguard.engine.ReminderScheduler INSTANCE = null;
    
    private ReminderScheduler() {
        super();
    }
    
    /**
     * Stage name -> offset in seconds before event start, farthest first.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<kotlin.Pair<java.lang.String, java.lang.Long>> getSTAGES() {
        return null;
    }
    
    /**
     * Fire times (epoch seconds) of the stages that still need a one-shot alarm:
     * unsent and not yet due.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.Map<java.lang.String, java.lang.Long> pendingAlarms(long eventStart, long now, @org.jetbrains.annotations.NotNull()
    java.util.Set<java.lang.String> sent) {
        return null;
    }
    
    /**
     * Late detection: the nearest unsent stage that is already due, or null when
     * nothing is due yet. Only this one reminder is sent.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String nearestOverdueStage(long eventStart, long now, @org.jetbrains.annotations.NotNull()
    java.util.Set<java.lang.String> sent) {
        return null;
    }
    
    /**
     * Union of pending stage alarms across several events, taking the earliest
     * fire time per stage.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.Map<java.lang.String, java.lang.Long> mergedPendingAlarms(long now, @org.jetbrains.annotations.NotNull()
    java.util.List<com.rainguard.engine.ReminderScheduler.StagePlan> plans) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0006H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2 = {"Lcom/rainguard/engine/ReminderScheduler$StagePlan;", "", "eventStart", "", "sent", "", "", "(JLjava/util/Set;)V", "getEventStart", "()J", "getSent", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"})
    public static final class StagePlan {
        private final long eventStart = 0L;
        @org.jetbrains.annotations.NotNull()
        private final java.util.Set<java.lang.String> sent = null;
        
        public StagePlan(long eventStart, @org.jetbrains.annotations.NotNull()
        java.util.Set<java.lang.String> sent) {
            super();
        }
        
        public final long getEventStart() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Set<java.lang.String> getSent() {
            return null;
        }
        
        public final long component1() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Set<java.lang.String> component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.engine.ReminderScheduler.StagePlan copy(long eventStart, @org.jetbrains.annotations.NotNull()
        java.util.Set<java.lang.String> sent) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}