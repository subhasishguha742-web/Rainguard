# Agent Instructions for RainGuard

## Post-Compaction Behavior (MUST FOLLOW)

**CRITICAL**: After any context compaction, the summary may list "Pending Tasks", "Current Work", or "Next Steps" from the previous session. These are NOT requests for the new session. Only act on what the user explicitly asks in the current message. Never auto-continue "pending tasks" from a summary.

## Knowledge Graph & Vault (Graphify + Obsidian)

This project uses **Graphify** for code intelligence and **Obsidian** for a searchable knowledge vault. Both are auto-updated.

### Files
- **Graph**: `graphify-out/graph.json` (2,930 nodes, 6,137 edges, 149 communities)
- **Report**: `graphify-out/GRAPH_REPORT.md`
- **Visualization**: `graphify-out/graph.html`
- **Vault**: `obsidian-vault/` (3,065 notes + `graph.canvas`)

### Auto-Update Triggers
1. **Agent-completion**: After every agent task that changes code, run `./scripts/update-graphify.sh` (or `.\scripts\Update-Graphify.ps1`)
2. **Manual**: Run `./scripts/update-graphify.sh` anytime
3. **Git hooks**: Post-commit, post-checkout, post-merge, post-rewrite (installed via `graphify hook install`)

### Agent Operating Rules

**On every prompt:**
1. **Consult graph first**: Run `graphify query "<question>"` before any grep/read for codebase questions
2. **Read vault for context**: Open relevant `.md` files in `obsidian-vault/` for architectural knowledge
3. **Use path/explain**: `graphify path "A" "B"` for relationships, `graphify explain "X"` for concepts
4. **Read source only when**: change is sensitive/critical, or vault is insufficient/stale

**After any code change:**
1. Run `graphify update . --force` (AST-only, fast, no API cost)
2. If community structure changed: `graphify cluster-only .`
3. Export vault: `graphify export obsidian . --dir ./obsidian-vault`
4. **Verify**: Check the updated artifacts reflect the change

### Quick Commands
```bash
# Query the graph
graphify query "How does detection engine work?"

# Find path between components
graphify path "WeatherMonitorWorker" "DetectionEngine"

# Explain a concept
graphify explain "DetectionEngine"

# Read a report section
graphify section "GRAPH_REPORT.md#DetectionEngine"

# Update after changes
./scripts/update-graphify.sh
```

### Verification Checklist
- [ ] Graph exists at `graphify-out/graph.json`
- [ ] Vault exists at `obsidian-vault/`
- [ ] `graphify query "RainGuard"` returns project nodes
- [ ] `./scripts/update-graphify.sh` runs without errors
- [ ] Git hooks installed (check `.git/hooks/post-commit`)
- [ ] CLAUDE.md has graphify section

### Current Status (2026-11-27)
- **Graphify**: 0.9.119 installed at `/c/Users/USER/AppData/Local/Programs/Python/Python312/Scripts/graphify`
- **Obsidian**: 1.15.1 installed at `/c/Users/USER/AppData/Local/Programs/Obsidian/Obsidian.exe`
- **Graph**: 2,930 nodes, 6,137 edges, 149 communities
- **Vault**: 3,065 notes in `obsidian-vault/`
- **Git hooks**: Installed (post-commit, post-checkout, post-merge, post-rewrite)

### Opening the Vault in Obsidian
1. Open Obsidian
2. Click "Open folder as vault"
3. Select `c:\Users\USER\OneDrive\Desktop\claude\RainGuard\obsidian-vault`
4. Open `graph.canvas` for visual graph view