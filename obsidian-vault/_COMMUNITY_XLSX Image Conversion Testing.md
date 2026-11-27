---
type: community
cohesion: 0.06
members: 64
---

# XLSX Image Conversion Testing

**Cohesion:** 0.06 - loosely connected
**Members:** 64 nodes

## Members
- [[dot-__init__()_7]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[dot-_image_to_html()_1]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[Any_8]] - code
- [[BinaryIO_8]] - code
- [[BinaryIO_9]] - code
- [[Converts an OMML (Office Math Markup Language) tag to LaTeX format. Args tag…]] - rationale - markitdown/packages/markitdown/src/markitdown/converter_utils/docx/pre_process.py
- [[Creates a replacement tag for an OMML (Office Math Markup Language) element.…]] - rationale - markitdown/packages/markitdown/src/markitdown/converter_utils/docx/pre_process.py
- [[Exception]] - code
- [[Fix ZIP files where local file header filenames differ in casing from the…]] - rationale - markitdown/packages/markitdown/src/markitdown/converter_utils/docx/pre_process.py
- [[MonkeyPatch]] - code
- [[Only case-only localcentral filename disagreements are repaired. Equal encoded…]] - rationale - markitdown/packages/markitdown/tests/test_docx.py
- [[Pre-processes a DOCX file with provided steps. The process works by unzipping…]] - rationale - markitdown/packages/markitdown/src/markitdown/converter_utils/docx/pre_process.py
- [[Pre-processes the math content in a DOCX - XML file by converting OMML (Office…]] - rationale - markitdown/packages/markitdown/src/markitdown/converter_utils/docx/pre_process.py
- [[Pre-processes the strikethrough content in a DOCX - XML file by normalizing…]] - rationale - markitdown/packages/markitdown/src/markitdown/converter_utils/docx/pre_process.py
- [[Replaces OMML (Office Math Markup Language) elements with their LaTeX…]] - rationale - markitdown/packages/markitdown/src/markitdown/converter_utils/docx/pre_process.py
- [[Spreadsheet conversion, compatibility repairs, and image hooks.]] - rationale - markitdown/packages/markitdown/tests/test_xlsx.py
- [[Tag]] - code
- [[_ImageConverter]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[_convert()_1]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[_convert_omath_to_latex()]] - code - markitdown/packages/markitdown/src/markitdown/converter_utils/docx/pre_process.py
- [[_fix_zip_filename_casing()]] - code - markitdown/packages/markitdown/src/markitdown/converter_utils/docx/pre_process.py
- [[_get_omath_tag_replacement()]] - code - markitdown/packages/markitdown/src/markitdown/converter_utils/docx/pre_process.py
- [[_png()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[_pre_process_math()]] - code - markitdown/packages/markitdown/src/markitdown/converter_utils/docx/pre_process.py
- [[_pre_process_strike()]] - code - markitdown/packages/markitdown/src/markitdown/converter_utils/docx/pre_process.py
- [[_replace_equations()]] - code - markitdown/packages/markitdown/src/markitdown/converter_utils/docx/pre_process.py
- [[_rewrite()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[_workbook()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[build_zip()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[capture()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[converter_utils__init__.py]] - code - markitdown/packages/markitdown/src/markitdown/converter_utils/__init__.py
- [[defusedxml_common]] - concept
- [[entity()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[group()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[images()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[missing_reference()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[parametrize_4]] - code
- [[pre_process.py]] - code - markitdown/packages/markitdown/src/markitdown/converter_utils/docx/pre_process.py
- [[pre_process_docx()]] - code - markitdown/packages/markitdown/src/markitdown/converter_utils/docx/pre_process.py
- [[reads_cleanly()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[render()_1]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[render()_2]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[render()_3]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[repair()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[replace_first_local_name()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_declining_hook_is_exactly_native()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[test_default_converter_does_not_parse_images_or_change_native_output()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[test_docx_zip_filename_non_casing_mismatch_still_rejected()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_embedded_drawing_entities_are_rejected()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[test_hook_failure_closes_image_stream_and_remains_visible()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[test_hook_receives_original_images_metadata_options_and_legacy_anchor_order()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[test_image_fragments_are_separate_valid_blocks()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[test_image_hook_keeps_native_public_signature_and_acceptance()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[test_image_hook_uses_repaired_package_and_repair_stream_is_closed()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[test_invalid_hook_results_are_rejected()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[test_malformed_image_reference_does_not_become_silent_native_fallback()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[test_missing_dependencies_and_legacy_xls_stay_separate()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[test_native_table_failure_is_not_silently_skipped()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[test_package_relationships_preserve_unusual_image_names_types_and_bytes()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[test_repeated_relationships_and_grouped_images_are_not_dropped()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[test_xlsx.py]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[test_xlsx_legacy_show_zeroes_sheetview()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[test_xlsx_show_zeroes_rename_is_scoped_to_sheet_view_tags()]] - code - markitdown/packages/markitdown/tests/test_xlsx.py
- [[xml_etree]] - concept

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/XLSX_Image_Conversion_Testing
SORT file.name ASC
```

## Connections to other communities
- 9 edges to [[_COMMUNITY_Document Converter Stream Interface]]
- 9 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 5 edges to [[_COMMUNITY_DOCX Math and Style Parsing]]
- 3 edges to [[_COMMUNITY_OMML Math to LaTeX Translation]]
- 3 edges to [[_COMMUNITY_DOCX OCR Converter Testing]]
- 3 edges to [[_COMMUNITY_XLSX OCR Inheritance Tests]]
- 2 edges to [[_COMMUNITY_RSS and Atom Feed Conversion]]
- 2 edges to [[_COMMUNITY_MarkItDown OCR Service Plugin]]
- 1 edge to [[_COMMUNITY__images.py]]
- 1 edge to [[_COMMUNITY_PDF Fixtures and Comparison Script]]
- 1 edge to [[_COMMUNITY_main]]

## Top bridge nodes
- [[test_xlsx.py]] - degree 38, connects to 7 communities
- [[pre_process.py]] - degree 18, connects to 5 communities
- [[pre_process_docx()]] - degree 9, connects to 3 communities
- [[_ImageConverter]] - degree 14, connects to 1 community
- [[_convert()_1]] - degree 13, connects to 1 community