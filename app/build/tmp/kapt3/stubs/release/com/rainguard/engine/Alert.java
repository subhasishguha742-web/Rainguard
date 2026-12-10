package com.rainguard.engine;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0001\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f\u00a2\u0006\u0002\u0010\u0010J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\'\u001a\u00020\u0005H\u00c6\u0003J\t\u0010(\u001a\u00020\u0001H\u00c6\u0003J\t\u0010)\u001a\u00020\bH\u00c6\u0003J\t\u0010*\u001a\u00020\nH\u00c6\u0003J\t\u0010+\u001a\u00020\fH\u00c6\u0003J\t\u0010,\u001a\u00020\fH\u00c6\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u00c6\u0003J_\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u00c6\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00102\u001a\u00020\bH\u00d6\u0001J\t\u00103\u001a\u000204H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\r\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0011\u0010\"\u001a\u00020\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%\u00a8\u00065"}, d2 = {"Lcom/rainguard/engine/Alert;", "", "locationId", "", "alertType", "Lcom/rainguard/engine/AlertType;", "severity", "probability", "", "expectedRainfall", "", "startTime", "Ljava/time/Instant;", "endTime", "weatherCodes", "", "(JLcom/rainguard/engine/AlertType;Ljava/lang/Object;IDLjava/time/Instant;Ljava/time/Instant;Ljava/util/List;)V", "getAlertType", "()Lcom/rainguard/engine/AlertType;", "getEndTime", "()Ljava/time/Instant;", "endZoned", "Ljava/time/ZonedDateTime;", "getEndZoned", "()Ljava/time/ZonedDateTime;", "getExpectedRainfall", "()D", "getLocationId", "()J", "getProbability", "()I", "getSeverity", "()Ljava/lang/Object;", "getStartTime", "startZoned", "getStartZoned", "getWeatherCodes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"})
public final class Alert {
    private final long locationId = 0L;
    @org.jetbrains.annotations.NotNull()
    private final com.rainguard.engine.AlertType alertType = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.Object severity = null;
    private final int probability = 0;
    private final double expectedRainfall = 0.0;
    @org.jetbrains.annotations.NotNull()
    private final java.time.Instant startTime = null;
    @org.jetbrains.annotations.NotNull()
    private final java.time.Instant endTime = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.Integer> weatherCodes = null;
    @org.jetbrains.annotations.NotNull()
    private final java.time.ZonedDateTime startZoned = null;
    @org.jetbrains.annotations.NotNull()
    private final java.time.ZonedDateTime endZoned = null;
    
    public Alert(long locationId, @org.jetbrains.annotations.NotNull()
    com.rainguard.engine.AlertType alertType, @org.jetbrains.annotations.NotNull()
    java.lang.Object severity, int probability, double expectedRainfall, @org.jetbrains.annotations.NotNull()
    java.time.Instant startTime, @org.jetbrains.annotations.NotNull()
    java.time.Instant endTime, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Integer> weatherCodes) {
        super();
    }
    
    public final long getLocationId() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.rainguard.engine.AlertType getAlertType() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.Object getSeverity() {
        return null;
    }
    
    public final int getProbability() {
        return 0;
    }
    
    public final double getExpectedRainfall() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.Instant getStartTime() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.Instant getEndTime() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Integer> getWeatherCodes() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.ZonedDateTime getStartZoned() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.ZonedDateTime getEndZoned() {
        return null;
    }
    
    public final long component1() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.rainguard.engine.AlertType component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.Object component3() {
        return null;
    }
    
    public final int component4() {
        return 0;
    }
    
    public final double component5() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.Instant component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.Instant component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Integer> component8() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.rainguard.engine.Alert copy(long locationId, @org.jetbrains.annotations.NotNull()
    com.rainguard.engine.AlertType alertType, @org.jetbrains.annotations.NotNull()
    java.lang.Object severity, int probability, double expectedRainfall, @org.jetbrains.annotations.NotNull()
    java.time.Instant startTime, @org.jetbrains.annotations.NotNull()
    java.time.Instant endTime, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Integer> weatherCodes) {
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