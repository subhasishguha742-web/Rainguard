---
type: community
cohesion: 0.19
members: 13
---

# PDF Document Converter Logic

**Cohesion:** 0.19 - loosely connected
**Members:** 13 nodes

## Members
- [[dot-accepts()_18]] - code - markitdown/packages/markitdown/src/markitdown/converters/_pdf_converter.py
- [[dot-convert()_22]] - code - markitdown/packages/markitdown/src/markitdown/converters/_pdf_converter.py
- [[Any_37]] - code
- [[BinaryIO_29]] - code
- [[Converts PDFs to Markdown. Supports extracting tables into aligned Markdown…]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_pdf_converter.py
- [[Extract form-style content from a PDF page by analyzing word positions. This…]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_pdf_converter.py
- [[Extract tables from a PDF page by analyzing word positions. This handles…]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_pdf_converter.py
- [[PdfConverter]] - code - markitdown/packages/markitdown/src/markitdown/converters/_pdf_converter.py
- [[Post-process extracted text to merge MasterFormat-style partial numbering with…]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_pdf_converter.py
- [[_extract_form_content_from_words()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_pdf_converter.py
- [[_extract_tables_from_words()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_pdf_converter.py
- [[_merge_partial_numbering_lines()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_pdf_converter.py
- [[extract_cells()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_pdf_converter.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/PDF_Document_Converter_Logic
SORT file.name ASC
```

## Connections to other communities
- 6 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 3 edges to [[_COMMUNITY_Document Converter Stream Interface]]
- 3 edges to [[_COMMUNITY_ZIP File Document Extractor]]
- 2 edges to [[_COMMUNITY_MarkItDown Conversion Result Object]]
- 1 edge to [[_COMMUNITY_EPUB and HTML Converters]]
- 1 edge to [[_COMMUNITY_PDF Markdown Table Extraction]]

## Top bridge nodes
- [[PdfConverter]] - degree 11, connects to 5 communities
- [[dot-convert()_22]] - degree 8, connects to 3 communities
- [[_merge_partial_numbering_lines()]] - degree 4, connects to 2 communities
- [[_extract_form_content_from_words()]] - degree 5, connects to 1 community
- [[dot-accepts()_18]] - degree 4, connects to 1 community