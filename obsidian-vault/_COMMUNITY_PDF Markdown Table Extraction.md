---
type: community
cohesion: 0.10
members: 21
---

# PDF Markdown Table Extraction

**Cohesion:** 0.10 - loosely connected
**Members:** 21 nodes

## Members
- [[dot-markitdown()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_all_pdfs_table_rows_consistent()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_borderless_table_data_integrity()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_borderless_table_structure()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_medical_scan_full_output()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_merge_partial_numbering_with_empty_lines_between()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_multipage_invoice_table_structure()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[dot-test_receipt_has_no_tables()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[A scanned PDF without OCR produces empty output and no Markdown tables.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Create MarkItDown instance.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Extract all markdown tables from text content. Returns a list of tables, where…]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Merge across blank lines while preserving surrounding text and paragraphs.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test that all PDF tables have rows with pipe-separated content. Note With gap-…]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test that borderless table PDF has pipe-separated structure.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test that borderless table extraction preserves data integrity.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test that extracted tables have consistent structure across all PDF types.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test that multipage invoice PDF has pipe-separated format.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[Test that receipt PDF doesn't incorrectly extract tables from formatted text.]] - rationale - markitdown/packages/markitdown/tests/test_pdf.py
- [[TestPdfTableStructureConsistency]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[extract_markdown_tables()]] - code - markitdown/packages/markitdown/tests/test_pdf.py
- [[parametrize_17]] - code

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/PDF_Markdown_Table_Extraction
SORT file.name ASC
```

## Connections to other communities
- 2 edges to [[_COMMUNITY_test_pdf.py]]
- 1 edge to [[_COMMUNITY_PDF Full Output Comparison Tests]]
- 1 edge to [[_COMMUNITY_MasterFormat Partial Numbering Tests]]
- 1 edge to [[_COMMUNITY_pdf_activity]]
- 1 edge to [[_COMMUNITY_PDF Table Extraction Tests]]
- 1 edge to [[_COMMUNITY_PDF Document Converter Logic]]

## Top bridge nodes
- [[extract_markdown_tables()]] - degree 7, connects to 2 communities
- [[dot-test_merge_partial_numbering_with_empty_lines_between()]] - degree 4, connects to 2 communities
- [[TestPdfTableStructureConsistency]] - degree 8, connects to 1 community
- [[dot-test_medical_scan_full_output()]] - degree 3, connects to 1 community
- [[dot-markitdown()]] - degree 3, connects to 1 community