package com.rainguard.engine;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0013B\u0015\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/rainguard/engine/DetectionEngine;", "", "rainThresholdProvider", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "detect", "Lcom/rainguard/engine/DetectionEngine$DetectionResult;", "locationId", "", "forecasts", "", "Lcom/rainguard/engine/HourlyForecast;", "groupIntoEvents", "Lcom/rainguard/engine/DetectionEngine$Event;", "hours", "Lcom/rainguard/engine/DetectionEngine$QualifyingHour;", "DetectionResult", "Event", "QualifyingHour", "app_release"})
public final class DetectionEngine {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function0<java.lang.Integer> rainThresholdProvider = null;
    
    public DetectionEngine(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<java.lang.Integer> rainThresholdProvider) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.rainguard.engine.DetectionEngine.DetectionResult detect(long locationId, @org.jetbrains.annotations.NotNull()
    java.util.List<com.rainguard.engine.HourlyForecast> forecasts) {
        return null;
    }
    
    private final java.util.List<com.rainguard.engine.DetectionEngine.Event> groupIntoEvents(java.util.List<com.rainguard.engine.DetectionEngine.QualifyingHour> hours) {
        return null;
    }
    
    public DetectionEngine() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0011"}, d2 = {"Lcom/rainguard/engine/DetectionEngine$DetectionResult;", "", "alerts", "", "Lcom/rainguard/engine/Alert;", "(Ljava/util/List;)V", "getAlerts", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"})
    public static final class DetectionResult {
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.rainguard.engine.Alert> alerts = null;
        
        public DetectionResult(@org.jetbrains.annotations.NotNull()
        java.util.List<com.rainguard.engine.Alert> alerts) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.rainguard.engine.Alert> getAlerts() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.rainguard.engine.Alert> component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.engine.DetectionEngine.DetectionResult copy(@org.jetbrains.annotations.NotNull()
        java.util.List<com.rainguard.engine.Alert> alerts) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\bH\u00c6\u0003J-\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dJ\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006 "}, d2 = {"Lcom/rainguard/engine/DetectionEngine$Event;", "", "hours", "", "Lcom/rainguard/engine/DetectionEngine$QualifyingHour;", "weatherType", "Lcom/rainguard/engine/WeatherType;", "startTime", "Ljava/time/Instant;", "(Ljava/util/List;Lcom/rainguard/engine/WeatherType;Ljava/time/Instant;)V", "getHours", "()Ljava/util/List;", "getStartTime", "()Ljava/time/Instant;", "getWeatherType", "()Lcom/rainguard/engine/WeatherType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toAlert", "Lcom/rainguard/engine/Alert;", "threshold", "locationId", "", "toString", "", "app_release"})
    static final class Event {
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.rainguard.engine.DetectionEngine.QualifyingHour> hours = null;
        @org.jetbrains.annotations.NotNull()
        private final com.rainguard.engine.WeatherType weatherType = null;
        @org.jetbrains.annotations.NotNull()
        private final java.time.Instant startTime = null;
        
        public Event(@org.jetbrains.annotations.NotNull()
        java.util.List<com.rainguard.engine.DetectionEngine.QualifyingHour> hours, @org.jetbrains.annotations.NotNull()
        com.rainguard.engine.WeatherType weatherType, @org.jetbrains.annotations.NotNull()
        java.time.Instant startTime) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.rainguard.engine.DetectionEngine.QualifyingHour> getHours() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.engine.WeatherType getWeatherType() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.time.Instant getStartTime() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.engine.Alert toAlert(int threshold, long locationId) {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.rainguard.engine.DetectionEngine.QualifyingHour> component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.engine.WeatherType component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.time.Instant component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.engine.DetectionEngine.Event copy(@org.jetbrains.annotations.NotNull()
        java.util.List<com.rainguard.engine.DetectionEngine.QualifyingHour> hours, @org.jetbrains.annotations.NotNull()
        com.rainguard.engine.WeatherType weatherType, @org.jetbrains.annotations.NotNull()
        java.time.Instant startTime) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J\'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019"}, d2 = {"Lcom/rainguard/engine/DetectionEngine$QualifyingHour;", "", "forecast", "Lcom/rainguard/engine/HourlyForecast;", "weatherType", "Lcom/rainguard/engine/WeatherType;", "probability", "", "(Lcom/rainguard/engine/HourlyForecast;Lcom/rainguard/engine/WeatherType;I)V", "getForecast", "()Lcom/rainguard/engine/HourlyForecast;", "getProbability", "()I", "getWeatherType", "()Lcom/rainguard/engine/WeatherType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"})
    static final class QualifyingHour {
        @org.jetbrains.annotations.NotNull()
        private final com.rainguard.engine.HourlyForecast forecast = null;
        @org.jetbrains.annotations.NotNull()
        private final com.rainguard.engine.WeatherType weatherType = null;
        private final int probability = 0;
        
        public QualifyingHour(@org.jetbrains.annotations.NotNull()
        com.rainguard.engine.HourlyForecast forecast, @org.jetbrains.annotations.NotNull()
        com.rainguard.engine.WeatherType weatherType, int probability) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.engine.HourlyForecast getForecast() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.engine.WeatherType getWeatherType() {
            return null;
        }
        
        public final int getProbability() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.engine.HourlyForecast component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.engine.WeatherType component2() {
            return null;
        }
        
        public final int component3() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.engine.DetectionEngine.QualifyingHour copy(@org.jetbrains.annotations.NotNull()
        com.rainguard.engine.HourlyForecast forecast, @org.jetbrains.annotations.NotNull()
        com.rainguard.engine.WeatherType weatherType, int probability) {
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