package com.rainguard.worker;

/**
 * Periodic WorkManager job: for every enabled location, fetch → detect → store,
 * then send the reminder stages that are due and re-arm the one-shot alarms.
 * The plain-Kotlin layers (engine, network, data) carry all business logic;
 * this class only wires Android together.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 $2\u00020\u0001:\u0001$B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0013\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\u0015J0\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J8\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0002R2\u0010\u0007\u001a&\u0012\u0004\u0012\u00020\t\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b0\n0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"}, d2 = {"Lcom/rainguard/worker/WeatherMonitorWorker;", "Landroidx/work/CoroutineWorker;", "context", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "armedAlarms", "", "", "", "Lkotlin/Triple;", "", "client", "Lcom/rainguard/network/OpenMeteoClient;", "db", "Lcom/rainguard/data/Db;", "repo", "Lcom/rainguard/data/Repository;", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleAlert", "", "alert", "Lcom/rainguard/engine/Alert;", "eventId", "now", "soundEnabled", "", "vibrationEnabled", "setOneShotAlarm", "stage", "fireEpochSeconds", "alertType", "locationId", "Companion", "app_release"})
public final class WeatherMonitorWorker extends androidx.work.CoroutineWorker {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TAG = "WeatherMonitorWorker";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String WORK_NAME = "WeatherMonitorWork";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String INPUT_DEBUG_THRESHOLD_OVERRIDE = "debug_threshold_override";
    @org.jetbrains.annotations.NotNull()
    private final com.rainguard.data.Db db = null;
    @org.jetbrains.annotations.NotNull()
    private final com.rainguard.data.Repository repo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.rainguard.network.OpenMeteoClient client = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<java.lang.Long, java.util.List<kotlin.Triple<java.lang.String, java.lang.String, java.lang.Long>>> armedAlarms = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.rainguard.worker.WeatherMonitorWorker.Companion Companion = null;
    
    public WeatherMonitorWorker(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    androidx.work.WorkerParameters params) {
        super(null, null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object doWork(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super androidx.work.ListenableWorker.Result> $completion) {
        return null;
    }
    
    /**
     * One reminder decision per event:
     * - a stage already due but not yet sent (late detection) is recorded and
     *   notified now, the nearest such stage only;
     * - stages still ahead are re-armed as one-shot alarms in the same slot,
     *   so an event that changes or disappears is rescheduled on the next run
     *   and a stale alarm firing later just re-validates via the worker.
     */
    private final void handleAlert(com.rainguard.engine.Alert alert, long eventId, long now, boolean soundEnabled, boolean vibrationEnabled) {
    }
    
    private final void setOneShotAlarm(android.content.Context context, java.lang.String stage, long fireEpochSeconds, java.lang.String alertType, long locationId, long eventId) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/rainguard/worker/WeatherMonitorWorker$Companion;", "", "()V", "INPUT_DEBUG_THRESHOLD_OVERRIDE", "", "TAG", "WORK_NAME", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}