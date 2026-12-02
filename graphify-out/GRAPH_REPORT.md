# Graph Report - RainGuard  (2026-12-02)

## Corpus Check
- 123 files · ~330,363 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 41 file(s) not represented in the graph (top: .bin 7, .properties 7, .xml 7)

## Summary
- 1312 nodes · 2487 edges · 77 communities (53 shown, 24 thin omitted)
- Extraction: 95% EXTRACTED · 5% INFERRED · 0% AMBIGUOUS · INFERRED: 113 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `18405377`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Board UI Formatting Utilities
- OpenMeteoClient
- CLI Environment Hook Tests
- Weather Alert Model Classes
- Db
- RepositoryTest
- MainActivity
- Ponytail Band Import Ledger
- ponytail.mjs
- Test
- code_stats
- .bindSettings
- Ponytail Configuration Management
- Ponytail Code Map Generation
- Ponytail Activation and Tracking
- Benchmark Code Analysis Execution
- Dynamic Module Import Utilities
- WeatherMonitorWorker.kt
- BootReceiver.kt
- cursor-hooks.test.js
- HourlyForecast
- Ponytail Behavior Integration Tests
- check-rule-copies.js
- Repository
- .rainThreshold
- commands.test.js
- LLM Benchmark Completeness Evaluation
- AlertType
- Ponytail Pi Extension Integration
- NotificationHelper
- qoder-plugin.test.js
- OneShotGpsListener
- cursor-hooks.js
- ref_os
- ponytail-subagent.js
- package.test.js
- graphify
- band
- Ponytail Package Metadata Configuration
- visit
- correctness.js
- ref_fs
- Benchmark Answer Quality Judge
- Ponytail Python Plugin Module
- publish-openclaw-skills.js
- GitHub Actions Publish Workflow
- Promptfoo Test Metric Configuration
- Promptfoo GPT Configuration
- GitHub Actions CI Test Workflow
- Promptfoo Default Configuration
- Promptfoo Gemini Configuration
- PDF Fixtures and Comparison Script
- OpenClaw Skill Generator System
- Gemini Extension Test Suite
- Hermes Plugin Test Suite
- Windows Hooks Integration Tests
- opencode-plugin.test.js
- Marketplace Configuration
- Plugin Manifest
- Version Check Script
- TypeScript Type Definitions
- Extension Package Config
- Funding Configuration
- Ponytail Statusline Shell
- OpenCode Configuration
- update-graphify.sh script

## God Nodes (most connected - your core abstractions)
1. `Repository` - 45 edges
2. `DetectionEngine` - 31 edges
3. `register()` - 31 edges
4. `RepositoryTest` - 28 edges
5. `OpenMeteoClient` - 25 edges
6. `DetectionEngineTest` - 25 edges
7. `MainActivity` - 19 edges
8. `getPonytailInstructions()` - 17 edges
9. `Alert` - 15 edges
10. `_fail()` - 15 edges

## Surprising Connections (you probably didn't know these)
- `Repository` --references--> `Db`  [EXTRACTED]
  app/src/main/java/com/rainguard/data/Repository.kt → app/src/main/java/com/rainguard/data/Db.kt
- `MainActivity` --calls--> `Db`  [EXTRACTED]
  app/src/main/java/com/rainguard/ui/MainActivity.kt → app/src/main/java/com/rainguard/data/Db.kt
- `WeatherMonitorWorker` --calls--> `Db`  [EXTRACTED]
  app/src/main/java/com/rainguard/worker/WeatherMonitorWorker.kt → app/src/main/java/com/rainguard/data/Db.kt
- `RepositoryTest` --references--> `Db`  [EXTRACTED]
  app/src/test/java/com/rainguard/data/RepositoryTest.kt → app/src/main/java/com/rainguard/data/Db.kt
- `MainActivity` --calls--> `Repository`  [EXTRACTED]
  app/src/main/java/com/rainguard/ui/MainActivity.kt → app/src/main/java/com/rainguard/data/Repository.kt

## Import Cycles
- None detected.

## Communities (77 total, 24 thin omitted)

### Community 0 - "Board UI Formatting Utilities"
Cohesion: 0.06
Nodes (79): RFC-4180, boardHtml(), day(), duration(), elapsed(), esc(), fmtTokens(), json() (+71 more)

### Community 1 - "OpenMeteoClient"
Cohesion: 0.15
Nodes (4): OpenMeteoClient, GeocodeHit, DebugTest, OpenMeteoClientTest

### Community 2 - "CLI Environment Hook Tests"
Cohesion: 0.03
Nodes (60): assert, bandFlag, claudeEnv, codebuddyConfigDir, codebuddyEnv, codebuddyHome, codebuddyState, codexData (+52 more)

### Community 3 - "Weather Alert Model Classes"
Cohesion: 0.15
Nodes (11): DetectionEngine, DetectionResult, Event, QualifyingHour, WeatherCode, WeatherType, DRIZZLE, NONE (+3 more)

### Community 4 - "Db"
Cohesion: 0.15
Nodes (3): Db, Migrations, DbTest

### Community 7 - "Ponytail Band Import Ledger"
Cohesion: 0.05
Nodes (51): csvRow(), field(), fs, HAIKU_55_LONG, human(), ledgerDir(), mergeRows(), modelId() (+43 more)

### Community 8 - "ponytail.mjs"
Cohesion: 0.19
Nodes (15): getDefaultMode(), __dirname, frontmatterField(), parseCommandFile(), parseSkillFile(), persistMode(), readCommands(), readMode() (+7 more)

### Community 9 - "Test"
Cohesion: 0.22
Nodes (3): ReminderScheduler, StagePlan, ReminderSchedulerTest

### Community 11 - "code_stats"
Cohesion: 0.18
Nodes (8): chat_code_loc(), code_stats(), _count(), git_diff_stats(), gz(), _is_test(), score_workspace(), _selfcheck_split()

### Community 13 - "Ponytail Configuration Management"
Cohesion: 0.13
Nodes (28): fs, getConfigDir(), getConfigPath(), getHideStatus(), getQuietStartup(), isDeactivationCommand(), normalizeConfigMode(), normalizeMode() (+20 more)

### Community 14 - "Ponytail Code Map Generation"
Cohesion: 0.04
Nodes (44): BUDGET, buildMap(), { execFileSync }, fs, LANG, listFiles(), namesIn(), path (+36 more)

### Community 15 - "Ponytail Activation and Tracking"
Cohesion: 0.11
Nodes (25): activate(), claudeDir, { execFileSync }, finish(), fs, path, settingsPath, finish() (+17 more)

### Community 16 - "Benchmark Code Analysis Execution"
Cohesion: 0.11
Nodes (18): _cli_call(), aggregate(), _base_cmd(), _claude_version(), _git(), _git_snapshot(), main(), _one() (+10 more)

### Community 17 - "Dynamic Module Import Utilities"
Cohesion: 0.09
Nodes (28): _contained(), _fail(), _find(), _find_class(), _import(), _import_pkg(), _ok(), _py() (+20 more)

### Community 19 - "BootReceiver.kt"
Cohesion: 0.09
Nodes (4): DebugTriggerReceiver, RainGuardApplication, AlarmReceiver, BootReceiver

### Community 20 - "cursor-hooks.test.js"
Cohesion: 0.13
Nodes (9): assert, fs, os, path, root, rootFwd, { spawnSync }, temp (+1 more)

### Community 22 - "HourlyForecast"
Cohesion: 0.17
Nodes (5): RainSeverity, HIGH_CONFIDENCE, STRONG, WARNING, HourlyForecast

### Community 23 - "Ponytail Behavior Integration Tests"
Cohesion: 0.07
Nodes (19): CHECKS, assert, test, assert, fs, path, REQUIRED_COMMAND_FILES, root (+11 more)

### Community 24 - "check-rule-copies.js"
Cohesion: 0.17
Nodes (9): agents, canonical, copies, fs, INVARIANTS, path, root, skill (+1 more)

### Community 25 - "Repository"
Cohesion: 0.35
Nodes (5): Repository, EventInfo, EventRow, RunResult, TrackedEvent

### Community 27 - "commands.test.js"
Cohesion: 0.18
Nodes (10): assert, commands, debtCopies, debtSamples, fs, path, piSource, root (+2 more)

### Community 29 - "LLM Benchmark Completeness Evaluation"
Cohesion: 0.15
Nodes (16): main(), parse_complete(), _rank_ok(), run(), one(), selftest(), selftest_offline(), submission() (+8 more)

### Community 30 - "AlertType"
Cohesion: 0.22
Nodes (7): AlertType, DRIZZLE, RAIN, STORM, StormSeverity, MODERATE, SEVERE

### Community 31 - "Ponytail Pi Extension Integration"
Cohesion: 0.08
Nodes (15): readDefaultMode, readQuietStartup, assert, fs, os, path, root, { spawnSync } (+7 more)

### Community 33 - "qoder-plugin.test.js"
Cohesion: 0.22
Nodes (6): assert, fs, path, root, SKILL_DIRS, test

### Community 35 - "cursor-hooks.js"
Cohesion: 0.24
Nodes (14): isShellSafe(), fs, hooksPath(), install(), isPonytailHook(), os, path, ponytailEntries() (+6 more)

### Community 36 - "ref_os"
Cohesion: 0.25
Nodes (5): getQoderDir(), fs, os, path, settingsPath

### Community 37 - "ponytail-subagent.js"
Cohesion: 0.40
Nodes (4): finish(), inject(), mode, vm

### Community 38 - "package.test.js"
Cohesion: 0.33
Nodes (5): assert, fs, path, root, test

### Community 39 - "graphify"
Cohesion: 0.50
Nodes (3): npx, graphify, @dreamtree-org/graphify

### Community 41 - "Ponytail Package Metadata Configuration"
Cohesion: 0.08
Nodes (25): author, name, url, bugs, url, description, exports, ./plugin (+17 more)

### Community 43 - "correctness.js"
Cohesion: 0.20
Nodes (8): CHECKS, correctnessTimeoutMs(), exec(), { execSync }, fs, os, path, python()

### Community 47 - "ref_fs"
Cohesion: 0.10
Nodes (16): fs, path, system, fs, path, system, assert, fs (+8 more)

### Community 49 - "Benchmark Answer Quality Judge"
Cohesion: 0.17
Nodes (14): _cells(), _fixed_diff(), _gate_ok(), judge_reply(), main(), _pair_call(), pairwise(), one() (+6 more)

### Community 51 - "Ponytail Python Plugin Module"
Cohesion: 0.18
Nodes (15): build_injected_context(), _config_dir(), _default_mode(), _fallback_instructions(), _filter_skill_body_for_mode(), _handle_mode_command(), _make_skill_command_handler(), handler() (+7 more)

### Community 52 - "publish-openclaw-skills.js"
Cohesion: 0.18
Nodes (7): fs, passthrough, path, root, skillsDir, slugs, { spawnSync }

### Community 54 - "GitHub Actions Publish Workflow"
Cohesion: 0.10
Nodes (20): jobs, publish, test, name, on, push, workflow_dispatch, permissions (+12 more)

### Community 60 - "Promptfoo Test Metric Configuration"
Cohesion: 0.11
Nodes (18): metric, type, value, max_tokens, temperature, defaultTest, assert, description (+10 more)

### Community 61 - "Promptfoo GPT Configuration"
Cohesion: 0.11
Nodes (18): metric, type, value, max_completion_tokens, max_tokens, temperature, defaultTest, assert (+10 more)

### Community 62 - "GitHub Actions CI Test Workflow"
Cohesion: 0.11
Nodes (18): jobs, test, name, on, pull_request, push, workflow_call, permissions (+10 more)

### Community 64 - "Promptfoo Default Configuration"
Cohesion: 0.11
Nodes (17): metric, type, value, max_tokens, temperature, defaultTest, assert, description (+9 more)

### Community 65 - "Promptfoo Gemini Configuration"
Cohesion: 0.11
Nodes (17): metric, type, value, maxOutputTokens, temperature, defaultTest, assert, description (+9 more)

### Community 71 - "PDF Fixtures and Comparison Script"
Cohesion: 0.27
Nodes (3): load(), main(), sign_p()

### Community 79 - "OpenClaw Skill Generator System"
Cohesion: 0.23
Nodes (11): DESCRIPTIONS, fs, NAMES, outPath(), path, render(), ROOT, sourceBody() (+3 more)

### Community 84 - "Gemini Extension Test Suite"
Cohesion: 0.18
Nodes (11): assert, fs, loadManifest(), path, read(), REUSED_COMMANDS, REUSED_SKILLS, root (+3 more)

### Community 85 - "Hermes Plugin Test Suite"
Cohesion: 0.18
Nodes (11): assert, commands, fs, os, path, python(), pythonExe(), root (+3 more)

### Community 89 - "Windows Hooks Integration Tests"
Cohesion: 0.18
Nodes (8): assert, fs, HOST_PLUGIN_MANIFESTS, os, path, root, { spawn, execFileSync }, test

### Community 91 - "opencode-plugin.test.js"
Cohesion: 0.17
Nodes (8): assert, fs, os, path, { pathToFileURL }, statePath, test, tmp

### Community 104 - "Marketplace Configuration"
Cohesion: 0.25
Nodes (7): description, name, owner, name, url, plugins, $schema

### Community 105 - "Plugin Manifest"
Cohesion: 0.25
Nodes (7): author, description, name, provides_commands, provides_hooks, provides_skills, version

### Community 106 - "Version Check Script"
Cohesion: 0.29
Nodes (7): distinct, fs, path, readVersion(), root, VERSION_FILES, versions

### Community 112 - "TypeScript Type Definitions"
Cohesion: 0.33
Nodes (5): Band, claude-code, PluginState, Tests, Tokens

### Community 113 - "Extension Package Config"
Cohesion: 0.33
Nodes (5): name, private, scripts, test, type

## Knowledge Gaps
- **15 isolated node(s):** `npx`, `@dreamtree-org/graphify`, `DRIZZLE`, `RAIN`, `STORM` (+10 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 614 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **24 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Repository` connect `Repository` to `Db`, `RepositoryTest`, `MainActivity`, `.bindSettings`, `WeatherMonitorWorker.kt`, `BootReceiver.kt`, `MainActivity.kt`, `HourlyForecast`, `.rainThreshold`?**
  _High betweenness centrality (0.020) - this node is a cross-community bridge._
- **Are the 23 inferred relationships involving `DetectionEngine` (e.g. with `.`consecutive qualifying hours merge into one event`()` and `.`custom threshold 30 percent`()`) actually correct?**
  _`DetectionEngine` has 23 INFERRED edges - model-reasoned connections that need verification._
- **What connects `npx`, `@dreamtree-org/graphify`, `DRIZZLE` to the rest of the system?**
  _15 weakly-connected nodes found - possible missing edges._
- **Should `Board UI Formatting Utilities` be split into smaller, more focused modules?**
  _Cohesion score 0.06191222570532915 - nodes in this community are weakly interconnected._
- **Why does `Db` connect `Db` to `RepositoryTest`, `MainActivity`, `WeatherMonitorWorker.kt`, `BootReceiver.kt`, `MainActivity.kt`, `Repository`?**
  _High betweenness centrality (0.011) - this node is a cross-community bridge._
- **Should `OpenMeteoClient` be split into smaller, more focused modules?**
  _Cohesion score 0.14919354838709678 - nodes in this community are weakly interconnected._
- **Why does `OpenMeteoClient` connect `OpenMeteoClient` to `OpenMeteoClient.kt`, `WeatherMonitorWorker.kt`, `MainActivity.kt`, `MainActivity`?**
  _High betweenness centrality (0.009) - this node is a cross-community bridge._