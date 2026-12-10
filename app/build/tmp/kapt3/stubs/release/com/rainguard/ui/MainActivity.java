package com.rainguard.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 (2\u00020\u0001:\u0001(B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010\u0011\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J-\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u000e\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016\u00a2\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\bH\u0002J\u0010\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\rH\u0002J\b\u0010\"\u001a\u00020\bH\u0002J\b\u0010#\u001a\u00020\bH\u0002J\u0010\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u000bH\u0002J\u0010\u0010&\u001a\u00020\b2\u0006\u0010\'\u001a\u00020\u0016H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006)"}, d2 = {"Lcom/rainguard/ui/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "client", "Lcom/rainguard/network/OpenMeteoClient;", "repo", "Lcom/rainguard/data/Repository;", "bindLocations", "", "bindSettings", "localTime", "", "epochSeconds", "", "locationActions", "row", "Lcom/rainguard/data/Repository$LocationRow;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "saveFromGps", "loc", "Landroid/location/Location;", "searchLocations", "showEvent", "eventId", "showNotificationStatus", "startGpsFix", "status", "msg", "updateThresholdLabel", "threshold", "Companion", "app_release"})
public final class MainActivity extends androidx.appcompat.app.AppCompatActivity {
    
    /**
     * Extra a notification passes so the app opens on that event.
     */
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_EVENT_ID = "event_id";
    @org.jetbrains.annotations.NotNull()
    private static final int[] INTERVALS = {15, 30, 60, 120, 240};
    private static final int LOC_PERM = 2001;
    @org.jetbrains.annotations.NotNull()
    private final com.rainguard.data.Repository repo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.rainguard.network.OpenMeteoClient client = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.rainguard.ui.MainActivity.Companion Companion = null;
    
    public MainActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void showEvent(long eventId) {
    }
    
    private final void showNotificationStatus() {
    }
    
    private final void bindSettings() {
    }
    
    private final void updateThresholdLabel(int threshold) {
    }
    
    private final void bindLocations() {
    }
    
    private final void locationActions(com.rainguard.data.Repository.LocationRow row) {
    }
    
    /**
     * One-shot GPS fix via the platform LocationManager — never continuous.
     */
    private final void startGpsFix() {
    }
    
    private final void saveFromGps(android.location.Location loc) {
    }
    
    private final void searchLocations() {
    }
    
    @java.lang.Override()
    public void onRequestPermissionsResult(int requestCode, @org.jetbrains.annotations.NotNull()
    java.lang.String[] permissions, @org.jetbrains.annotations.NotNull()
    int[] grantResults) {
    }
    
    private final void status(java.lang.String msg) {
    }
    
    private final java.lang.String localTime(long epochSeconds) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/rainguard/ui/MainActivity$Companion;", "", "()V", "EXTRA_EVENT_ID", "", "INTERVALS", "", "LOC_PERM", "", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}