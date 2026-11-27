---
type: community
cohesion: 0.13
members: 22
---

# URI and Data Stream Testing

**Cohesion:** 0.13 - loosely connected
**Members:** 22 nodes

## Members
- [[Test API functionality when keep_data_uris is enabled]] - rationale - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[Test the ability to guess stream info.]] - rationale - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[Test the conversion of a data URI.]] - rationale - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[Test the conversion of a file URI.]] - rationale - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[Test the conversion of a local file.]] - rationale - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[Test the conversion of a stream with full stream info.]] - rationale - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[Test the conversion of a stream with no stream info.]] - rationale - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[Test the conversion of a stream with no stream info._1]] - rationale - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[Test the conversion of an HTTP or HTTPS URI.]] - rationale - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[parametrize_18]] - code
- [[skipif_3]] - code
- [[test_convert_data_uri()]] - code - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[test_convert_file_uri()]] - code - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[test_convert_http_uri()]] - code - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[test_convert_keep_data_uris()]] - code - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[test_convert_local()]] - code - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[test_convert_stream_keep_data_uris()]] - code - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[test_convert_stream_with_hints()]] - code - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[test_convert_stream_without_hints()]] - code - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[test_guess_stream_info()]] - code - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[test_module_vectors.py]] - code - markitdown/packages/markitdown/tests/test_module_vectors.py
- [[time]] - concept

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/URI_and_Data_Stream_Testing
SORT file.name ASC
```

## Connections to other communities
- 4 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 3 edges to [[_COMMUNITY_MarkItDown CLI Output Testing]]
- 2 edges to [[_COMMUNITY_LLM Benchmark Completeness Evaluation]]
- 2 edges to [[_COMMUNITY_MCP Stdio Protocol Handshake]]
- 1 edge to [[_COMMUNITY_DOCX OCR Converter Testing]]
- 1 edge to [[_COMMUNITY_PDF Fixtures and Comparison Script]]

## Top bridge nodes
- [[test_module_vectors.py]] - degree 15, connects to 4 communities
- [[time]] - degree 9, connects to 4 communities
- [[test_convert_data_uri()]] - degree 4, connects to 1 community