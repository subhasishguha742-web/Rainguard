## Binding Project Direction

The authoritative product and engineering requirements are:

- `docs/ENGINEERING_STANDARDS.md`
- `docs/COMPOSE_MIGRATION_PLAN.md`

These documents supersede older conflicting numeric performance budgets.

Build RainGuard to be lightweight, fast, battery-efficient and reliable on older Android devices.

All user-facing application screens must ultimately use Jetpack Compose.

Do not introduce new XML-based screen layouts. Migrate existing XML screens incrementally, preserving the existing application logic and behavior.

Do not claim performance improvements without real measurements.
Do not claim UI migration is complete without working screens and verification evidence.

## Knowledge retrieval order (MANDATORY)
1. For any codebase question, run `graphify query "<q>"` / `graphify explain "X"` / `graphify path "A" "B"` first, and read relevant notes in `obsidian-vault/`.
2. Read or grep source files ONLY if the graph/vault has no answer or is insufficient. Say which one you fell back to and why.
3. Details and update commands: see AGENTS.md.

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


## Workflow (per phase)
Plan (≤10 lines) → inspect → implement → test → report (files changed, test output, limits) → update CHECKLIST → stop for approval.
- minSdk: lowest that dependencies allow (aim for 24); build arm64-v8a + armeabi-v7a

## Android UI Development Rules

Before making UI changes, read:
- AI_IMPLEMENTATION_CONTEXT.md
- UI_IMPLEMENTATION_PLAN.md
- .claude/skills/taste-skill/SKILL.md
- DESIGN.md (if present)

Use the installed Vercel Web Interface Guidelines
and Awesome Design MD resources.

Use Playwright CLI where applicable.

Always update AI_IMPLEMENTATION_CONTEXT.md
and UI_IMPLEMENTATION_PLAN.md after major milestones.

Performance and ease of use take priority
over visual decoration.

After context compaction, read the persistent
implementation context before continuing.

## UI Mission (authoritative)

Build the complete native UI for RainGuard. Priority order is strict and never traded
downward: (1) speed and lightness, (2) ease of use, (3) playful personality,
(4) feature completeness.

**UI quality direction:** Build an attractive, modern, clean, readable and easy-to-use Jetpack Compose interface. Prioritize responsiveness, accessibility and low overhead.
- Use Jetpack Compose for all user-facing screens; do not add new XML screen layouts.
- Migrate existing XML screens incrementally, preserving behavior, navigation and business logic.
- Prefer lightweight native and Compose components, vector assets where appropriate, and restrained animations.
- Add dependencies only when justified; evaluate their impact on startup, memory, APK size and compatibility.

**Phases:** 0 docs + toolkit decision -> 1 theme from DESIGN.md -> 2 onboarding +
permissions -> 3 Home -> 4 Alert detail -> 5 Locations -> 6 Weather history ->
7 Settings -> 8 polish, final budgets, final report.

**Tool gates -- no silent substitutions. If one is unavailable, STOP and say so:**
1. Taste Skill (.claude/skills/taste-skill): invoke before designing and before
   finishing every screen; written taste review per screen in the LEDGER.
2. Awesome Design MD (awesome-design-md/design-md/): 2-3 references -> docs/ui/DESIGN.md;
   all tokens live in one theme location in code.
3. Vercel Web Interface Guidelines: every rule mapped in docs/ui/GUIDELINES_MAP.md to its
   Android equivalent or "N/A + reason"; per-screen pass/fail in docs/ui/audits/.
4. Playwright CLI: HTML prototype per screen in docs/ui/proto/ from DESIGN.md tokens,
   checked at 360x800 and 320x640, light/dark, large font, then ported natively.
   Evidence in docs/ui/shots/.

**Per-screen loop:** Taste Skill -> HTML prototype -> Playwright checks -> Vercel audit ->
native port -> device shots + budget measurement -> LEDGER -> commit `ui(<phase/screen>): ...`.
All six screens need loading, empty, error, offline, large-font, dark states.

On session start and after ANY compaction: re-read CLAUDE.md, docs/ui/LEDGER.md and
docs/ui/DESIGN.md BEFORE acting. Continue from the LEDGER's "Next action".
If a rule here conflicts with a convenience, the rule wins.

## Compact Instructions

Preserve across compaction: current phase and screen; the hard budgets above; the four
tool gates and their evidence paths; decisions made (with measured numbers); open
blockers. Re-read docs/ui/LEDGER.md, docs/ui/DESIGN.md, docs/ui/GUIDELINES_MAP.md
before continuing. Never claim a budget is met without a recorded measurement.