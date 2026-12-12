# RainGuard spec

## Detection (hourly rows, pure Python)
- Rain: precip_prob >= threshold (default 50, user-settable). If prob is missing, use rain+showers > 0.
  Rain/shower WMO codes {61,63,65,66,67,80,81,82} alert only when prob is missing or >= threshold.
- Drizzle {51,53,55,56,57}: always alerts, ignoring threshold.
- Thunderstorm {95,96,99}, plus a thunderstorm-probability variable only if verified to exist in Phase 0.
  CAPE and gusts are supporting signals only, never "probability".
- Rain tiers (internal labels, not official ratings): 50-69 warning, 70-84 strong, 85+ high-confidence.
  Storm severity: code-based (95 moderate, 96/99 severe), bumped by gusts/CAPE.
- Output structured alert objects: location, type, severity, probability, rainfall, start/end.

## Events
- Merge consecutive qualifying hours (gap <= 1h) of the same location into one event; mixed rain/drizzle hours merge into one rain event, storms stay separate.
- Stable identity: match new forecast events to existing active events by location + type + time overlap (not a hash of start time).
- On forecast change: update times/severity, reschedule reminders, cancel reminders for vanished events, keep history, never duplicate.

## Reminders
- Stages: 48h, 24h, 6h, 1h before start. Each is a one-shot scheduled alarm/work item, state persisted in SQLite.
- On fire: re-validate against the latest snapshot; skip if cancelled or overdue.
- Late detection: send only the nearest applicable stage (one notification, not a burst); if event starts before next cycle, send a current-weather alert.
- Dedupe key: (event_id, location_id, alert_type, stage). Re-alert only on severity increase or a genuinely new event.

## Weather API (Open-Meteo)
- Hourly: temperature_2m, relative_humidity_2m, precipitation_probability, precipitation, rain, showers, weather_code, wind_speed_10m, wind_gusts_10m, cape (+ thunderstorm probability only if it exists).
- forecast_days=3, timeout, retry with backoff, response validation, shared session, cache (skip fetch if fresh), offline = cached data. Geocoding via Open-Meteo geocoding API.
- Phase 0: make a real call, record which variables exist in docs/API_NOTES.md; implement fallbacks for the rest.

## Android
- Periodic unique WorkManager job, default 60 min; selectable 15/30/60/120/240; network constraint; no overlap; reschedule on settings change (UPDATE policy). Inexact timing, never promise exact times.
- Verify WorkManager survives reboot on a device before adding any boot receiver.
- 4 channels: rain, drizzle, storm, severe. Content: location, event, start time, probability, rainfall, severity. Sound/vibration configurable. POST_NOTIFICATIONS on 13+, graceful on denial. No claims of bypassing DND. Tap opens the event.
- Location: balanced-power one-shot fix, never continuous. Denied permission -> keep monitoring saved locations.

## Database
locations(id,name,latitude,longitude,is_primary,is_enabled,created_at)
weather_snapshots(id,location_id,forecast_time,fetched_at,temperature,precipitation_probability,precipitation,weather_code,thunderstorm_probability,wind_speed,wind_gusts,raw_data)
weather_events(id,location_id,event_type,start_time,end_time,max_probability,expected_precipitation,severity,status,created_at,updated_at)
alerts(id,event_id,location_id,alert_type,reminder_stage,sent_at,delivery_status)
settings(id,monitoring_interval,rain_threshold,sound_enabled,vibration_enabled,gps_enabled,temperature_unit)
monitor_runs(id,started_at,completed_at,status,error_message)
Add indexes on (location_id, forecast_time), (location_id, status, start_time), and alerts dedupe key.

## UI (Kivy, dark, lightweight, 5 screens)
Home: location, temp, conditions, rain prob, next rain/storm, last update, monitoring status.
Forecast: hourly rain prob, amount, conditions, wind, storm info.
Alerts: upcoming rain/drizzle/storm events and reminders with times and severity.
History: past events, notifications, forecasts; location/date filters.
Settings: interval, threshold, locations, permission status, sound/vibration, unit, manual refresh.

## Tests (pytest, mocked API)
Threshold edges (<50, =50, >50), drizzle below threshold, rain/storm codes, missing variables, invalid responses, grouping, cancellation, time shifts, dedupe, reminder scheduling, multi-location, DB persistence, interval change, DST/timezones, offline.
Manual device checklist (docs/DEVICE_TESTS.md): app open, backgrounded, screen locked, process killed, reboot, no internet, GPS off, notifications denied, battery saver, interval change.

## Android UI Development Rules

Read before UI work: CLAUDE.md, docs/ui/LEDGER.md, docs/ui/DESIGN.md, .claude/skills/taste-skill/SKILL.md.
Stack is locked: Kotlin, XML Views + ViewBinding, no Compose, no Node tooling.
Priority: speed and lightness > ease of use > playful look > features.

Build discipline (non-negotiable):
- Compile after every screen: .\gradlew.bat :app:compileDebugKotlin --console=plain 2>&1 | Select-String "^e:"
- Never end a turn with a failing build or failing tests. Report the pass count from the result XMLs.
- Never use Kotlin keywords as identifiers (when, in, is, object...).
- Never add a dependency without proving the coordinates resolve in the build output.
- Never claim a gate passed without evidence from a command that ran successfully.
- Never use git add -f; run git status --short before every commit and confirm no build/ or .gradle/ paths.
- Write files as UTF-8 without BOM; no mojibake.

Verification: on-device checks (adb screencap, uiautomator dump) in Phase D. JVM screenshot tests only after the dependency is verified.
After context compaction, re-read CLAUDE.md, docs/ui/LEDGER.md and docs/ui/DESIGN.md before acting.