---
type: community
cohesion: 0.22
members: 24
---

# PPTX OCR Inheritance Tests

**Cohesion:** 0.22 - loosely connected
**Members:** 24 nodes

## Members
- [[Any_19]] - code
- [[Full PPTX OCR conversions inherit core slides, image hooks, and HTML.]] - rationale - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[MonkeyPatch_3]] - code
- [[PptxConverterWithOCR]] - code - markitdown/packages/markitdown-ocr/src/markitdown_ocr/_pptx_converter_with_ocr.py
- [[Recognize embedded images while inheriting native PPTX conversion.]] - rationale - markitdown/packages/markitdown-ocr/src/markitdown_ocr/_pptx_converter_with_ocr.py
- [[_convert()_5]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[_png()_2]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[_presentation()_1]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[_service()_1]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[parametrize_13]] - code
- [[recognize()_2]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[test_native_caption_precedes_ocr_and_does_not_escape_existing_markdown()]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[test_no_service_or_empty_recognition_matches_native_core()]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[test_ocr_cache_is_document_local_and_honors_service_override()]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[test_ocr_text_is_escaped_with_normalized_html_breaks_and_html_options()]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[test_older_core_fails_explicitly()]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[test_plugin_full_trip_with_mocked_model_only()]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[test_pptx_inheritance.py]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[test_pptx_ocr_is_a_thin_subclass()]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[test_recognition_uses_image_identity_in_reading_order_with_native_fallback()]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[test_reported_errors_warn_once_per_image_and_keep_native_output()]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[test_svg_metadata_reaches_bundled_vision_request()]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[test_svg_only_images_use_inherited_resolution_and_ocr()]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py
- [[test_thrown_errors_propagate_and_use_normal_dispatcher_fallback()]] - code - markitdown/packages/markitdown-ocr/tests/test_pptx_inheritance.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/PPTX_OCR_Inheritance_Tests
SORT file.name ASC
```

## Connections to other communities
- 11 edges to [[_COMMUNITY_MarkItDown OCR Service Plugin]]
- 7 edges to [[_COMMUNITY_PPTX OCR Converter Testing]]
- 6 edges to [[_COMMUNITY_OCR Service Interface Standard]]
- 4 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 2 edges to [[_COMMUNITY_PPTX Presentation Document Converter]]
- 2 edges to [[_COMMUNITY_MarkItDown Conversion Result Object]]
- 1 edge to [[_COMMUNITY_Converter Registration]]
- 1 edge to [[_COMMUNITY_ZIP File Document Extractor]]
- 1 edge to [[_COMMUNITY_DOCX OCR Converter Testing]]
- 1 edge to [[_COMMUNITY_RSS and Atom Feed Conversion]]
- 1 edge to [[_COMMUNITY_PDF Fixtures and Comparison Script]]
- 1 edge to [[_COMMUNITY_main]]

## Top bridge nodes
- [[test_pptx_inheritance.py]] - degree 32, connects to 8 communities
- [[PptxConverterWithOCR]] - degree 25, connects to 3 communities
- [[test_thrown_errors_propagate_and_use_normal_dispatcher_fallback()]] - degree 6, connects to 2 communities
- [[_convert()_5]] - degree 12, connects to 1 community
- [[_service()_1]] - degree 6, connects to 1 community