#!/bin/bash
# Auto-update script for Graphify and Obsidian vault
# Run after code changes to keep knowledge artifacts current

set -e

PROJECT_ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$PROJECT_ROOT"

echo "=== Graphify Auto-Update ==="
echo "Project: $PROJECT_ROOT"
date

# Update graph (AST only, no LLM calls)
echo "Updating Graphify graph..."
graphify update . --force

# Re-cluster and re-label if needed (uses claude CLI if no API key)
echo "Re-clustering communities..."
graphify cluster-only .

# Export updated Obsidian vault
echo "Exporting Obsidian vault..."
graphify export obsidian . --dir ./obsidian-vault

echo "=== Update Complete ==="
date