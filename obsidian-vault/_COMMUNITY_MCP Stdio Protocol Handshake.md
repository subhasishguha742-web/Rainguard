---
type: community
cohesion: 0.17
members: 16
---

# MCP Stdio Protocol Handshake

**Cohesion:** 0.17 - loosely connected
**Members:** 16 nodes

## Members
- [[A client opening with `initialize` gets the pre-2026 protocol.]] - rationale - markitdown/packages/markitdown-mcp/tests/test_stdio_protocols.py
- [[A client opening with `serverdiscover` gets the 2026-07-28 protocol.]] - rationale - markitdown/packages/markitdown-mcp/tests/test_stdio_protocols.py
- [[An unrecognized method is answered, and the session stays usable.]] - rationale - markitdown/packages/markitdown-mcp/tests/test_stdio_protocols.py
- [[Drive the stdio server through both MCP handshake eras. The server must answer…]] - rationale - markitdown/packages/markitdown-mcp/tests/test_stdio_protocols.py
- [[Expected failures retain their diagnosis and leave the session usable.]] - rationale - markitdown/packages/markitdown-mcp/tests/test_stdio_protocols.py
- [[Feed newline-delimited requests to the stdio server, return the responses.…]] - rationale - markitdown/packages/markitdown-mcp/tests/test_stdio_protocols.py
- [[fixture_3]] - code
- [[fixture_uri()]] - code - markitdown/packages/markitdown-mcp/tests/test_stdio_protocols.py
- [[parametrize_9]] - code
- [[run_server()]] - code - markitdown/packages/markitdown-mcp/tests/test_stdio_protocols.py
- [[test_conversion_errors_are_reported()]] - code - markitdown/packages/markitdown-mcp/tests/test_stdio_protocols.py
- [[test_legacy_initialize_handshake()]] - code - markitdown/packages/markitdown-mcp/tests/test_stdio_protocols.py
- [[test_modern_discover_handshake()]] - code - markitdown/packages/markitdown-mcp/tests/test_stdio_protocols.py
- [[test_stdio_protocols.py]] - code - markitdown/packages/markitdown-mcp/tests/test_stdio_protocols.py
- [[test_unknown_method_does_not_kill_the_server()]] - code - markitdown/packages/markitdown-mcp/tests/test_stdio_protocols.py
- [[threading]] - concept

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/MCP_Stdio_Protocol_Handshake
SORT file.name ASC
```

## Connections to other communities
- 4 edges to [[_COMMUNITY_Benchmark Code Analysis Execution]]
- 2 edges to [[_COMMUNITY_ExifTool Image Metadata Extraction]]
- 2 edges to [[_COMMUNITY_URI and Data Stream Testing]]
- 1 edge to [[_COMMUNITY_MarkItDown CLI Output Testing]]
- 1 edge to [[_COMMUNITY_LLM Benchmark Completeness Evaluation]]
- 1 edge to [[_COMMUNITY_DOCX OCR Converter Testing]]
- 1 edge to [[_COMMUNITY_PDF Fixtures and Comparison Script]]

## Top bridge nodes
- [[test_stdio_protocols.py]] - degree 16, connects to 7 communities
- [[run_server()]] - degree 10, connects to 3 communities
- [[fixture_uri()]] - degree 3, connects to 1 community