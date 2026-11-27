---
type: community
cohesion: 0.13
members: 23
---

# OCR Service Interface Standard

**Cohesion:** 0.13 - loosely connected
**Members:** 23 nodes

## Members
- [[dot-extract_text()_1]] - code - markitdown/packages/markitdown-ocr/tests/test_docx_converter.py
- [[Any_20]] - code
- [[Exception_2]] - code
- [[OCRResult]] - code - markitdown/packages/markitdown-ocr/src/markitdown_ocr/_ocr_service.py
- [[Render a real PDF, replacing only the remote OCR service.]] - rationale - markitdown/packages/markitdown-ocr/tests/test_pdf_converter.py
- [[Result from OCR extraction.]] - rationale - markitdown/packages/markitdown-ocr/src/markitdown_ocr/_ocr_service.py
- [[_Converter]] - code
- [[__call__()]] - code - markitdown/packages/markitdown-ocr/tests/test_ocr_metadata.py
- [[__signature__()]] - code - markitdown/packages/markitdown-ocr/tests/test_ocr_metadata.py
- [[extract_text()]] - code - markitdown/packages/markitdown-ocr/tests/test_ocr_metadata.py
- [[extract_text()_1]] - code - markitdown/packages/markitdown-ocr/tests/test_ocr_metadata.py
- [[extract_text()_2]] - code - markitdown/packages/markitdown-ocr/tests/test_ocr_metadata.py
- [[extract_text()_3]] - code - markitdown/packages/markitdown-ocr/tests/test_ocr_metadata.py
- [[extract_text()_4]] - code - markitdown/packages/markitdown-ocr/tests/test_pdf_converter.py
- [[parametrize_14]] - code
- [[recognize()_3]] - code - markitdown/packages/markitdown-ocr/tests/test_docx_inheritance.py
- [[recognize()_4]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[test_bound_service_receives_metadata_by_keyword()]] - code - markitdown/packages/markitdown-ocr/tests/test_ocr_metadata.py
- [[test_internal_type_error_is_not_retried()]] - code - markitdown/packages/markitdown-ocr/tests/test_ocr_metadata.py
- [[test_legacy_positional_only_service_remains_supported()]] - code - markitdown/packages/markitdown-ocr/tests/test_ocr_metadata.py
- [[test_pdf_scanned_fallback_format()]] - code - markitdown/packages/markitdown-ocr/tests/test_pdf_converter.py
- [[test_service_accepting_kwargs_receives_only_image_metadata()]] - code - markitdown/packages/markitdown-ocr/tests/test_ocr_metadata.py
- [[test_uninspectable_service_retains_single_argument_invocation()]] - code - markitdown/packages/markitdown-ocr/tests/test_ocr_metadata.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/OCR_Service_Interface_Standard
SORT file.name ASC
```

## Connections to other communities
- 12 edges to [[_COMMUNITY_MarkItDown OCR Service Plugin]]
- 6 edges to [[_COMMUNITY_PPTX OCR Inheritance Tests]]
- 6 edges to [[_COMMUNITY_XLSX OCR Inheritance Tests]]
- 6 edges to [[_COMMUNITY_RSS and Atom Feed Conversion]]
- 4 edges to [[_COMMUNITY_DOCX OCR Inheritance Tests]]
- 3 edges to [[_COMMUNITY_DOCX OCR Converter Testing]]
- 3 edges to [[_COMMUNITY_PDF OCR Conversion Testing]]
- 2 edges to [[_COMMUNITY_PPTX OCR Converter Testing]]
- 2 edges to [[_COMMUNITY_XLSX OCR Conversion Testing]]

## Top bridge nodes
- [[OCRResult]] - degree 40, connects to 8 communities
- [[test_internal_type_error_is_not_retried()]] - degree 7, connects to 3 communities
- [[test_pdf_scanned_fallback_format()]] - degree 7, connects to 3 communities
- [[test_uninspectable_service_retains_single_argument_invocation()]] - degree 8, connects to 2 communities
- [[test_bound_service_receives_metadata_by_keyword()]] - degree 6, connects to 2 communities