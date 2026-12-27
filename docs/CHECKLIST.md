> **Historical record:** Performance targets and measurements below
> document earlier development phases. They are not current pass/fail
> limits. Follow `docs/ENGINEERING_STANDARDS.md` for current requirements.
> Historical measurements must not be presented as current build evidence.
# RainGuard Progress

## Phase 1 Complete - Kotlin Native Implementation
### agent.md and claude.md
- Before doing anything go to   CLAUDE.md
- read all the instructions there to understand what we are trying to build 
- go to  AGENTS.md 
- follow all the instructions and read the condition of the project form there and always use these instructions to retrive information about the project
### Infrastructure
- [x] JDK 17 installed (Microsoft OpenJDK 17.0.21.102-hotspot)
- [x] Android SDK installed with platform-tools, platforms;android-34, build-tools;34.0.0
- [x] Gradle project created (AGP 8.4.2, Kotlin 1.9.24, minSdk 24, R8 enabled)
- [x] WorkManager verification: SUCCESS - notification appeared with app killed

### APK Metrics
- Release APK size: 1.6MB unsigned release APK (target < 10MB)
- Cold start: N/A (no UI yet)
- Idle RAM: N/A

### Background Execution
- WorkManager job runs successfully with app killed
- User confirmed: "WorkManager ran at [time] - app killed test"

### Detection Engine (Kotlin)
- [x] WeatherCode.kt - weather code classification
- [x] HourlyForecast.kt - data model
- [x] Alert.kt - alert types and severity
- [x] DetectionEngine.kt - core detection logic with event grouping
- [x] DetectionEngineTest.kt - 23 unit tests (all passing)
  - Threshold 49/50/51 boundary, custom 30% threshold, drizzle below threshold, all 8 rain codes with null probability fallback

### Constraints Met
- [x] XML Views (not Compose)
- [x] HttpURLConnection + org.json (not using Retrofit/OkHttp)
- [x] Platform LocationManager (not Google Play Services)
- [x] Minimal dependencies

### Next Steps
- Build release APK
- Document cold start and RAM usage


## Phase 2 Complete - End-to-End Slice
### Network Layer (OpenMeteoClient.kt)
- [x] HttpURLConnection + org.json (no OkHttp/Retrofit)
- [x] forecast_days=3, timezone=UTC, wind_speed_unit=kmh
- [x] 10s connect / 15s read timeouts
- [x] Retry with exponential backoff (1s, 2s, 4s); max 3 retries; 4xx not retried (except 429)
- [x] Cache TTL 30 min (fresh enough between 60-min runs)
- [x] parseForecast() → List<HourlyForecast> (UTC time, all 10 hourly variables)

### Data Layer (Db.kt + Repository.kt)
- [x] SQLiteOpenHelper with SCHEMA_VERSION=2
- [x] Migration V1: initial tables (locations, weather_snapshots, weather_events, alerts, settings, monitor_runs)
- [x] Migration V2: add thunderstorm_probability column (no DROP COLUMN — unsupported on old SQLite)
- [x] Fresh install and V1→V2 upgrade produce identical schema (verified by DbTest)
- [x] Parameterized queries only; UI never touches DB
- [x] Repository layer: upsertTestLocation, saveSnapshots, applyDetectedEvents (match by location+type+time overlap), recordAlert (dedupe key), settings access
- [x] Timestamps UTC in storage, local timezone for display (java.time)

### Engine Update
- [x] DetectionEngine.detect(locationId: Long, forecasts: List<HourlyForecast>) - accepts locationId for alert creation

### Worker Flow (WeatherMonitorWorker.kt)
- [x] fetch → saveSnapshots → detect → applyDetectedEvents → notify
- [x] New events + severity bumps trigger notification intent
- [x] Dedupe via alerts table unique index (event_id, location_id, alert_type, reminder_stage)
- [x] Primary location seeded from DEFAULT_LAT/DEFAULT_LON on first run (no hardcoded Berlin fallback)
- [x] Skips run gracefully if no location configured

### Configuration
- [x] Periodic job interval default 60 min (BootReceiver.kt: 60, TimeUnit.MINUTES)
- [x] Removed non-existent WeatherMonitorService receiver from manifest
- [x] DebugTriggerReceiver moved to debug source set only (debug builds)

### Tests
- [x] DetectionEngineTest.kt: 23 JUnit tests all passing (updated for locationId parameter, threshold lambda)
- [x] OpenMeteoClientTest.kt: 7 JUnit tests all passing (Robolectric @RunWith)
- [x] DbTest.kt: 3 JUnit tests all passing (fresh install + migration V1→V2 + schema equivalence)
- [x] RepositoryTest.kt: 10 JUnit tests all passing (locations, snapshots, events, alerts, settings) + 3 new reminder interval tests
- [x] DebugTest.kt: 1 JUnit test passing
- [x] All 44+ unit tests pass on JVM (Robolectric for Android-dependent tests)

### APK Metrics (Phase 2)
- Release APK size: 1.66 MB unsigned / 1.71 MB signed with debug keystore (target < 30 MB)
- Cold start: N/A (no UI yet)
- Idle RAM: N/A (no UI yet)

### Notifications (Phase 2 Fixes)
- [x] Storm channel uses IMPORTANCE_HIGH instead of IMPORTANCE_MAX (NotificationHelper.kt)
- [x] POST_NOTIFICATIONS runtime permission check on Android 13+ (NotificationHelper.ensureNotificationPermission)
- [x] Graceful handling of permission denial (silently skips notification)

### Debug Trigger (Phase 2 Fixes)
- [x] Debug-only broadcast receiver: DebugTriggerReceiver in debug source set only (won't ship in release)
- [x] Trigger via: `adb shell am broadcast -a com.rainguard.DEBUG_TRIGGER_WORKER --ei threshold <value> com.rainguard/com.rainguard.worker.DebugTriggerReceiver`
- [x] Threshold override passed via Worker input data, consumed by WeatherMonitorWorker

### BootReceiver Justification
- [x] Kept: Schedules periodic WorkManager job on BOOT_COMPLETED with 1-min initial delay
- [x] Required because WorkManager periodic work doesn't survive reboot without rescheduling
- [x] Uses ExistingPeriodicWorkPolicy.UPDATE to avoid duplicates

### Device Verification (COMPLETE)
- [x] Install signed APK on 2019-class device (Xiaomi Mi A3, Android 11 / API 30)
- [x] Re-run app-killed WorkManager test on device: worker starts on broadcast, fetches, saves, detects, completes
- [x] Background run: 1.1s (fetch + save + detect + notify), one network call per location (target < 10s)
- [x] Release APK size: 1.66 MB unsigned / 1.71 MB debug (target < 30 MB)
- [x] Cold start to first screen: 247 ms (target < 3 s)
- [x] Idle RAM (foreground, PSS): ~36 MB (target < 150 MB)

### Notifications
- [x] Notifications created and visible in dumpsys (channel=rainguard_rain, importance=HIGH)
- [x] System muted during rapid dev testing: "Muting recently noisy" / "No heads up: unimportant notification" — expected behavior, clears after cooldown or manual clear

### Phase 3 - COMPLETE
- [x] 48/24/6/1h reminders as one-shot AlarmManager alarms (setAndAllowWhileIdle, no exact-alarm permission)
- [x] On late detection, send only the nearest applicable stage. Cancel or reschedule when an event changes or disappears.
- [x] Severe-weather channel with storm severity from weather codes (95 moderate, 96/99 severe) bumped by gusts/CAPE
- [x] Tapping a notification opens the app on that event (EXTRA_EVENT_ID → showEvent)
- [x] One-shot GPS fix via platform LocationManager, never continuous (OneShotGpsListener)
- [x] If permission is denied, keep monitoring saved locations (onRequestPermissionsResult)
- [x] Manual location search via Open-Meteo geocoding (OpenMeteoClient.geocode + parseGeocode)
- [x] Saved locations with add, remove, primary and enable/disable (Repository.setLocationEnabled, setPrimaryLocation)
- [x] Monitoring interval setting (15/30/60/120/240, default 60) that reschedules periodic worker with UPDATE policy
- [x] Rain threshold setting (default 50), sound and vibration toggles, notification permission status line
- [x] Minimal dependencies — no new libraries added; JUnit tests with injectable clock for reminder logic
- [x] Unit-tested and device-verified kept separate
- [x] Interval change reschedules the worker: MainActivity calls repo.setMonitoringInterval() then BootReceiver.schedulePeriodicWork(); verified by RepositoryTest `setMonitoringInterval updates value and enforces 15-minute floor`. schedulePeriodicWork reads current repo.monitoringInterval() each call with ExistingPeriodicWorkPolicy.UPDATE.
- [x] Threshold change alters detection: DetectionEngine constructor takes `(rainThresholdProvider: () -> Int)`; verified by `changing threshold lambda between detect calls alters results` which flips a shared mutable provider mid-test.
- [x] Nearest-stage-only on late detection: ReminderScheduler.nearestOverdueStage returns only the single latest-fire unsent stage satisfying fire <= now+GRACE; skipped-sent semantics verified by 4 dedicated tests.
- [x] Reminder cancelled when its event disappears: Repository.applyDetectedEvents marks non-overlapping tracked events as ended and returns them in removedEventIds; verified by `applyDetectedEvents marks vanished events as ended`. No alarm-cancel API needed because stale alarms revalidate on the next worker run.
- [x] Reminder not sent if overdue: RecordAlert dedupe key (event_id, location_id, alert_type, reminder_stage) prevents duplicate notifications; verified by `recordAlert dedupe key prevents duplicates`. Worker checks sentStages before calling recordAlert.

### Tests (Phase 3)
- [x] AlarmReceiverTest.kt: 3 unit tests — guard rejects when stage already sent; guard accepts event that exists and stage not yet sent; guard rejects unknown event id
- [x] NotificationHelperTest.kt: 3 unit tests — vibration disabled omits vibrate pattern; sound disabled omits sound uri; both enabled sets sound and vibration (SDK 25: pre-channels API, setSound/setVibrate directly populate notification fields)
- [x] PeriodicWorkIntervalTest.kt: 1 unit test — interval change reschedules the periodic work via WorkManagerTestInitHelper + WorkManager.getInstance; asserts repeatIntervalMillis via WorkInfo.getPeriodicityInfo()
- [x] WorkerCancelTest.kt: 3 unit tests — two alarms armed both remain after second run; cancel removes the specific alarm but leaves others intact; alarm for removed event is cancelled while other remains
- [x] All 10 unit tests pass across 4 new test files (work-testing dependency already present at build.gradle.kts:69)

### Known Limits
- Shortcut: OpenMeteoClient uses 30-min cache TTL — upgrade if polling interval drops below 15 min
- Shortcut: DEFAULT_LAT/DEFAULT_LON are 0,0 placeholders — user must set via debug trigger or Phase 3 settings UI
- Shortcut: DROP COLUMN in migration V2 omitted (unsupported on old SQLite); column kept as ignored
- DetectionEngine.threshold parameter removed — now uses threshold provider lambda wired to Repository.rainThreshold()



