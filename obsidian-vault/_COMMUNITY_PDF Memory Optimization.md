---
type: community
cohesion: 0.39
members: 8
---

# PDF Memory Optimization

**Cohesion:** 0.39 - loosely connected
**Members:** 8 nodes

## Members
- [[dot-test_mixed_pdf_uses_form_extraction_per_page()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_only_one_pdfplumber_open_call()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_page_close_called_on_every_page()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_plain_text_pdf_falls_back_to_pdfminer()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_plain_text_pdf_still_closes_all_pages()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[Exercise page cleanup and fallback using copied, real PDF packages.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[TestPdfMemoryOptimization]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[_convert_cleanup_fixture()]] - code - markitdown/packages/markitdown/tests/test_pdf.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/PDF_Memory_Optimization
SORT file.name ASC
```

## Connections to other communities
- 2 edges to [[_COMMUNITY_test_pdf.py]]
- 1 edge to [[_COMMUNITY_PDF Page Cleanup Tests]]

## Top bridge nodes
- [[TestPdfMemoryOptimization]] - degree 8, connects to 2 communities
- [[_convert_cleanup_fixture()]] - degree 6, connects to 1 community