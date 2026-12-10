package com.rainguard.engine;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/rainguard/engine/WeatherCode;", "", "()V", "DRIZZLE_CODES", "", "", "RAIN_CODES", "STORM_CODES", "classify", "Lcom/rainguard/engine/WeatherType;", "code", "isDrizzle", "", "isRain", "isStorm", "app_release"})
public final class WeatherCode {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.Integer> DRIZZLE_CODES = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.Integer> RAIN_CODES = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.Integer> STORM_CODES = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.rainguard.engine.WeatherCode INSTANCE = null;
    
    private WeatherCode() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.rainguard.engine.WeatherType classify(int code) {
        return null;
    }
    
    public final boolean isDrizzle(int code) {
        return false;
    }
    
    public final boolean isRain(int code) {
        return false;
    }
    
    public final boolean isStorm(int code) {
        return false;
    }
}