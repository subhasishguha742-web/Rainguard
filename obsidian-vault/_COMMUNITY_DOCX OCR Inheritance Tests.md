---
type: community
cohesion: 0.23
members: 23
---

# DOCX OCR Inheritance Tests

**Cohesion:** 0.23 - loosely connected
**Members:** 23 nodes

## Members
- [[Any_21]] - code
- [[DocxConverterWithOCR]] - code - markitdown/packages/markitdown-ocr/src/markitdown_ocr/_docx_converter_with_ocr.py
- [[Full DOCX OCR trips through the inherited core imageHTML pipeline.]] - rationale - markitdown/packages/markitdown-ocr/tests/test_docx_inheritance.py
- [[MonkeyPatch_4]] - code
- [[Recognize embedded images while inheriting native DOCX conversion.]] - rationale - markitdown/packages/markitdown-ocr/src/markitdown_ocr/_docx_converter_with_ocr.py
- [[_convert()_6]] - code - markitdown/packages/markitdown-ocr/tests/test_docx_inheritance.py
- [[_document()]] - code - markitdown/packages/markitdown-ocr/tests/test_docx_inheritance.py
- [[_png()_3]] - code - markitdown/packages/markitdown-ocr/tests/test_docx_inheritance.py
- [[_service()_2]] - code - markitdown/packages/markitdown-ocr/tests/test_docx_inheritance.py
- [[docx]] - concept
- [[parametrize_15]] - code
- [[test_docx_inheritance.py]] - code - markitdown/packages/markitdown-ocr/tests/test_docx_inheritance.py
- [[test_docx_ocr_is_a_thin_subclass()]] - code - markitdown/packages/markitdown-ocr/tests/test_docx_inheritance.py
- [[test_image_identity_not_relationship_order_and_failed_images_stay_native()]] - code - markitdown/packages/markitdown-ocr/tests/test_docx_inheritance.py
- [[test_no_service_or_empty_text_matches_core()]] - code - markitdown/packages/markitdown-ocr/tests/test_docx_inheritance.py
- [[test_ocr_inside_a_table_reaches_html_conversion_inside_the_cell()]] - code - markitdown/packages/markitdown-ocr/tests/test_docx_inheritance.py
- [[test_ocr_text_is_escaped_and_line_endings_are_preserved_as_html_breaks()]] - code - markitdown/packages/markitdown-ocr/tests/test_docx_inheritance.py
- [[test_older_core_is_rejected_instead_of_silently_skipping_ocr()]] - code - markitdown/packages/markitdown-ocr/tests/test_docx_inheritance.py
- [[test_plugin_registration_full_trip()]] - code - markitdown/packages/markitdown-ocr/tests/test_docx_inheritance.py
- [[test_raised_service_error_uses_normal_dispatcher_fallback()]] - code - markitdown/packages/markitdown-ocr/tests/test_docx_inheritance.py
- [[test_recognition_cache_is_local_and_service_override_is_preserved()]] - code - markitdown/packages/markitdown-ocr/tests/test_docx_inheritance.py
- [[test_reported_ocr_error_warns_and_keeps_native_images()]] - code - markitdown/packages/markitdown-ocr/tests/test_docx_inheritance.py
- [[test_style_maps_and_html_options_are_inherited()]] - code - markitdown/packages/markitdown-ocr/tests/test_docx_inheritance.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/DOCX_OCR_Inheritance_Tests
SORT file.name ASC
```

## Connections to other communities
- 10 edges to [[_COMMUNITY_MarkItDown OCR Service Plugin]]
- 10 edges to [[_COMMUNITY_DOCX OCR Converter Testing]]
- 4 edges to [[_COMMUNITY_OCR Service Interface Standard]]
- 4 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 2 edges to [[_COMMUNITY_DocxConverter]]
- 2 edges to [[_COMMUNITY_MarkItDown Conversion Result Object]]
- 1 edge to [[_COMMUNITY_Converter Registration]]
- 1 edge to [[_COMMUNITY_ZIP File Document Extractor]]
- 1 edge to [[_COMMUNITY_RSS and Atom Feed Conversion]]
- 1 edge to [[_COMMUNITY_main]]

## Top bridge nodes
- [[test_docx_inheritance.py]] - degree 29, connects to 6 communities
- [[DocxConverterWithOCR]] - degree 28, connects to 3 communities
- [[test_raised_service_error_uses_normal_dispatcher_fallback()]] - degree 6, connects to 2 communities
- [[_convert()_6]] - degree 11, connects to 1 community
- [[_service()_2]] - degree 7, connects to 1 community