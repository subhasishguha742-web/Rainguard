---
type: community
cohesion: 0.08
members: 35
---

# Analyzer Modality Routing Tests

**Cohesion:** 0.08 - loosely connected
**Members:** 35 nodes

## Members
- [[dot-test_accepts_supported_extensions()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_accepts_supported_mimetypes()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_document_analyzer_routes_image_to_custom()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_document_analyzer_routes_mp3_to_prebuilt()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_document_analyzer_routes_mp4_to_prebuilt()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_document_analyzer_routes_pdf_to_custom()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_extension_only_input_uses_file_type_content_type()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_image_analyzer_routes_jpeg_to_custom()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_image_analyzer_routes_pdf_to_document_prebuilt()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_mime_alias_input_uses_canonical_content_type()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_mime_only_input_uses_auto_routing()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_no_analyzer_id_routes_image_to_document_search()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_no_analyzer_id_uses_auto_routing()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_rejects_unsupported_extensions()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_rejects_unsupported_mimetypes()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[Alias MIME types should be sent to CU as canonical content types.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Create a converter bypassing __init__ (no SDK deps needed).]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Default image routing should still use prebuilt-documentSearch.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Document-based analyzer should auto-route MP3 to prebuilt-audioSearch.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Document-based analyzer should auto-route MP4 to prebuilt-videoSearch.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Document-based analyzer should be used for PDF.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Document-based analyzers should still handle image documents.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Extension-only inputs should send CU a matching content type.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Image-based analyzers should be used for image files.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Image-based analyzers should not claim non-image document files.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[MIME-only streams should route to the matching modality analyzer.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Test accepts() for MIME type matching.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Test accepts() for supported and unsupported file extensions.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Test modality-aware analyzer routing.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[TestAcceptsExtension]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[TestAcceptsMime]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[TestSmartRouting]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[Without analyzer_id, PDF should auto-route to prebuilt-documentSearch.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[_make_converter()_1]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[parametrize_8]] - code

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/Analyzer_Modality_Routing_Tests
SORT file.name ASC
```

## Connections to other communities
- 4 edges to [[_COMMUNITY_Azure Content Understanding Unit Tests]]
- 4 edges to [[_COMMUNITY_Content Understanding File Detection]]
- 2 edges to [[_COMMUNITY_Content Understanding File Types]]
- 1 edge to [[_COMMUNITY__cu_converter.py]]
- 1 edge to [[_COMMUNITY_Document Conversion Tests]]

## Top bridge nodes
- [[_make_converter()_1]] - degree 22, connects to 5 communities
- [[TestSmartRouting]] - degree 13, connects to 1 community
- [[parametrize_8]] - degree 8, connects to 1 community
- [[TestAcceptsExtension]] - degree 4, connects to 1 community
- [[TestAcceptsMime]] - degree 4, connects to 1 community