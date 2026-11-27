---
type: community
cohesion: 0.14
members: 20
---

# Content Understanding File Detection

**Cohesion:** 0.14 - loosely connected
**Members:** 20 nodes

## Members
- [[dot-test_canonical_mime_type()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_conflicting_extension_and_mimetype_in_convert()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_content_type_for()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_content_type_for_resolves_conflicts_to_file_type()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_detects_audio_alias_from_mime_without_extension()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_detects_audio_from_mime_without_extension()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_detects_video_alias_from_mime_without_extension()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_detects_video_from_mime_without_extension()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_file_type_restriction_applies_to_mime()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[Detect a supported CU file type from extension or MIME type.]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py
- [[End-to-end conflicting StreamInfo routes by extension and sends a content_type…]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Resolve the content type to send to the CU API. Uses the resolved ``file_type``…]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py
- [[Test extension and MIME based file type detection.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[TestDetectFileType]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[When extension and mimetype disagree, file_type wins.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[_canonical_mime_type()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py
- [[_clean_mime_type()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py
- [[_content_type_for()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py
- [[_detect_file_type()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py
- [[_detect_file_type_from_mime()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/Content_Understanding_File_Detection
SORT file.name ASC
```

## Connections to other communities
- 5 edges to [[_COMMUNITY__cu_converter.py]]
- 4 edges to [[_COMMUNITY_Content Understanding File Types]]
- 4 edges to [[_COMMUNITY_Analyzer Modality Routing Tests]]
- 3 edges to [[_COMMUNITY_Analyzer Compatibility and Conversion]]
- 1 edge to [[_COMMUNITY_Document Converter Stream Interface]]
- 1 edge to [[_COMMUNITY_Azure Content Understanding Unit Tests]]

## Top bridge nodes
- [[_detect_file_type()]] - degree 13, connects to 4 communities
- [[_content_type_for()]] - degree 7, connects to 3 communities
- [[TestDetectFileType]] - degree 12, connects to 2 communities
- [[_detect_file_type_from_mime()]] - degree 3, connects to 2 communities
- [[_canonical_mime_type()]] - degree 4, connects to 1 community