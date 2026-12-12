package com.rainguard.data;

/**
 * Repository over the plain SQLiteOpenHelper. Worker and UI call only this
 * class, never the DB directly. Parameterized queries only.
 * All timestamps stored as UTC epoch seconds.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u001a\u0018\u00002\u00020\u0001:\u0005LMNOPB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\bJ \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\fH\u0002J*\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000bJ\u000e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\bJ\u0015\u0010\u001d\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\u001eJ\u0006\u0010\u001f\u001a\u00020 J\b\u0010!\u001a\u0004\u0018\u00010\u001bJ\u0006\u0010\"\u001a\u00020 J\u0010\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0019H\u0002J5\u0010%\u001a\u0004\u0018\u00010\b2\u0006\u0010&\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0002\u0010)J\u0006\u0010*\u001a\u00020 J\u000e\u0010+\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\bJ6\u0010,\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u00192\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\bJ$\u00102\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u00103\u001a\u00020\b2\f\u00104\u001a\b\u0012\u0004\u0012\u0002050\u000bJ$\u00106\u001a\b\u0012\u0004\u0012\u00020\u0019072\u0006\u0010&\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\'\u001a\u00020\u0019J\u0016\u00108\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\b2\u0006\u00109\u001a\u00020\u0017J\u000e\u0010:\u001a\u00020\u00142\u0006\u0010;\u001a\u00020 J\u0016\u0010<\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010=\u001a\u00020\u00142\u0006\u0010>\u001a\u00020 J\u000e\u0010?\u001a\u00020\u00142\u0006\u0010;\u001a\u00020 J\u000e\u0010@\u001a\u00020\u00142\u0006\u00109\u001a\u00020\u0017J\u000e\u0010A\u001a\u00020\u00142\u0006\u00109\u001a\u00020\u0017J\u0018\u0010B\u001a\u00020 2\u0006\u0010C\u001a\u00020\u00192\u0006\u0010D\u001a\u00020 H\u0002J\u0010\u0010E\u001a\u00020\u00192\u0006\u0010F\u001a\u00020\u0001H\u0002J\u0018\u0010G\u001a\u0004\u0018\u0001052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010H\u001a\u00020\u0017J\u000e\u0010I\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ&\u0010J\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u00192\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010K\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006Q"}, d2 = {"Lcom/rainguard/data/Repository;", "", "db", "Lcom/rainguard/data/Db;", "(Lcom/rainguard/data/Db;)V", "applyDetectedEvents", "Lcom/rainguard/data/Repository$RunResult;", "locationId", "", "now", "detected", "", "Lcom/rainguard/engine/Alert;", "eventById", "Lcom/rainguard/data/Repository$EventInfo;", "id", "eventValues", "Landroid/content/ContentValues;", "a", "finishRun", "", "runId", "success", "", "error", "", "getAllLocations", "Lcom/rainguard/data/Repository$LocationRow;", "getLocationName", "lastFetchAt", "(J)Ljava/lang/Long;", "monitoringInterval", "", "primaryLocation", "rainThreshold", "rank", "name", "recordAlert", "eventId", "alertType", "stage", "(JJLjava/lang/String;Ljava/lang/String;J)Ljava/lang/Long;", "reminderInterval", "removeLocation", "saveLocation", "lat", "", "lon", "isPrimary", "isEnabled", "saveSnapshots", "fetchedAt", "forecasts", "Lcom/rainguard/engine/HourlyForecast;", "sentStages", "", "setLocationEnabled", "enabled", "setMonitoringInterval", "minutes", "setPrimaryLocation", "setRainThreshold", "percent", "setReminderInterval", "setSoundEnabled", "setVibrationEnabled", "settingValue", "column", "fallback", "severityName", "sev", "snapshotAt", "soundEnabled", "startRun", "upsertTestLocation", "vibrationEnabled", "EventInfo", "EventRow", "LocationRow", "RunResult", "TrackedEvent", "app_debug"})
public final class Repository {
    @org.jetbrains.annotations.NotNull()
    private final com.rainguard.data.Db db = null;
    
    public Repository(@org.jetbrains.annotations.NotNull()
    com.rainguard.data.Db db) {
        super();
    }
    
    /**
     * One configurable test location. Idempotent on (lat, lon).
     */
    public final long upsertTestLocation(@org.jetbrains.annotations.NotNull()
    java.lang.String name, double lat, double lon, long now) {
        return 0L;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.rainguard.data.Repository.LocationRow primaryLocation() {
        return null;
    }
    
    /**
     * Get location name by id; returns "this location" if not found.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLocationName(long locationId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long lastFetchAt(long locationId) {
        return null;
    }
    
    /**
     * Replace the whole hourly snapshot set for a location (delete + reinsert
     * in one transaction) — the API response is always the full 3-day range.
     */
    public final int saveSnapshots(long locationId, long fetchedAt, @org.jetbrains.annotations.NotNull()
    java.util.List<com.rainguard.engine.HourlyForecast> forecasts) {
        return 0;
    }
    
    /**
     * Snapshot whose forecast hour contains `now` (for the late-detection alert).
     */
    @org.jetbrains.annotations.Nullable()
    public final com.rainguard.engine.HourlyForecast snapshotAt(long locationId, long now) {
        return null;
    }
    
    /**
     * Persist detected alerts. Identity = (location, event_type, time overlap),
     * so a shifted forecast updates the same row instead of creating a new one.
     * Active events that no longer match are marked 'ended' (history kept).
     */
    @org.jetbrains.annotations.NotNull()
    public final com.rainguard.data.Repository.RunResult applyDetectedEvents(long locationId, long now, @org.jetbrains.annotations.NotNull()
    java.util.List<com.rainguard.engine.Alert> detected) {
        return null;
    }
    
    private final android.content.ContentValues eventValues(long locationId, long now, com.rainguard.engine.Alert a) {
        return null;
    }
    
    /**
     * Record a reminder. Returns the row id, or null when a row with the same
     * (event, location, type, stage) already exists — the caller must not send
     * a second notification in that case.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long recordAlert(long eventId, long locationId, @org.jetbrains.annotations.NotNull()
    java.lang.String alertType, @org.jetbrains.annotations.NotNull()
    java.lang.String stage, long now) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Set<java.lang.String> sentStages(long eventId, long locationId, @org.jetbrains.annotations.NotNull()
    java.lang.String alertType) {
        return null;
    }
    
    public final int monitoringInterval() {
        return 0;
    }
    
    public final int rainThreshold() {
        return 0;
    }
    
    public final int reminderInterval() {
        return 0;
    }
    
    public final boolean soundEnabled() {
        return false;
    }
    
    public final boolean vibrationEnabled() {
        return false;
    }
    
    public final void setMonitoringInterval(int minutes) {
    }
    
    public final void setRainThreshold(int percent) {
    }
    
    public final void setSoundEnabled(boolean enabled) {
    }
    
    public final void setVibrationEnabled(boolean enabled) {
    }
    
    /**
     * Save a location with primary/enabled flags. Returns the new row id.
     */
    public final long saveLocation(@org.jetbrains.annotations.NotNull()
    java.lang.String name, double lat, double lon, boolean isPrimary, boolean isEnabled, long now) {
        return 0L;
    }
    
    /**
     * Set a location as primary (demotes any existing primary).
     */
    public final int setPrimaryLocation(long id, long now) {
        return 0;
    }
    
    /**
     * Remove a location by id. Returns number of rows deleted.
     */
    public final int removeLocation(long id) {
        return 0;
    }
    
    /**
     * Toggle monitoring for one location.
     */
    public final void setLocationEnabled(long id, boolean enabled) {
    }
    
    /**
     * Display row for a notification's event, or null when it no longer exists.
     */
    @org.jetbrains.annotations.Nullable()
    public final com.rainguard.data.Repository.EventInfo eventById(long id) {
        return null;
    }
    
    /**
     * Get all locations with their primary/enabled status.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.rainguard.data.Repository.LocationRow> getAllLocations() {
        return null;
    }
    
    public final void setReminderInterval(int minutes) {
    }
    
    private final int settingValue(java.lang.String column, int fallback) {
        return 0;
    }
    
    public final long startRun(long now) {
        return 0L;
    }
    
    public final void finishRun(long runId, long now, boolean success, @org.jetbrains.annotations.Nullable()
    java.lang.String error) {
    }
    
    private final java.lang.String severityName(java.lang.Object sev) {
        return null;
    }
    
    private final int rank(java.lang.String name) {
        return 0;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001b\u001a\u00020\nH\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003JE\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010!\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\"\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006#"}, d2 = {"Lcom/rainguard/data/Repository$EventInfo;", "", "eventType", "", "severity", "probability", "", "expectedRain", "", "startEpoch", "", "locationName", "(Ljava/lang/String;Ljava/lang/String;IDJLjava/lang/String;)V", "getEventType", "()Ljava/lang/String;", "getExpectedRain", "()D", "getLocationName", "getProbability", "()I", "getSeverity", "getStartEpoch", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
    public static final class EventInfo {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String eventType = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String severity = null;
        private final int probability = 0;
        private final double expectedRain = 0.0;
        private final long startEpoch = 0L;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String locationName = null;
        
        public EventInfo(@org.jetbrains.annotations.NotNull()
        java.lang.String eventType, @org.jetbrains.annotations.NotNull()
        java.lang.String severity, int probability, double expectedRain, long startEpoch, @org.jetbrains.annotations.NotNull()
        java.lang.String locationName) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getEventType() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getSeverity() {
            return null;
        }
        
        public final int getProbability() {
            return 0;
        }
        
        public final double getExpectedRain() {
            return 0.0;
        }
        
        public final long getStartEpoch() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getLocationName() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        public final int component3() {
            return 0;
        }
        
        public final double component4() {
            return 0.0;
        }
        
        public final long component5() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component6() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.data.Repository.EventInfo copy(@org.jetbrains.annotations.NotNull()
        java.lang.String eventType, @org.jetbrains.annotations.NotNull()
        java.lang.String severity, int probability, double expectedRain, long startEpoch, @org.jetbrains.annotations.NotNull()
        java.lang.String locationName) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e\u00a8\u0006\u001d"}, d2 = {"Lcom/rainguard/data/Repository$EventRow;", "", "id", "", "type", "", "start", "end", "severity", "(JLjava/lang/String;JJLjava/lang/String;)V", "getEnd", "()J", "getId", "getSeverity", "()Ljava/lang/String;", "getStart", "getType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    static final class EventRow {
        private final long id = 0L;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String type = null;
        private final long start = 0L;
        private final long end = 0L;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String severity = null;
        
        public EventRow(long id, @org.jetbrains.annotations.NotNull()
        java.lang.String type, long start, long end, @org.jetbrains.annotations.NotNull()
        java.lang.String severity) {
            super();
        }
        
        public final long getId() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getType() {
            return null;
        }
        
        public final long getStart() {
            return 0L;
        }
        
        public final long getEnd() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getSeverity() {
            return null;
        }
        
        public final long component1() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        public final long component3() {
            return 0L;
        }
        
        public final long component4() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component5() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.data.Repository.EventRow copy(long id, @org.jetbrains.annotations.NotNull()
        java.lang.String type, long start, long end, @org.jetbrains.annotations.NotNull()
        java.lang.String severity) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\nH\u00c6\u0003J\t\u0010\u001a\u001a\u00020\nH\u00c6\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u000fR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006!"}, d2 = {"Lcom/rainguard/data/Repository$LocationRow;", "", "id", "", "name", "", "lat", "", "lon", "isPrimary", "", "isEnabled", "(JLjava/lang/String;DDZZ)V", "getId", "()J", "()Z", "getLat", "()D", "getLon", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
    public static final class LocationRow {
        private final long id = 0L;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String name = null;
        private final double lat = 0.0;
        private final double lon = 0.0;
        private final boolean isPrimary = false;
        private final boolean isEnabled = false;
        
        public LocationRow(long id, @org.jetbrains.annotations.NotNull()
        java.lang.String name, double lat, double lon, boolean isPrimary, boolean isEnabled) {
            super();
        }
        
        public final long getId() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getName() {
            return null;
        }
        
        public final double getLat() {
            return 0.0;
        }
        
        public final double getLon() {
            return 0.0;
        }
        
        public final boolean isPrimary() {
            return false;
        }
        
        public final boolean isEnabled() {
            return false;
        }
        
        public final long component1() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        public final double component3() {
            return 0.0;
        }
        
        public final double component4() {
            return 0.0;
        }
        
        public final boolean component5() {
            return false;
        }
        
        public final boolean component6() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.data.Repository.LocationRow copy(long id, @org.jetbrains.annotations.NotNull()
        java.lang.String name, double lat, double lon, boolean isPrimary, boolean isEnabled) {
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
    
    /**
     * Everything the worker needs after persisting one run.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003JC\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00a8\u0006\u001c"}, d2 = {"Lcom/rainguard/data/Repository$RunResult;", "", "locationId", "", "tracked", "", "Lcom/rainguard/data/Repository$TrackedEvent;", "severityIncreasedIds", "removedEventIds", "(JLjava/util/List;Ljava/util/List;Ljava/util/List;)V", "getLocationId", "()J", "getRemovedEventIds", "()Ljava/util/List;", "getSeverityIncreasedIds", "getTracked", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"})
    public static final class RunResult {
        private final long locationId = 0L;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.rainguard.data.Repository.TrackedEvent> tracked = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<java.lang.Long> severityIncreasedIds = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<java.lang.Long> removedEventIds = null;
        
        public RunResult(long locationId, @org.jetbrains.annotations.NotNull()
        java.util.List<com.rainguard.data.Repository.TrackedEvent> tracked, @org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.Long> severityIncreasedIds, @org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.Long> removedEventIds) {
            super();
        }
        
        public final long getLocationId() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.rainguard.data.Repository.TrackedEvent> getTracked() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.Long> getSeverityIncreasedIds() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.Long> getRemovedEventIds() {
            return null;
        }
        
        public final long component1() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.rainguard.data.Repository.TrackedEvent> component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.Long> component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.Long> component4() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.data.Repository.RunResult copy(long locationId, @org.jetbrains.annotations.NotNull()
        java.util.List<com.rainguard.data.Repository.TrackedEvent> tracked, @org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.Long> severityIncreasedIds, @org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.Long> removedEventIds) {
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
    
    /**
     * A detected alert plus the id of its row in weather_events.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2 = {"Lcom/rainguard/data/Repository$TrackedEvent;", "", "alert", "Lcom/rainguard/engine/Alert;", "eventId", "", "(Lcom/rainguard/engine/Alert;J)V", "getAlert", "()Lcom/rainguard/engine/Alert;", "getEventId", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"})
    public static final class TrackedEvent {
        @org.jetbrains.annotations.NotNull()
        private final com.rainguard.engine.Alert alert = null;
        private final long eventId = 0L;
        
        public TrackedEvent(@org.jetbrains.annotations.NotNull()
        com.rainguard.engine.Alert alert, long eventId) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.engine.Alert getAlert() {
            return null;
        }
        
        public final long getEventId() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.engine.Alert component1() {
            return null;
        }
        
        public final long component2() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.data.Repository.TrackedEvent copy(@org.jetbrains.annotations.NotNull()
        com.rainguard.engine.Alert alert, long eventId) {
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