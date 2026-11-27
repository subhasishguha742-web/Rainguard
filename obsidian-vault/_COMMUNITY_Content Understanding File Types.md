---
type: community
cohesion: 0.24
members: 10
---

# Content Understanding File Types

**Cohesion:** 0.24 - loosely connected
**Members:** 10 nodes

## Members
- [[dot-test_m4v_value_matches_cli_input()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_restricted_to_audio()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_restricted_to_pdf_only()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_webm_value_matches_cli_input()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[ContentUnderstandingFileType]] - code - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py
- [[Enum_1]] - code
- [[Supported file types for Content Understanding conversion.]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py
- [[Test that cu_file_types restricts which formats are accepted.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[TestAcceptsFileTypeRestriction]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[str_1]] - code

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/Content_Understanding_File_Types
SORT file.name ASC
```

## Connections to other communities
- 4 edges to [[_COMMUNITY_Content Understanding File Detection]]
- 3 edges to [[_COMMUNITY_main]]
- 3 edges to [[_COMMUNITY__cu_converter.py]]
- 2 edges to [[_COMMUNITY_File Type Modality Mapping]]
- 2 edges to [[_COMMUNITY_Analyzer Modality Routing Tests]]
- 1 edge to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 1 edge to [[_COMMUNITY_Azure Content Understanding Unit Tests]]

## Top bridge nodes
- [[ContentUnderstandingFileType]] - degree 18, connects to 5 communities
- [[TestAcceptsFileTypeRestriction]] - degree 7, connects to 1 community
- [[Enum_1]] - degree 2, connects to 1 community
- [[dot-test_restricted_to_audio()]] - degree 2, connects to 1 community
- [[dot-test_restricted_to_pdf_only()]] - degree 2, connects to 1 community