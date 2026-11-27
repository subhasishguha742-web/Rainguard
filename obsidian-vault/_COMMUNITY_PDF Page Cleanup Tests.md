---
type: community
cohesion: 0.29
members: 7
---

# PDF Page Cleanup Tests

**Cohesion:** 0.29 - loosely connected
**Members:** 7 nodes

## Members
- [[dot-test_real_pdf_page_cleanup()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[Close each real page before the next page or document cleanup begins.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[skipif]] - code
- [[test_markitdown_remote()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[tracking_extract_words()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[tracking_page_close()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[tracking_pdf_close()]] - code - markitdown/packages/markitdown/tests/test_pdf.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/PDF_Page_Cleanup_Tests
SORT file.name ASC
```

## Connections to other communities
- 1 edge to [[_COMMUNITY_PDF Memory Optimization]]
- 1 edge to [[_COMMUNITY_test_pdf.py]]

## Top bridge nodes
- [[dot-test_real_pdf_page_cleanup()]] - degree 6, connects to 1 community
- [[test_markitdown_remote()]] - degree 2, connects to 1 community