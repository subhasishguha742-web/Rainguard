---
type: community
cohesion: 0.14
members: 18
---

# PDF Table Extraction Tests

**Cohesion:** 0.14 - loosely connected
**Members:** 18 nodes

## Members
- [[dot-test_academic_pdf_extraction()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_borderless_table_correct_position()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_borderless_table_extraction()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_borderless_table_no_duplication()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_movie_theater_booking_pdf_extraction()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_multipage_invoice_extraction()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_receipt_pdf_extraction()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[Each SKU reference appears once, without missing or duplicated content.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test PDF table extraction with various PDF types.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test extraction of academic paper PDF (scientific document). Expected output…]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test extraction of borderless tables from SPARSE inventory PDF. Expected output…]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test extraction of movie theater booking PDF with complex tables. Expected…]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test extraction of multipage invoice PDF with form-style layout. Expected…]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test extraction of receipt PDF (no tables, formatted text). Expected output…]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test that tables appear in correct positions relative to text.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[TestPdfTableExtraction]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[Validate presence or absence of specific strings._1]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[validate_strings()_1]] - code - markitdown/packages/markitdown/tests/test_pdf.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/PDF_Table_Extraction_Tests
SORT file.name ASC
```

## Connections to other communities
- 2 edges to [[_COMMUNITY_test_pdf.py]]
- 1 edge to [[_COMMUNITY_pdf_activity]]
- 1 edge to [[_COMMUNITY_PDF Markdown Table Extraction]]

## Top bridge nodes
- [[TestPdfTableExtraction]] - degree 10, connects to 2 communities
- [[validate_strings()_1]] - degree 7, connects to 1 community
- [[dot-test_academic_pdf_extraction()]] - degree 4, connects to 1 community