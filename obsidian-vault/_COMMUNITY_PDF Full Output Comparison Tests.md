---
type: community
cohesion: 0.17
members: 12
---

# PDF Full Output Comparison Tests

**Cohesion:** 0.17 - loosely connected
**Members:** 12 nodes

## Members
- [[dot-test_academic_paper_full_output()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_movie_theater_full_output()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_receipt_full_output()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_repair_multipage_full_output()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_sparse_borderless_table_full_output()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test complete output for RECEIPT retail purchase PDF.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test complete output for REPAIR multipage invoice PDF.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test complete output for SPARSE borderless table PDF.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test complete output for academic paper PDF.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test complete output for movie theater booking PDF.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test that PDF extraction produces expected complete outputs.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[TestPdfFullOutputComparison]] - code - markitdown/packages/markitdown/tests/test_pdf.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/PDF_Full_Output_Comparison_Tests
SORT file.name ASC
```

## Connections to other communities
- 1 edge to [[_COMMUNITY_test_pdf.py]]
- 1 edge to [[_COMMUNITY_pdf_activity]]
- 1 edge to [[_COMMUNITY_PDF Markdown Table Extraction]]

## Top bridge nodes
- [[TestPdfFullOutputComparison]] - degree 9, connects to 3 communities