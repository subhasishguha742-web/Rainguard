package com.rainguard.engine;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0010J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\t\u0010&\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\'\u001a\u00020\u0005H\u00c6\u0003J\t\u0010(\u001a\u00020\u0005H\u00c6\u0003J\t\u0010)\u001a\u00020\u0007H\u00c6\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0015J\t\u0010+\u001a\u00020\u0005H\u00c6\u0003J\t\u0010,\u001a\u00020\u0005H\u00c6\u0003J\t\u0010-\u001a\u00020\u0005H\u00c6\u0003J\t\u0010.\u001a\u00020\u0007H\u00c6\u0003J\t\u0010/\u001a\u00020\u0005H\u00c6\u0003J~\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0005H\u00c6\u0001\u00a2\u0006\u0002\u00101J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00105\u001a\u00020\u0007H\u00d6\u0001J\t\u00106\u001a\u000207H\u00d6\u0001R\u0011\u0010\u000f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0012R\u0011\u0010!\u001a\u00020\"\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$\u00a8\u00068"}, d2 = {"Lcom/rainguard/engine/HourlyForecast;", "", "time", "Ljava/time/Instant;", "temperature", "", "relativeHumidity", "", "precipitationProbability", "precipitation", "rain", "showers", "weatherCode", "windSpeed", "windGusts", "cape", "(Ljava/time/Instant;DILjava/lang/Integer;DDDIDDD)V", "getCape", "()D", "getPrecipitation", "getPrecipitationProbability", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRain", "getRelativeHumidity", "()I", "getShowers", "getTemperature", "getTime", "()Ljava/time/Instant;", "getWeatherCode", "getWindGusts", "getWindSpeed", "zonedTime", "Ljava/time/ZonedDateTime;", "getZonedTime", "()Ljava/time/ZonedDateTime;", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/time/Instant;DILjava/lang/Integer;DDDIDDD)Lcom/rainguard/engine/HourlyForecast;", "equals", "", "other", "hashCode", "toString", "", "app_release"})
public final class HourlyForecast {
    @org.jetbrains.annotations.NotNull()
    private final java.time.Instant time = null;
    private final double temperature = 0.0;
    private final int relativeHumidity = 0;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer precipitationProbability = null;
    private final double precipitation = 0.0;
    private final double rain = 0.0;
    private final double showers = 0.0;
    private final int weatherCode = 0;
    private final double windSpeed = 0.0;
    private final double windGusts = 0.0;
    private final double cape = 0.0;
    @org.jetbrains.annotations.NotNull()
    private final java.time.ZonedDateTime zonedTime = null;
    
    public HourlyForecast(@org.jetbrains.annotations.NotNull()
    java.time.Instant time, double temperature, int relativeHumidity, @org.jetbrains.annotations.Nullable()
    java.lang.Integer precipitationProbability, double precipitation, double rain, double showers, int weatherCode, double windSpeed, double windGusts, double cape) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.Instant getTime() {
        return null;
    }
    
    public final double getTemperature() {
        return 0.0;
    }
    
    public final int getRelativeHumidity() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getPrecipitationProbability() {
        return null;
    }
    
    public final double getPrecipitation() {
        return 0.0;
    }
    
    public final double getRain() {
        return 0.0;
    }
    
    public final double getShowers() {
        return 0.0;
    }
    
    public final int getWeatherCode() {
        return 0;
    }
    
    public final double getWindSpeed() {
        return 0.0;
    }
    
    public final double getWindGusts() {
        return 0.0;
    }
    
    public final double getCape() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.ZonedDateTime getZonedTime() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.Instant component1() {
        return null;
    }
    
    public final double component10() {
        return 0.0;
    }
    
    public final double component11() {
        return 0.0;
    }
    
    public final double component2() {
        return 0.0;
    }
    
    public final int component3() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component4() {
        return null;
    }
    
    public final double component5() {
        return 0.0;
    }
    
    public final double component6() {
        return 0.0;
    }
    
    public final double component7() {
        return 0.0;
    }
    
    public final int component8() {
        return 0;
    }
    
    public final double component9() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.rainguard.engine.HourlyForecast copy(@org.jetbrains.annotations.NotNull()
    java.time.Instant time, double temperature, int relativeHumidity, @org.jetbrains.annotations.Nullable()
    java.lang.Integer precipitationProbability, double precipitation, double rain, double showers, int weatherCode, double windSpeed, double windGusts, double cape) {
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