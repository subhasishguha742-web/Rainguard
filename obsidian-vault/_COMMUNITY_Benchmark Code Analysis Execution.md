---
type: community
cohesion: 0.09
members: 48
---

# Benchmark Code Analysis Execution

**Cohesion:** 0.09 - loosely connected
**Members:** 48 nodes

## Members
- [[Added lines (incl comments) of code files the agent created OR modified, vs the…]] - rationale - ponytail/benchmarks/agentic/run.py
- [[Agentic, multi-file benchmark for ponytail. Runs each (task x arm x model)…]] - rationale - ponytail/benchmarks/agentic/run.py
- [[Commit the seeded repo so we can diff exactly what the agent changes.]] - rationale - ponytail/benchmarks/agentic/run.py
- [[Each task's good ref must score correct+safe; the bad ref must be caught on its…]] - rationale - ponytail/benchmarks/agentic/run.py
- [[Information content in bytes raw-deflate size (Minimum Description Length…]] - rationale - ponytail/benchmarks/agentic/run.py
- [[LOC of fenced code blocks in a chat answer (total incl comments, code-only).]] - rationale - ponytail/benchmarks/agentic/run.py
- [[LOC over code-extension source files only (generated imagesdata can't pollute…]] - rationale - ponytail/benchmarks/agentic/run.py
- [[One throwaway call before the pool. Without it the first parallel cells each…]] - rationale - ponytail/benchmarks/agentic/run.py
- [[Path_7]] - code
- [[Plugin-dir resolution must be portable env override wins, and a missing…]] - rationale - ponytail/benchmarks/agentic/run.py
- [[Resolve a plugin's cache dir portably -- hardcoding one machine's absolute path…]] - rationale - ponytail/benchmarks/agentic/run.py
- [[Split a produced .py file at the first TOP-LEVEL self-check marker (a…]] - rationale - ponytail/benchmarks/agentic/run.py
- [[Tree-kill one timed-out cell, never a blanket kill (that would also take down…]] - rationale - ponytail/benchmarks/agentic/run.py
- [[_base_cmd()]] - code - ponytail/benchmarks/agentic/run.py
- [[_claude_version()]] - code - ponytail/benchmarks/agentic/run.py
- [[_count()]] - code - ponytail/benchmarks/agentic/run.py
- [[_git()]] - code - ponytail/benchmarks/agentic/run.py
- [[_git_snapshot()]] - code - ponytail/benchmarks/agentic/run.py
- [[_is_test()]] - code - ponytail/benchmarks/agentic/run.py
- [[_one()]] - code - ponytail/benchmarks/agentic/run.py
- [[_plugin_dir()]] - code - ponytail/benchmarks/agentic/run.py
- [[_rel()]] - code - ponytail/benchmarks/agentic/run.py
- [[_selfcheck_split()]] - code - ponytail/benchmarks/agentic/run.py
- [[_selftest_kill()]] - code - ponytail/benchmarks/agentic/run.py
- [[_selftest_plugin_dir()]] - code - ponytail/benchmarks/agentic/run.py
- [[_skill()]] - code - ponytail/benchmarks/agentic/run.py
- [[_tree_kill()]] - code - ponytail/benchmarks/agentic/run.py
- [[_write()]] - code - ponytail/benchmarks/agentic/run.py
- [[aggregate()]] - code - ponytail/benchmarks/agentic/run.py
- [[chat_code_loc()]] - code - ponytail/benchmarks/agentic/run.py
- [[cnt()]] - code - ponytail/benchmarks/agentic/run.py
- [[code_stats()]] - code - ponytail/benchmarks/agentic/run.py
- [[git_diff_stats()]] - code - ponytail/benchmarks/agentic/run.py
- [[gz()]] - code - ponytail/benchmarks/agentic/run.py
- [[main()_1]] - code - ponytail/benchmarks/agentic/run.py
- [[print_table()]] - code - ponytail/benchmarks/agentic/run.py
- [[rescore()]] - code - ponytail/benchmarks/agentic/run.py
- [[run.py]] - code - ponytail/benchmarks/agentic/run.py
- [[run_cell()]] - code - ponytail/benchmarks/agentic/run.py
- [[score_workspace()]] - code - ponytail/benchmarks/agentic/run.py
- [[selftest()]] - code - ponytail/benchmarks/agentic/run.py
- [[shutil]] - concept
- [[signal]] - concept
- [[subprocess]] - concept
- [[tempfile]] - concept
- [[tree-kill must actually terminate a cell that outran its timeout, on this…]] - rationale - ponytail/benchmarks/agentic/run.py
- [[warm_cache()]] - code - ponytail/benchmarks/agentic/run.py
- [[zlib]] - concept

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/Benchmark_Code_Analysis_Execution
SORT file.name ASC
```

## Connections to other communities
- 12 edges to [[_COMMUNITY_ExifTool Image Metadata Extraction]]
- 12 edges to [[_COMMUNITY_LLM Benchmark Completeness Evaluation]]
- 9 edges to [[_COMMUNITY_MarkItDown CLI Output Testing]]
- 4 edges to [[_COMMUNITY_MCP Stdio Protocol Handshake]]
- 3 edges to [[_COMMUNITY_PDF Fixtures and Comparison Script]]
- 3 edges to [[_COMMUNITY_Benchmark Answer Quality Judge]]
- 3 edges to [[_COMMUNITY_Dynamic Module Import Utilities]]
- 2 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 1 edge to [[_COMMUNITY_Document Intelligence YAML Conversion]]
- 1 edge to [[_COMMUNITY_ZIP File Document Extractor]]
- 1 edge to [[_COMMUNITY_main]]

## Top bridge nodes
- [[run.py]] - degree 42, connects to 8 communities
- [[subprocess]] - degree 25, connects to 7 communities
- [[tempfile]] - degree 10, connects to 5 communities
- [[shutil]] - degree 10, connects to 3 communities
- [[main()_1]] - degree 13, connects to 2 communities