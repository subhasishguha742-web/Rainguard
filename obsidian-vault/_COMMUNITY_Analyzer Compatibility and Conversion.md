---
type: community
cohesion: 0.25
members: 9
---

# Analyzer Compatibility and Conversion

**Cohesion:** 0.25 - loosely connected
**Members:** 9 nodes

## Members
- [[dot-accepts()_22]] - code - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py
- [[dot-convert()_26]] - code - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py
- [[Any_43]] - code
- [[BinaryIO_34]] - code
- [[Convert the file using CU and return Markdown with YAML front matter.]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py
- [[Return True if the file type is in the configured set.]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py
- [[Return True when an analyzer modality can process a file modality.]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py
- [[_is_analyzer_compatible()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py
- [[to_llm_input()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/Analyzer_Compatibility_and_Conversion
SORT file.name ASC
```

## Connections to other communities
- 4 edges to [[_COMMUNITY__cu_converter.py]]
- 3 edges to [[_COMMUNITY_Content Understanding File Detection]]
- 2 edges to [[_COMMUNITY_Document Converter Stream Interface]]
- 1 edge to [[_COMMUNITY_MarkItDown Conversion Result Object]]
- 1 edge to [[_COMMUNITY_File Type Modality Mapping]]
- 1 edge to [[_COMMUNITY_Analyzer Modality Resolution Testing]]

## Top bridge nodes
- [[dot-convert()_26]] - degree 11, connects to 5 communities
- [[dot-accepts()_22]] - degree 6, connects to 3 communities
- [[_is_analyzer_compatible()]] - degree 3, connects to 1 community
- [[Any_43]] - degree 3, connects to 1 community
- [[to_llm_input()]] - degree 2, connects to 1 community