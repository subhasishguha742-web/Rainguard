---
type: community
cohesion: 0.36
members: 8
---

# File Type Modality Mapping

**Cohesion:** 0.36 - loosely connected
**Members:** 8 nodes

## Members
- [[dot-test_audio_types()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_document_types()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_image_types()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_video_types()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[Get the modality category for a file type.]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py
- [[Test file type → modality mapping.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[TestGetModality]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[_get_modality()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/File_Type_Modality_Mapping
SORT file.name ASC
```

## Connections to other communities
- 2 edges to [[_COMMUNITY_Content Understanding File Types]]
- 1 edge to [[_COMMUNITY_Azure Content Understanding Unit Tests]]
- 1 edge to [[_COMMUNITY_Analyzer Compatibility and Conversion]]
- 1 edge to [[_COMMUNITY__cu_converter.py]]

## Top bridge nodes
- [[_get_modality()]] - degree 8, connects to 3 communities
- [[TestGetModality]] - degree 7, connects to 2 communities