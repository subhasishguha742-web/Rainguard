package com.rainguard.network;

/**
 * Open-Meteo forecast client. Plain HttpURLConnection + org.json: no new dependency.
 * Retry with exponential backoff; 4xx (except 429) is not retried.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 #2\u00020\u0001:\u0002#$BY\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\t\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0002J\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015J\u0016\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015J \u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00122\u0006\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u001c\u001a\u00020\u0003J\u0016\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u0006\u0010\u001e\u001a\u00020\fJ\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00122\u0006\u0010\u001e\u001a\u00020\fJ\u0010\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\"H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"}, d2 = {"Lcom/rainguard/network/OpenMeteoClient;", "", "connectTimeoutMs", "", "readTimeoutMs", "maxRetries", "backoffBaseMs", "", "sleep", "Lkotlin/Function1;", "", "connect", "", "Ljava/net/HttpURLConnection;", "(IIIJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "execute", "url", "fetchForecast", "", "Lcom/rainguard/engine/HourlyForecast;", "lat", "", "lon", "fetchRaw", "forecastUrl", "geocode", "Lcom/rainguard/network/OpenMeteoClient$GeocodeHit;", "query", "limit", "parseForecast", "json", "parseGeocode", "readBody", "stream", "Ljava/io/InputStream;", "Companion", "GeocodeHit", "app_release"})
public final class OpenMeteoClient {
    private final int connectTimeoutMs = 0;
    private final int readTimeoutMs = 0;
    private final int maxRetries = 0;
    private final long backoffBaseMs = 0L;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit> sleep = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<java.lang.String, java.net.HttpURLConnection> connect = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String BASE_URL = "https://api.open-meteo.com/v1/forecast";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String GEOCODE_URL = "https://geocoding-api.open-meteo.com/v1/search";
    public static final int FORECAST_DAYS = 3;
    public static final long CACHE_TTL_MS = 1800000L;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> HOURLY_VARS = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.rainguard.network.OpenMeteoClient.Companion Companion = null;
    
    public OpenMeteoClient(int connectTimeoutMs, int readTimeoutMs, int maxRetries, long backoffBaseMs, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> sleep, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, ? extends java.net.HttpURLConnection> connect) {
        super();
    }
    
    /**
     * Synchronous geocoding search. Returns null on network/HTTP failure.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.rainguard.network.OpenMeteoClient.GeocodeHit> geocode(@org.jetbrains.annotations.NotNull()
    java.lang.String query, int limit) {
        return null;
    }
    
    /**
     * Parse the geocoding results array. Null on missing/malformed payload.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.rainguard.network.OpenMeteoClient.GeocodeHit> parseGeocode(@org.jetbrains.annotations.NotNull()
    java.lang.String json) {
        return null;
    }
    
    /**
     * Raw JSON body of a valid response, or null after retries.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String fetchRaw(double lat, double lon) {
        return null;
    }
    
    /**
     * Parsed forecast, or null if fetch or validation failed.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.rainguard.engine.HourlyForecast> fetchForecast(double lat, double lon) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String forecastUrl(double lat, double lon) {
        return null;
    }
    
    private final java.lang.String execute(java.lang.String url) {
        return null;
    }
    
    private final java.lang.String readBody(java.io.InputStream stream) {
        return null;
    }
    
    /**
     * Parse the hourly arrays into UTC records. Returns null when required
     * variables are missing or the payload is not valid JSON.
     * precipitation_probability may be null per hour (best_match model); those
     * hours keep a null probability and the engine falls back to rain+showers.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.rainguard.engine.HourlyForecast> parseForecast(@org.jetbrains.annotations.NotNull()
    java.lang.String json) {
        return null;
    }
    
    public OpenMeteoClient() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u000e"}, d2 = {"Lcom/rainguard/network/OpenMeteoClient$Companion;", "", "()V", "BASE_URL", "", "CACHE_TTL_MS", "", "FORECAST_DAYS", "", "GEOCODE_URL", "HOURLY_VARS", "", "getHOURLY_VARS", "()Ljava/util/List;", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.String> getHOURLY_VARS() {
            return null;
        }
    }
    
    /**
     * One geocoding hit (coordinates only; no sensitive data).
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J?\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001d"}, d2 = {"Lcom/rainguard/network/OpenMeteoClient$GeocodeHit;", "", "name", "", "lat", "", "lon", "admin1", "country", "(Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;)V", "getAdmin1", "()Ljava/lang/String;", "getCountry", "getLat", "()D", "getLon", "getName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"})
    public static final class GeocodeHit {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String name = null;
        private final double lat = 0.0;
        private final double lon = 0.0;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String admin1 = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String country = null;
        
        public GeocodeHit(@org.jetbrains.annotations.NotNull()
        java.lang.String name, double lat, double lon, @org.jetbrains.annotations.Nullable()
        java.lang.String admin1, @org.jetbrains.annotations.Nullable()
        java.lang.String country) {
            super();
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
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getAdmin1() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getCountry() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        public final double component2() {
            return 0.0;
        }
        
        public final double component3() {
            return 0.0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component4() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component5() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rainguard.network.OpenMeteoClient.GeocodeHit copy(@org.jetbrains.annotations.NotNull()
        java.lang.String name, double lat, double lon, @org.jetbrains.annotations.Nullable()
        java.lang.String admin1, @org.jetbrains.annotations.Nullable()
        java.lang.String country) {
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