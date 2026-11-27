---
type: community
cohesion: 0.06
members: 53
---

# MarkItDown MCP Server Protocol

**Cohesion:** 0.06 - loosely connected
**Members:** 53 nodes

## Members
- [[dot-__aiter__()]] - code - markitdown/packages/markitdown-mcp/tests/test_http_transports.py
- [[dot-__init__()]] - code - markitdown/packages/markitdown-mcp/tests/test_http_transports.py
- [[A MarkItDown whose sole converter raises, to exercise the real…]] - rationale - markitdown/packages/markitdown-mcp/tests/test_tool_errors.py
- [[Convert a resource described by an http, https, file or data URI to markdown]] - rationale - markitdown/packages/markitdown-mcp/src/markitdown_mcp/__main__.py
- [[Diagnoses that only restate the client's own input are returned verbatim.]] - rationale - markitdown/packages/markitdown-mcp/tests/test_tool_errors.py
- [[Exercise the combined HTTP app without a listening socket or subprocess.]] - rationale - markitdown/packages/markitdown-mcp/tests/test_http_transports.py
- [[MCPServer]] - code
- [[Starlette]] - code
- [[The first non-ToolError in the __cause__ chain. Sanitized detail is withheld…]] - rationale - markitdown/packages/markitdown-mcp/tests/test_tool_errors.py
- [[_SSEBody]] - code - markitdown/packages/markitdown-mcp/tests/test_http_transports.py
- [[accepts()]] - code - markitdown/packages/markitdown-mcp/tests/test_tool_errors.py
- [[assert_conversion()]] - code - markitdown/packages/markitdown-mcp/tests/test_http_transports.py
- [[asyncio]] - concept
- [[call_convert()]] - code - markitdown/packages/markitdown-mcp/tests/test_tool_errors.py
- [[call_tool()]] - code - markitdown/packages/markitdown-mcp/tests/test_tool_errors.py
- [[check_plugins_enabled()]] - code - markitdown/packages/markitdown-mcp/src/markitdown_mcp/__main__.py
- [[collections_abc]] - concept
- [[contextlib]] - concept
- [[convert()_1]] - code - markitdown/packages/markitdown-mcp/tests/test_tool_errors.py
- [[convert_to_markdown()]] - code - markitdown/packages/markitdown-mcp/src/markitdown_mcp/__main__.py
- [[crashing_markitdown()]] - code - markitdown/packages/markitdown-mcp/tests/test_tool_errors.py
- [[create_starlette_app()]] - code - markitdown/packages/markitdown-mcp/src/markitdown_mcp/__main__.py
- [[errno]] - concept
- [[exercise()]] - code - markitdown/packages/markitdown-mcp/tests/test_http_transports.py
- [[exercise()_1]] - code - markitdown/packages/markitdown-mcp/tests/test_http_transports.py
- [[httpx2]] - concept
- [[lifespan()]] - code - markitdown/packages/markitdown-mcp/src/markitdown_mcp/__main__.py
- [[logging]] - concept
- [[main()]] - code - markitdown/packages/markitdown-mcp/src/markitdown_mcp/__main__.py
- [[markitdown_mcp__about__.py]] - code - markitdown/packages/markitdown-mcp/src/markitdown_mcp/__about__.py
- [[markitdown_mcp__init__.py]] - code - markitdown/packages/markitdown-mcp/src/markitdown_mcp/__init__.py
- [[markitdown_mcp__main__.py]] - code - markitdown/packages/markitdown-mcp/src/markitdown_mcp/__main__.py
- [[mcp_server_mcpserver]] - concept
- [[mcp_server_mcpserver_exceptions]] - concept
- [[original_cause()]] - code - markitdown/packages/markitdown-mcp/tests/test_tool_errors.py
- [[parametrize]] - code
- [[requests]] - concept
- [[requests_exceptions]] - concept
- [[sse_connection()]] - code - markitdown/packages/markitdown-mcp/tests/test_http_transports.py
- [[starlette_applications]] - concept
- [[test_client_input_failures_reach_the_sdk()]] - code - markitdown/packages/markitdown-mcp/tests/test_tool_errors.py
- [[test_http_status_is_returned_without_transport_details()]] - code - markitdown/packages/markitdown-mcp/tests/test_tool_errors.py
- [[test_http_transports.py]] - code - markitdown/packages/markitdown-mcp/tests/test_http_transports.py
- [[test_local_read_failure_reports_errno_without_the_path()]] - code - markitdown/packages/markitdown-mcp/tests/test_tool_errors.py
- [[test_network_failure_details_remain_private()]] - code - markitdown/packages/markitdown-mcp/tests/test_tool_errors.py
- [[test_sse_session_uses_preserved_message_route()]] - code - markitdown/packages/markitdown-mcp/tests/test_http_transports.py
- [[test_streamable_http_initializes_with_app_lifespan()]] - code - markitdown/packages/markitdown-mcp/tests/test_http_transports.py
- [[test_tool_errors.py]] - code - markitdown/packages/markitdown-mcp/tests/test_tool_errors.py
- [[test_unexpected_failure_details_remain_private()]] - code - markitdown/packages/markitdown-mcp/tests/test_tool_errors.py
- [[test_wrapped_converter_crash_remains_private_over_http()]] - code - markitdown/packages/markitdown-mcp/tests/test_tool_errors.py
- [[test_wrapped_converter_crash_retains_the_cause()]] - code - markitdown/packages/markitdown-mcp/tests/test_tool_errors.py
- [[tool]] - code
- [[uvicorn]] - concept

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/MarkItDown_MCP_Server_Protocol
SORT file.name ASC
```

## Connections to other communities
- 4 edges to [[_COMMUNITY_MarkItDown CLI Output Testing]]
- 2 edges to [[_COMMUNITY_LLM Benchmark Completeness Evaluation]]
- 1 edge to [[_COMMUNITY_ExifTool Image Metadata Extraction]]
- 1 edge to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 1 edge to [[_COMMUNITY_DOCX OCR Converter Testing]]
- 1 edge to [[_COMMUNITY_PDF Fixtures and Comparison Script]]
- 1 edge to [[_COMMUNITY_main]]
- 1 edge to [[_COMMUNITY_Document Converter Stream Interface]]
- 1 edge to [[_COMMUNITY_ZIP File Document Extractor]]
- 1 edge to [[_COMMUNITY_Converter Infrastructure Miscellaneous Tests]]

## Top bridge nodes
- [[test_tool_errors.py]] - degree 21, connects to 4 communities
- [[markitdown_mcp__main__.py]] - degree 15, connects to 2 communities
- [[test_http_transports.py]] - degree 12, connects to 2 communities
- [[requests]] - degree 4, connects to 2 communities
- [[convert_to_markdown()]] - degree 5, connects to 1 community