---
type: community
cohesion: 0.43
members: 8
---

# Document Conversion Tests

**Cohesion:** 0.43 - moderately connected
**Members:** 8 nodes

## Members
- [[dot-_run_convert()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_empty_result()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_jpeg_returns_markdown()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_mp4_returns_markdown()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_pdf_returns_markdown()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_wav_returns_markdown()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[Mock the Azure call while formatting real SDK result objects.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[TestConvert]] - code - markitdown/packages/markitdown/tests/test_cu.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/Document_Conversion_Tests
SORT file.name ASC
```

## Connections to other communities
- 1 edge to [[_COMMUNITY_Azure Content Understanding Unit Tests]]
- 1 edge to [[_COMMUNITY_Analyzer Modality Routing Tests]]

## Top bridge nodes
- [[TestConvert]] - degree 8, connects to 1 community
- [[dot-_run_convert()]] - degree 7, connects to 1 community