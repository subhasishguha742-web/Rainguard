# RainGuard
Android-only weather early-warning app: notifies ~48h before rain/drizzle/thunderstorm. Must be fast and light on low-end phones (2019-class hardware).
Stack: Kotlin, XML Views (no Compose), WorkManager + AlarmManager, SQLite, Open-Meteo, JDK 17, Gradle (Windows-native). No Python in the app.
Full spec: docs/SPEC.md (read relevant sections only). Progress: docs/CHECKLIST.md.

## Rules
- Layering: engine/, data/, network/ are plain Kotlin with no android.* imports where possible, so JUnit runs on the JVM. Android code (Worker, notifications, location, UI) stays thin and calls into these.
- Never use handler/timer loops for background work. Real WorkManager/AlarmManager only.
- Parameterized queries only, via a repository layer; UI never touches the DB. Versioned migrations.
- Timestamps UTC in storage, local timezone for display (java.time).
- No hardcoded coordinates, no sensitive data in logs.
- Minimal dependencies: every new library needs a one-line justification and its APK size impact.
- Read existing files before editing. Never skip or weaken failing tests.
- Label status honestly: "unit-tested" vs "device-verified". Background features are not done until device-verified.
- If an architectural problem appears, stop, explain, recommend.

## Commands
gradlew test | gradlew assembleDebug | adb install -r app/build/outputs/apk/debug/*.apk | adb logcat

## Budgets (measure on my 2019 phone, report real numbers)
Release APK < 10 MB; cold start < 1.5 s; idle RAM < 100 MB; background run < 10 s, one request per location.

## Workflow (per phase)
Plan (≤10 lines) → inspect → implement → test → report (files changed, test output, limits) → update CHECKLIST → stop for approval.
## Budgets (verify on a real low-end device, report actual numbers)
- Release APK size, per architecture: report; target < 30 MB
- Cold start to first screen: target < 3 s
- Idle RAM in foreground: report; target < 150 MB
- Background run: < 10 s, one network call per location, no wakelock beyond the run
- minSdk: lowest that dependencies allow (aim for 24); build arm64-v8a + armeabi-v7a