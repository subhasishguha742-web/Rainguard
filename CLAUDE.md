# RainGuard
Android-only weather early-warning app: notifies ~48h before rain/drizzle/thunderstorm. Fast, light, battery-friendly.
Stack: Python 3.11 (verify p4a compatibility), Kivy, Buildozer/python-for-android, SQLite, Open-Meteo, native Android WorkManager.
Full spec: docs/SPEC.md (read relevant sections only). Progress: docs/CHECKLIST.md.

## Rules
- Layering: engine/, services/, database/ are  Python ( while using most efficient effective modules  & imports ) . Android code lives only in android/ and app/platform/ behind small interfaces, so everything else runs under pytest on desktop.
- Background work must use real WorkManager/AlarmManager. Never Python timers or Kivy Clock.
- Parameterized SQL only, via a repository layer; UI never touches the DB. Migrations via PRAGMA user_version.
- Timestamps UTC in storage, local timezone (zoneinfo) for display.
- No hardcoded coordinates, no business logic in main.py, no sensitive data in logs.
- Minimal dependencies; justify any new one in one line first.
- Read existing files before editing; never overwrite working code. Never skip or weaken failing tests.
- Label status honestly: "unit-tested" vs "device-verified". Background features are not done until device-verified.
- If an architectural problem appears, stop, explain, recommend; no fragile workarounds.

## Commands
pytest -q | buildozer android debug | adb install -r bin/*.apk | adb logcat -s python:* RainGuard:*

## Workflow (per phase)
Plan (≤10 lines) → inspect → implement → run tests → report (files changed, test output, known limits) → update CHECKLIST → stop for my approval.
## Budgets (verify on a real low-end device, report actual numbers)
- Release APK size, per architecture: report; target < 30 MB
- Cold start to first screen: target < 3 s
- Idle RAM in foreground: report; target < 150 MB
- Background run: < 10 s, one network call per location, no wakelock beyond the run
- minSdk: lowest that dependencies allow (aim for 24); build arm64-v8a + armeabi-v7a

## graphify

This project has a knowledge graph at graphify-out/ with god nodes, community structure, and cross-file relationships.

Rules:
- When graphify-out/graph.json exists, run `graphify query "<question>"` before your first grep, search or source-file read for a codebase question, and put this rule in every subagent prompt that explores code. Read raw files only for lines the graph or an earlier read already located. Use `graphify path "<A>" "<B>"` for relationships and `graphify explain "<concept>"` for focused concepts. When the answer is under a Markdown heading, `graphify section "<heading>"` prints that section's text, so the .md need not be opened. These return a scoped subgraph, usually much smaller than GRAPH_REPORT.md or raw grep output.
- If graphify-out/wiki/index.md exists, use it for broad navigation instead of raw source browsing.
- Read graphify-out/GRAPH_REPORT.md only for broad architecture review or when query/path/explain do not surface enough context.
- After modifying code, run `graphify update .` to keep the graph current (AST-only, no API cost).
- A committed graphify-out/graph.json is rewritten whole on every build, so a large diff to it in a pull request is expected. Do not flag it as churn or suggest skipping the graph rebuild or its hooks.
