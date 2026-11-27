#!/usr/bin/env pwsh
# Auto-update script for Graphify and Obsidian vault (PowerShell version)
# Run after code changes to keep knowledge artifacts current

$ErrorActionPreference = "Stop"

$ProjectRoot = Split-Path -Parent $MyInvocation.MyCommand.Definition
$ProjectRoot = Split-Path -Parent $ProjectRoot
Set-Location $ProjectRoot

Write-Host "=== Graphify Auto-Update ==="
Write-Host "Project: $ProjectRoot"
Get-Date

# Update graph (AST only, no LLM calls)
Write-Host "Updating Graphify graph..."
graphify update . --force

# Re-cluster and re-label if needed (uses claude CLI if no API key)
Write-Host "Re-clustering communities..."
graphify cluster-only .

# Export updated Obsidian vault
Write-Host "Exporting Obsidian vault..."
graphify export obsidian . --dir ./obsidian-vault

Write-Host "=== Update Complete ==="
Get-Date