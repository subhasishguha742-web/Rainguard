package com.rainguard.data;

@org.junit.runner.RunWith(value = org.robolectric.RobolectricTestRunner.class)
@org.robolectric.annotation.Config(sdk = {34})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\bH\u0007J\b\u0010\n\u001a\u00020\bH\u0007J[\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u0013H\u0002\u00a2\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u00020\bH\u0007J\b\u0010\u001a\u001a\u00020\bH\u0007J\b\u0010\u001b\u001a\u00020\bH\u0007J\b\u0010\u001c\u001a\u00020\bH\u0007J\b\u0010\u001d\u001a\u00020\bH\u0007J\b\u0010\u001e\u001a\u00020\bH\u0007J\b\u0010\u001f\u001a\u00020\bH\u0007J\b\u0010 \u001a\u00020\bH\u0007J\b\u0010!\u001a\u00020\bH\u0007J\b\u0010\"\u001a\u00020\bH\u0007J\b\u0010#\u001a\u00020\bH\u0007J\b\u0010$\u001a\u00020\bH\u0007J\b\u0010%\u001a\u00020\bH\u0007J\b\u0010&\u001a\u00020\bH\u0007J\b\u0010\'\u001a\u00020\bH\u0007J\b\u0010(\u001a\u00020\bH\u0007J\b\u0010)\u001a\u00020\bH\u0007J\b\u0010*\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006+"}, d2 = {"Lcom/rainguard/data/RepositoryTest;", "", "()V", "db", "Lcom/rainguard/data/Db;", "repo", "Lcom/rainguard/data/Repository;", "applyDetectedEvents creates new events", "", "applyDetectedEvents marks vanished events as ended", "applyDetectedEvents matches by overlap and updates times", "createForecast", "Lcom/rainguard/engine/HourlyForecast;", "time", "", "code", "", "prob", "precip", "", "rain", "showers", "windGusts", "cape", "(JILjava/lang/Integer;DDDDD)Lcom/rainguard/engine/HourlyForecast;", "monitoringInterval returns default 60", "rainThreshold returns default 50", "recordAlert dedupe key prevents duplicates", "reminderInterval returns default 60", "removeLocation removes the location", "saveLocation creates new location", "saveSnapshots stores all forecasts", "setMonitoringInterval updates value and enforces 15-minute floor", "setPrimaryLocation demotes others and sets primary", "setRainThreshold clamps to 1-99", "setRainThreshold updates value", "setReminderInterval clamps to 15-240", "setReminderInterval updates value", "setSoundEnabled and setVibrationEnabled update values", "setUp", "sound and vibration defaults are enabled", "upsertTestLocation creates new location", "upsertTestLocation updates existing location", "app_releaseUnitTest"})
public final class RepositoryTest {
    private com.rainguard.data.Db db;
    private com.rainguard.data.Repository repo;
    
    public RepositoryTest() {
        super();
    }
    
    @org.junit.Before()
    public final void setUp() {
    }
    
    private final com.rainguard.engine.HourlyForecast createForecast(long time, int code, java.lang.Integer prob, double precip, double rain, double showers, double windGusts, double cape) {
        return null;
    }
}