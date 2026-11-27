---
type: community
cohesion: 0.08
members: 34
---

# DOCX Math and Style Parsing

**Cohesion:** 0.08 - loosely connected
**Members:** 34 nodes

## Members
- [[DOCX conversion should not fail when a style entry is missing wtype.]] - rationale - markitdown/packages/markitdown/tests/test_docx.py
- [[DOCX conversion, math, styles, and image hooks.]] - rationale - markitdown/packages/markitdown/tests/test_docx.py
- [[Every {0} template must survive .format(); do_acc calls it unguarded.]] - rationale - markitdown/packages/markitdown/tests/test_docx.py
- [[Malformed equations should not crash the converter (issue 1979).]] - rationale - markitdown/packages/markitdown/tests/test_docx.py
- [[Repairs DOCX style definitions that Mammoth cannot read. Mammoth indexes…]] - rationale - markitdown/packages/markitdown/src/markitdown/converter_utils/docx/pre_process.py
- [[Test that DOCX files with inconsistent ZIP filename casing are handled. Some…]] - rationale - markitdown/packages/markitdown/tests/test_docx.py
- [[Validate presence or absence of specific strings._2]] - rationale - markitdown/packages/markitdown/tests/test_docx.py
- [[Write a minimal .docx holding one underlined run, and return its path.]] - rationale - markitdown/packages/markitdown/tests/test_docx.py
- [[_parse_omath()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[_pre_process_styles()]] - code - markitdown/packages/markitdown/src/markitdown/converter_utils/docx/pre_process.py
- [[_write_underlined_docx()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[mammoth_docx_files]] - concept
- [[skipif_5]] - code
- [[test_accent_templates_are_formattable()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_convert_docx_with_style_missing_type()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_doc_rlink()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_docx.py]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_docx_caller_style_map_overrides_embedded_style_map()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_docx_comments()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_docx_embedded_style_map_overrides_underline_default()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_docx_equations()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_docx_malformed_equations()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_docx_underlined_text_is_preserved()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_docx_underlined_whitespace_is_preserved()_1]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_docx_zip_filename_casing_mismatch()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_missing_type_repair_preserves_namespaces()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_other_namespace_dstrike_is_unchanged()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_run_with_text_still_converts()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_run_without_text_child_does_not_crash()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_style_strike_repair_preserves_namespaces()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_styles_without_ids_are_removed()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_subscript_with_missing_text_run_does_not_crash()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_valid_styles_are_returned_unchanged()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[validate_strings()_2]] - code - markitdown/packages/markitdown/tests/test_docx.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/DOCX_Math_and_Style_Parsing
SORT file.name ASC
```

## Connections to other communities
- 21 edges to [[_COMMUNITY_DOCX Block Image Extraction]]
- 7 edges to [[_COMMUNITY_load_string]]
- 7 edges to [[_COMMUNITY_parametrize]]
- 6 edges to [[_COMMUNITY__latex]]
- 6 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 5 edges to [[_COMMUNITY_OMML Math to LaTeX Translation]]
- 5 edges to [[_COMMUNITY_XLSX Image Conversion Testing]]
- 4 edges to [[_COMMUNITY_DocxConverter]]
- 2 edges to [[_COMMUNITY__images.py]]
- 1 edge to [[_COMMUNITY_Test Fixtures Styles]]
- 1 edge to [[_COMMUNITY_DOCX OCR Converter Testing]]
- 1 edge to [[_COMMUNITY_MarkItDown OCR Service Plugin]]
- 1 edge to [[_COMMUNITY_RSS and Atom Feed Conversion]]
- 1 edge to [[_COMMUNITY_MarkItDown CLI Output Testing]]
- 1 edge to [[_COMMUNITY_main]]
- 1 edge to [[_COMMUNITY_test_pptx.py]]
- 1 edge to [[_COMMUNITY_PDF Fixtures and Comparison Script]]

## Top bridge nodes
- [[test_docx.py]] - degree 87, connects to 17 communities
- [[_pre_process_styles()]] - degree 8, connects to 1 community
- [[test_docx_underlined_whitespace_is_preserved()_1]] - degree 3, connects to 1 community
- [[test_run_with_text_still_converts()]] - degree 3, connects to 1 community
- [[test_run_without_text_child_does_not_crash()]] - degree 3, connects to 1 community