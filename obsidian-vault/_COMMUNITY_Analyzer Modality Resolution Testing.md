---
type: community
cohesion: 0.18
members: 16
---

# Analyzer Modality Resolution Testing

**Cohesion:** 0.18 - loosely connected
**Members:** 16 nodes

## Members
- [[dot-test_custom_analyzer_calls_get_analyzer()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_custom_analyzer_no_base_defaults_to_document()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_get_analyzer_failure_raises_value_error()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_known_audio_prebuilts()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_known_document_prebuilts()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_known_image_prebuilts()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_known_video_prebuilts()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_unknown_prebuilt_falls_back_to_get_analyzer()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[Analyzer with no base_analyzer_id defaults to document.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Custom analyzers should call get_analyzer() to resolve modality.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Failed get_analyzer() should raise ValueError.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Resolve analyzer modality from cache or via get_analyzer() fallback. For known…]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py
- [[Test modality resolution from analyzer IDs.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[TestResolveAnalyzerModality]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[Unknown prebuilt- names should call get_analyzer() for resolution.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[_resolve_analyzer_modality()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_cu_converter.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/Analyzer_Modality_Resolution_Testing
SORT file.name ASC
```

## Connections to other communities
- 2 edges to [[_COMMUNITY__cu_converter.py]]
- 1 edge to [[_COMMUNITY_Azure Content Understanding Unit Tests]]
- 1 edge to [[_COMMUNITY_Analyzer Compatibility and Conversion]]

## Top bridge nodes
- [[_resolve_analyzer_modality()]] - degree 12, connects to 2 communities
- [[TestResolveAnalyzerModality]] - degree 10, connects to 1 community