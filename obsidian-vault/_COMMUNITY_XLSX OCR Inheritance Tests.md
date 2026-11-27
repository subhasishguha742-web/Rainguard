---
type: community
cohesion: 0.17
members: 29
---

# XLSX OCR Inheritance Tests

**Cohesion:** 0.17 - loosely connected
**Members:** 29 nodes

## Members
- [[Any_18]] - code
- [[MonkeyPatch_2]] - code
- [[Recognize embedded images while inheriting native XLSX conversion.]] - rationale - markitdown/packages/markitdown-ocr/src/markitdown_ocr/_xlsx_converter_with_ocr.py
- [[XLSX OCR trips through native tables, repair, extraction and HTML conversion.]] - rationale - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[XlsxConverterWithOCR]] - code - markitdown/packages/markitdown-ocr/src/markitdown_ocr/_xlsx_converter_with_ocr.py
- [[_convert()_4]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[_png()_1]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[_service()]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[_workbook()_1]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[fixed_read()]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[openpyxl]] - concept
- [[openpyxl_drawing_image]] - concept
- [[openpyxl_drawing_spreadsheet_drawing]] - concept
- [[parametrize_11]] - code
- [[recognize()]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[recognize()_1]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[test_cache_is_document_local_and_per_call_service_overrides_work()]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[test_inherited_repairs_and_native_table_fixes_reach_ocr()]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[test_mixed_anchor_recognition_keeps_legacy_openpyxl_order()]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[test_no_images_does_not_call_service()]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[test_no_service_or_blank_recognition_is_exactly_native()]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[test_ocr_html_is_escaped_and_existing_html_options_are_forwarded()]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[test_ocr_is_a_thin_subclass_with_native_acceptance_and_signature()]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[test_older_core_fails_with_actionable_upgrade_message()]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[test_plugin_full_trip_uses_native_cells_and_original_image()]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[test_recognition_identity_and_blank_images_preserve_anchor_order()]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[test_reported_ocr_error_warns_once_and_keeps_native_output()]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[test_thrown_ocr_errors_use_standard_dispatcher_fallback()]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py
- [[test_xlsx_inheritance.py]] - code - markitdown/packages/markitdown-ocr/tests/test_xlsx_inheritance.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/XLSX_OCR_Inheritance_Tests
SORT file.name ASC
```

## Connections to other communities
- 10 edges to [[_COMMUNITY_MarkItDown OCR Service Plugin]]
- 6 edges to [[_COMMUNITY_OCR Service Interface Standard]]
- 4 edges to [[_COMMUNITY_XLSX OCR Conversion Testing]]
- 4 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 3 edges to [[_COMMUNITY_Document Converter Stream Interface]]
- 3 edges to [[_COMMUNITY_XLSX Image Conversion Testing]]
- 2 edges to [[_COMMUNITY_MarkItDown Conversion Result Object]]
- 1 edge to [[_COMMUNITY_Converter Registration]]
- 1 edge to [[_COMMUNITY_ZIP File Document Extractor]]
- 1 edge to [[_COMMUNITY_DOCX OCR Converter Testing]]
- 1 edge to [[_COMMUNITY_RSS and Atom Feed Conversion]]
- 1 edge to [[_COMMUNITY_main]]

## Top bridge nodes
- [[test_xlsx_inheritance.py]] - degree 32, connects to 6 communities
- [[XlsxConverterWithOCR]] - degree 24, connects to 3 communities
- [[test_thrown_ocr_errors_use_standard_dispatcher_fallback()]] - degree 6, connects to 2 communities
- [[openpyxl]] - degree 3, connects to 2 communities
- [[_convert()_4]] - degree 12, connects to 1 community