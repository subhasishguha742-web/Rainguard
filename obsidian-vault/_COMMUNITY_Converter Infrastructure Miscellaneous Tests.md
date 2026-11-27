---
type: community
cohesion: 0.09
members: 24
---

# Converter Infrastructure Miscellaneous Tests

**Cohesion:** 0.09 - loosely connected
**Members:** 24 nodes

## Members
- [[TODO may only use one test after the llm caption method duplicate has been…]] - rationale - markitdown/packages/markitdown/tests/test_module_misc.py
- [[A charset that already consumes the BOM must not be double-stripped.]] - rationale - markitdown/packages/markitdown/tests/test_module_misc.py
- [[Guards the guard if some charset claimed these bytes the rest would pass for…]] - rationale - markitdown/packages/markitdown/tests/test_module_misc.py
- [[Heading marker removal must not eat a leading '' from the title text.…]] - rationale - markitdown/packages/markitdown/tests/test_module_misc.py
- [[Library infrastructure, cross-format options, and remaining format regressions.]] - rationale - markitdown/packages/markitdown/tests/test_module_misc.py
- [[The fallback only runs when detection fails; everything else is as it was.]] - rationale - markitdown/packages/markitdown/tests/test_module_misc.py
- [[The whole stack must not fall through to the plain-text converter.]] - rationale - markitdown/packages/markitdown/tests/test_module_misc.py
- [[_response()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[openai]] - concept
- [[test_binary_with_a_csv_extension_is_not_a_table_of_none()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_binary_with_a_text_extension_is_not_the_word_none()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_convert_response_prefers_extended_content_disposition_filename()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_convert_response_uses_rfc5987_content_disposition_filename()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_data_uris()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_exceptions()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_get_content_disposition_filename_decodes_rfc5987()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_input_as_strings()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_ipynb_heading_title_preserves_leading_hash()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_ipynb_utf8_sig_charset_still_works()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_ipynb_with_a_utf8_bom_is_not_emitted_as_raw_json()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_json_fixture_has_late_non_ascii_character()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_module_misc.py]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_ordinary_text_is_unchanged()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_the_fixture_really_is_undecodable()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/Converter_Infrastructure_Miscellaneous_Tests
SORT file.name ASC
```

## Connections to other communities
- 10 edges to [[_COMMUNITY_File URI Path Conversion]]
- 8 edges to [[_COMMUNITY_MarkItDown Conversion Result Object]]
- 7 edges to [[_COMMUNITY_MarkItDown Local Conversion Testing]]
- 5 edges to [[_COMMUNITY_ExifTool Path Discovery Tests]]
- 4 edges to [[_COMMUNITY_skipif]]
- 3 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 2 edges to [[_COMMUNITY_Jupyter Notebook Document Converter]]
- 2 edges to [[_COMMUNITY_ZIP File Document Extractor]]
- 2 edges to [[_COMMUNITY_main]]
- 1 edge to [[_COMMUNITY_Notebook BOM Handling]]
- 1 edge to [[_COMMUNITY_Notebook Non-ASCII Handling]]
- 1 edge to [[_COMMUNITY_Stream Info Operations]]
- 1 edge to [[_COMMUNITY_Document None Text Handling]]
- 1 edge to [[_COMMUNITY_test_markitdown_llm_parameters]]
- 1 edge to [[_COMMUNITY_test_ipynb_without_a_bom_is_unchanged]]
- 1 edge to [[_COMMUNITY_test_a_declared_charset_still_wins]]
- 1 edge to [[_COMMUNITY_DOCX OCR Converter Testing]]
- 1 edge to [[_COMMUNITY_MarkItDown MCP Server Protocol]]
- 1 edge to [[_COMMUNITY_RSS and Atom Feed Conversion]]
- 1 edge to [[_COMMUNITY_ExifTool Image Metadata Extraction]]
- 1 edge to [[_COMMUNITY_MarkItDown CLI Output Testing]]
- 1 edge to [[_COMMUNITY_PDF Fixtures and Comparison Script]]

## Top bridge nodes
- [[test_module_misc.py]] - degree 63, connects to 21 communities
- [[test_convert_response_prefers_extended_content_disposition_filename()]] - degree 3, connects to 1 community
- [[test_convert_response_uses_rfc5987_content_disposition_filename()]] - degree 3, connects to 1 community
- [[test_ipynb_heading_title_preserves_leading_hash()]] - degree 3, connects to 1 community
- [[test_ipynb_utf8_sig_charset_still_works()]] - degree 3, connects to 1 community