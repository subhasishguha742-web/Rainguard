# RainGuard UI Ledger

Single source of truth for UI progress. Updated after every meaningful step.
Read with docs/ui/DESIGN.md and CLAUDE.md ("UI Mission (authoritative)") before acting.

## Phase checklist

Every phase needs: prototype + device shots in `docs/ui/shots/<screen>/`, per-screen
Vercel audit in `docs/ui/audits/<screen>.md`, taste review below, measured budgets,
commit `ui(<phase>): <what>`.

| # | Phase | Evidence | Status |
|---|-------|----------|--------|
| 0 | Docs + toolkit decision (Compose vs XML measured) | this file; docs/ui/DESIGN.md; docs/ui/GUIDELINES_MAP.md | in progress |
| 1 | Theme: one token location generated from DESIGN.md | app/src/main/res/values/ (colors/type/dimens/theme) | not started |
| 2 | Onboarding + permissions (location, notifications, battery) | shots/onboarding/; audits/onboarding.md | not started |
| 3 | Home: conditions, 48h outlook, risk status | shots/home/; audits/home.md | not started |
| 4 | Alert detail + storm severity | shots/alert/; audits/alert.md | not started |
| 5 | Locations: GPS + manual add/remove | shots/locations/; audits/locations.md | not started |
| 6 | Weather history | shots/history/; audits/history.md | not started |
| 7 | Settings: interval, threshold, sound/vibration | shots/settings/; audits/settings.md | not started |
| 8 | Polish, final budget measurement, final report | final numbers below | not started |

States required for every screen: loading, empty, error, offline, large font scale, dark.

## Budget measurements

Baseline (pre-UI, docs/CHECKLIST.md): release APK 1.66 MB unsigned / 1.71 MB signed,
cold start 247 ms, idle RAM ~36 MB PSS.

| Metric | Budget | Current | How measured | Date |
|---|---|---|---|---|
| Release APK, signed | <= 3 MB | — | `ls -l app/build/outputs/apk/release/` | — |
| Debug APK (reference) | — | 6.31 MB | `ls -l` (build dir) | 2026-12-09 |
| Cold start | <= 350 ms | — | `adb shell am start -W` | — |
| Idle RAM (foreground PSS) | <= 50 MB | — | `adb shell dumpsys meminfo com.rainguard` | — |
| Jank (scroll/transitions) | 60 fps | — | `adb shell dumpsys gfxinfo com.rainguard` | — |

## Decision log

| Date | Decision | Reason | Measured |
|---|---|---|---|
| 2026-12-09 | UI toolkit TBD: XML Views + ViewBinding vs Compose | must measure, not assume | — |

## Taste reviews

Per screen, written here: what generic/"AI-default" patterns the Taste Skill pass found and
what was changed. None yet.

## Blockers

- **No device attached.** `adb devices` returns an empty list. Device shots, cold start,
  RAM and jank cannot be measured until the Mi A3 is connected. All on-device evidence
  entries stay open.
- Vercel guidelines: full text must be fetched from the source; the local
  `web-interface-guidelines` skill/README is the fallback if the network fetch fails.
- Taste Skill is a web-page skill; it is applied through the mandated HTML prototype
  phase, not substituted.

## Next action

Decide toolkit by measurement: build current XML+ViewBinding debug APK size baseline,
then check what Compose would add (BOM + runtime + material3 deps, `analyze`/`apk` diff),
and record both in the decision log. Then pick 2-3 Awesome Design MD references and write
docs/ui/DESIGN.md.
