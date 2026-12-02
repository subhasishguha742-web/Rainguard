# Graph Report - RainGuard  (2026-11-27)

## Corpus Check
- cluster-only mode — file stats not available

## Summary
- 2930 nodes · 6137 edges · 149 communities (97 shown, 52 thin omitted)
- Extraction: 93% EXTRACTED · 7% INFERRED · 0% AMBIGUOUS · INFERRED: 434 edges (avg confidence: 0.9)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `89b706de`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Board UI Formatting Utilities
- test_pptx.py
- CLI Environment Hook Tests
- Weather Alert Model Classes
- Document Intelligence YAML Conversion
- Base Document Converter Infrastructure
- HTML Element Markdown Conversion
- Ponytail Band Import Ledger
- MarkItDown OCR Service Plugin
- DOCX Math and Style Parsing
- MarkItDown MCP Server Protocol
- RSS and Atom Feed Conversion
- Outlook MSG File Conversion
- Ponytail Configuration Management
- Ponytail Code Map Generation
- Ponytail Activation and Tracking
- Benchmark Code Analysis Execution
- Dynamic Module Import Utilities
- Document Converter Stream Interface
- Android Application Notification Management
- OMML Math to LaTeX Translation
- XLSX Image Conversion Testing
- MarkItDown Conversion Result Object
- Ponytail Behavior Integration Tests
- check-rule-copies.js
- DOCX Block Image Extraction
- CI Test Workflow Configuration
- HTML Wikipedia Page Parsing
- Azure Document Intelligence Converter
- LLM Benchmark Completeness Evaluation
- PPTX OCR Converter Testing
- Ponytail Pi Extension Integration
- ZIP File Document Extractor
- DOCX OCR Converter Testing
- Analyzer Modality Routing Tests
- Cursor Hook Installation Management
- EPUB and HTML Converters
- Converter Infrastructure Miscellaneous Tests
- _cu_converter.py
- MCP Stdio Protocol Handshake
- XLSX OCR Inheritance Tests
- Ponytail Package Metadata Configuration
- CSV Markdown Conversion Tests
- correctness.js
- PPTX OCR Inheritance Tests
- OCR Service Interface Standard
- DOCX OCR Inheritance Tests
- ref_fs
- ExifTool Image Metadata Extraction
- Benchmark Answer Quality Judge
- EPUB Conversion Unit Testing
- Ponytail Python Plugin Module
- OpenClaw Skill Publishing System
- PDF Markdown Table Extraction
- GitHub Actions Publish Workflow
- PPTX Presentation Document Converter
- URI and Data Stream Testing
- ZIP Archive Conversion Testing
- PDF OCR Conversion Testing
- Outlook MSG File Converter
- Promptfoo Test Metric Configuration
- Promptfoo GPT Configuration
- GitHub Actions CI Test Workflow
- XLSX OCR Conversion Testing
- Promptfoo Default Configuration
- Promptfoo Gemini Configuration
- MarkItDown Sample Plugin Implementation
- Azure Content Understanding Unit Tests
- Analyzer Modality Resolution Testing
- main
- PDF Table Extraction Tests
- PDF Fixtures and Comparison Script
- MarkItDown CLI Output Testing
- _images.py
- _ImageConverter
- DocxConverter
- ._image_to_html
- PDF Document Converter Logic
- YouTube Helper Utilities
- OpenClaw Skill Generator System
- Pre-Commit CI Workflow Configuration
- pdf_activity
- PDF Table Format Verification
- PDF Full Output Comparison Tests
- Gemini Extension Test Suite
- Hermes Plugin Test Suite
- CSV Document Converter
- Content Understanding File Types
- Content Understanding File Detection
- Windows Hooks Integration Tests
- Dependabot Dependency Update Config
- opencode-plugin.test.js
- ExifTool Path Discovery Tests
- MasterFormat Partial Numbering Tests
- GitHub Action Workflow Definition
- Analyzer Compatibility and Conversion
- File URI Path Conversion
- MarkItDown Local Conversion Testing
- File Type Modality Mapping
- Jupyter Notebook Document Converter
- load_string
- _latex
- Document Conversion Tests
- PDF Memory Optimization
- Marketplace Configuration
- Plugin Manifest
- Version Check Script
- Wikipedia Converter
- Document Intelligence Tests
- PDF Page Cleanup Tests
- Converter Registration
- Pre-commit Configuration
- TypeScript Type Definitions
- Extension Package Config
- parametrize
- MarkItDown Modules
- Test Fixtures Styles
- Markdown Table Formatting
- skipif
- Notebook BOM Handling
- Notebook Non-ASCII Handling
- Stream Info Operations
- _FakeSvgPlaceholderShape
- Document None Text Handling
- Funding Configuration
- Ponytail Statusline Shell
- OpenCode Configuration
- BingSerpConverter
- AudioConverter
- test_pdf.py
- test_markitdown_llm_parameters
- test_ipynb_without_a_bom_is_unchanged
- test_a_declared_charset_still_wins
- update-graphify.sh script

## God Nodes (most connected - your core abstractions)
1. `StreamInfo` - 143 edges
2. `DocumentConverterResult` - 87 edges
3. `DocumentConverter` - 49 edges
4. `OCRResult` - 40 edges
5. `MarkItDown` - 35 edges
6. `oMath2Latex` - 34 edges
7. `MissingDependencyException` - 34 edges
8. `PptxConverter` - 34 edges
9. `register()` - 31 edges
10. `HtmlConverter` - 28 edges

## Surprising Connections (you probably didn't know these)
- `test_image_hook_keeps_native_public_signature_and_acceptance()` --uses--> `XlsxConverter`  [INFERRED]
  markitdown/packages/markitdown/tests/test_xlsx.py → markitdown/packages/markitdown/src/markitdown/converters/_xlsx_converter.py
- `test_docintel_api_version_custom()` --uses--> `DocumentIntelligenceConverter`  [INFERRED]
  markitdown/packages/markitdown/tests/test_docintel.py → markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- `test_docintel_api_version_default_none()` --uses--> `DocumentIntelligenceConverter`  [INFERRED]
  markitdown/packages/markitdown/tests/test_docintel.py → markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- `test_epub_metadata_nodevalue()` --uses--> `EpubConverter`  [INFERRED]
  markitdown/packages/markitdown/tests/test_epub.py → markitdown/packages/markitdown/src/markitdown/converters/_epub_converter.py
- `test_hook_does_not_change_public_signature()` --uses--> `PptxConverter`  [INFERRED]
  markitdown/packages/markitdown/tests/test_pptx.py → markitdown/packages/markitdown/src/markitdown/converters/_pptx_converter.py

## Import Cycles
- 4-file cycle: `markitdown/packages/markitdown/src/markitdown/__init__.py -> markitdown/packages/markitdown/src/markitdown/_markitdown.py -> markitdown/packages/markitdown/src/markitdown/converters/__init__.py -> markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py -> markitdown/packages/markitdown/src/markitdown/__init__.py`

## Communities (149 total, 52 thin omitted)

### Community 0 - "Board UI Formatting Utilities"
Cohesion: 0.06
Nodes (79): RFC-4180, boardHtml(), day(), duration(), elapsed(), esc(), fmtTokens(), json() (+71 more)

### Community 1 - "test_pptx.py"
Cohesion: 0.11
Nodes (20): _build_pptx_with_optional_notes(), _build_pptx_with_title(), _chart_presentation(), _convert_notes_slide(), _convert_title_slide(), _first_picture_shape(), _heading_lines(), test_empty_notes_slide_produces_no_notes_heading() (+12 more)

### Community 2 - "CLI Environment Hook Tests"
Cohesion: 0.03
Nodes (64): assert, band(), bandFlag, claudeEnv, codebuddyConfigDir, codebuddyEnv, codebuddyHome, codebuddyState (+56 more)

### Community 3 - "Weather Alert Model Classes"
Cohesion: 0.08
Nodes (24): Alert, AlertType, DRIZZLE, RAIN, STORM, RainSeverity, HIGH_CONFIDENCE, STRONG (+16 more)

### Community 4 - "Document Intelligence YAML Conversion"
Cohesion: 0.06
Nodes (39): _field_value(), _fields_to_front_matter(), _yaml_dump(), _bare_converter(), _mock_field(), test_client_constructed_with_user_agent_and_sdk_default_api_version(), test_convert_no_front_matter_when_no_documents(), test_convert_prepends_front_matter_when_fields_present() (+31 more)

### Community 5 - "Base Document Converter Infrastructure"
Cohesion: 0.13
Nodes (5): DocumentConverter, _relationships(), llm_caption(), PlainTextConverter, parse_data_uri()

### Community 6 - "HTML Element Markdown Conversion"
Cohesion: 0.06
Nodes (5): _CustomMarkdownify, _quote_path_preserving_percent_encoded_octets(), _atom_content_kind(), _resolve_url(), RssConverter

### Community 7 - "Ponytail Band Import Ledger"
Cohesion: 0.05
Nodes (51): csvRow(), field(), fs, HAIKU_55_LONG, human(), ledgerDir(), mergeRows(), modelId() (+43 more)

### Community 8 - "MarkItDown OCR Service Plugin"
Cohesion: 0.07
Nodes (6): _extract_text_with_metadata(), LLMVisionOCRService, _extract_images_from_page(), PdfConverterWithOCR, register_converters(), test_pdf_no_ocr_service_no_tags()

### Community 9 - "DOCX Math and Style Parsing"
Cohesion: 0.08
Nodes (22): _pre_process_styles(), _parse_omath(), test_accent_templates_are_formattable(), test_convert_docx_with_style_missing_type(), test_doc_rlink(), test_docx_caller_style_map_overrides_embedded_style_map(), test_docx_comments(), test_docx_embedded_style_map_overrides_underline_default() (+14 more)

### Community 10 - "MarkItDown MCP Server Protocol"
Cohesion: 0.06
Nodes (21): check_plugins_enabled(), convert_to_markdown(), create_starlette_app(), main(), assert_conversion(), sse_connection(), _SSEBody, test_sse_session_uses_preserved_message_route() (+13 more)

### Community 11 - "RSS and Atom Feed Conversion"
Cohesion: 0.09
Nodes (42): _feed_with_body(), test_atom_binary_content_is_skipped(), test_atom_feed_without_any_title_makes_no_heading(), test_atom_html_content_is_still_converted(), test_atom_html_media_type_content_is_still_converted(), test_atom_ignores_elements_from_other_namespaces(), test_atom_inherits_xml_base_and_scopes_nested_overrides(), test_atom_namespace_prefixes() (+34 more)

### Community 12 - "Outlook MSG File Conversion"
Cohesion: 0.07
Nodes (25): _ansi_streams(), _convert(), _convert_result(), _fake_olefile(), _properties_stream(), test_ansi_message_is_not_silently_empty(), test_ansi_message_keeps_headers_and_body(), test_ansi_terminators_are_removed() (+17 more)

### Community 13 - "Ponytail Configuration Management"
Cohesion: 0.09
Nodes (39): fs, getConfigDir(), getConfigPath(), getDefaultMode(), getHideStatus(), getQuietStartup(), normalizeConfigMode(), normalizeMode() (+31 more)

### Community 14 - "Ponytail Code Map Generation"
Cohesion: 0.06
Nodes (29): assert, claudeDir, configDir, configPath, cursorDir, cursorFlagPath, cursorHooksPath, env (+21 more)

### Community 15 - "Ponytail Activation and Tracking"
Cohesion: 0.09
Nodes (31): activate(), claudeDir, { execFileSync }, finish(), fs, path, settingsPath, isDeactivationCommand() (+23 more)

### Community 16 - "Benchmark Code Analysis Execution"
Cohesion: 0.09
Nodes (25): aggregate(), _base_cmd(), chat_code_loc(), _claude_version(), code_stats(), _count(), _git(), git_diff_stats() (+17 more)

### Community 17 - "Dynamic Module Import Utilities"
Cohesion: 0.10
Nodes (28): _contained(), _fail(), _find(), _find_class(), _import(), _import_pkg(), _ok(), _py() (+20 more)

### Community 18 - "Document Converter Stream Interface"
Cohesion: 0.10
Nodes (8): _XlsxImages, ImageConverter, _read_xlsx_sheets(), _rename_show_zeroes_attribute(), _repair_sheetview_show_zeroes(), XlsConverter, XlsxConverter, StreamInfo

### Community 19 - "Android Application Notification Management"
Cohesion: 0.07
Nodes (5): NotificationHelper, RainGuardApplication, MainActivity, BootReceiver, WeatherMonitorWorker

### Community 20 - "OMML Math to LaTeX Translation"
Cohesion: 0.06
Nodes (7): escape_latex(), get_char(), get_val(), load(), oMath2Latex, Pr, Tag2Method

### Community 21 - "XLSX Image Conversion Testing"
Cohesion: 0.06
Nodes (28): _convert_omath_to_latex(), _fix_zip_filename_casing(), _get_omath_tag_replacement(), pre_process_docx(), _pre_process_math(), _pre_process_strike(), _replace_equations(), test_docx_zip_filename_non_casing_mismatch_still_rejected() (+20 more)

### Community 22 - "MarkItDown Conversion Result Object"
Cohesion: 0.10
Nodes (5): DocumentConverterResult, _load_plugins(), MarkItDown, _read_charset_sample(), test_split_utf8_json_preserves_content()

### Community 23 - "Ponytail Behavior Integration Tests"
Cohesion: 0.04
Nodes (34): CHECKS, assert, test, assert, fs, path, REQUIRED_COMMAND_FILES, root (+26 more)

### Community 24 - "check-rule-copies.js"
Cohesion: 0.17
Nodes (9): agents, canonical, copies, fs, INVARIANTS, path, root, skill (+1 more)

### Community 25 - "DOCX Block Image Extraction"
Cohesion: 0.22
Nodes (21): _docx(), _image(), _ImageConverter, _paragraph(), test_block_image_keeps_its_table_cell(), test_declining_hook_preserves_native_output(), test_fragment_placement_precedes_shared_html_conversion(), test_hook_inherits_preprocessing_and_style_precedence() (+13 more)

### Community 26 - "CI Test Workflow Configuration"
Cohesion: 0.08
Nodes (35): env, PIP_CONSTRAINT, PYTHONUTF8, UV_CONSTRAINT, os, python-version, jobs, mcp-tests (+27 more)

### Community 27 - "HTML Wikipedia Page Parsing"
Cohesion: 0.09
Nodes (22): _convert_html(), _page(), test_deeply_nested_html_fallback(), test_fully_italicised_title_keeps_its_text(), test_html_href_does_not_quote_query_or_fragment(), test_html_href_preserves_encoded_slash(), test_html_href_quotes_literal_percent_sign(), test_html_href_quotes_malformed_percent_escape() (+14 more)

### Community 28 - "Azure Document Intelligence Converter"
Cohesion: 0.11
Nodes (12): AnalyzeDocumentRequest, AnalyzeResult, AzureKeyCredential, DefaultAzureCredential, DocumentAnalysisFeature, DocumentIntelligenceClient, DocumentIntelligenceConverter, DocumentIntelligenceFileType (+4 more)

### Community 29 - "LLM Benchmark Completeness Evaluation"
Cohesion: 0.14
Nodes (16): main(), parse_complete(), _rank_ok(), run(), one(), selftest(), selftest_offline(), submission() (+8 more)

### Community 30 - "PPTX OCR Converter Testing"
Cohesion: 0.10
Nodes (13): _chart_presentation(), _convert(), MockOCRService, svc(), test_pptx_complex_layout(), test_pptx_image_end(), test_pptx_image_middle(), test_pptx_image_start() (+5 more)

### Community 31 - "Ponytail Pi Extension Integration"
Cohesion: 0.08
Nodes (16): readDefaultMode, readQuietStartup, createPiHarness(), assert, fs, os, path, root (+8 more)

### Community 32 - "ZIP File Document Extractor"
Cohesion: 0.09
Nodes (8): transcribe_audio(), ZipConverter, FailedConversionAttempt, FileConversionException, MarkItDownException, MissingDependencyException, UnsupportedFormatException, _get_content_disposition_filename()

### Community 33 - "DOCX OCR Converter Testing"
Cohesion: 0.15
Nodes (17): _convert(), MockOCRService, svc(), test_docx_complex_layout(), test_docx_image_end(), test_docx_image_middle(), test_docx_image_start(), test_docx_multipage() (+9 more)

### Community 34 - "Analyzer Modality Routing Tests"
Cohesion: 0.08
Nodes (4): _make_converter(), TestAcceptsExtension, TestAcceptsMime, TestSmartRouting

### Community 35 - "Cursor Hook Installation Management"
Cohesion: 0.07
Nodes (28): getQoderDir(), isShellSafe(), fs, hooksPath(), install(), isPonytailHook(), os, path (+20 more)

### Community 37 - "Converter Infrastructure Miscellaneous Tests"
Cohesion: 0.09
Nodes (14): _response(), test_binary_with_a_csv_extension_is_not_a_table_of_none(), test_binary_with_a_text_extension_is_not_the_word_none(), test_convert_response_prefers_extended_content_disposition_filename(), test_convert_response_uses_rfc5987_content_disposition_filename(), test_data_uris(), test_exceptions(), test_get_content_disposition_filename_decodes_rfc5987() (+6 more)

### Community 38 - "_cu_converter.py"
Cohesion: 0.14
Nodes (7): AzureKeyCredential, ContentUnderstandingClient, ContentUnderstandingConverter, DefaultAzureCredential, TokenCredential, UserAgentPolicy, TestGetAnalyzerError

### Community 39 - "MCP Stdio Protocol Handshake"
Cohesion: 0.17
Nodes (6): fixture_uri(), run_server(), test_conversion_errors_are_reported(), test_legacy_initialize_handshake(), test_modern_discover_handshake(), test_unknown_method_does_not_kill_the_server()

### Community 40 - "XLSX OCR Inheritance Tests"
Cohesion: 0.17
Nodes (19): XlsxConverterWithOCR, _convert(), _png(), _service(), test_cache_is_document_local_and_per_call_service_overrides_work(), test_inherited_repairs_and_native_table_fixes_reach_ocr(), test_mixed_anchor_recognition_keeps_legacy_openpyxl_order(), recognize() (+11 more)

### Community 41 - "Ponytail Package Metadata Configuration"
Cohesion: 0.08
Nodes (25): author, name, url, bugs, url, description, exports, ./plugin (+17 more)

### Community 42 - "CSV Markdown Conversion Tests"
Cohesion: 0.15
Nodes (21): _convert_csv(), converter(), test_csv_all_blank_input_returns_empty_markdown(), test_csv_backslash_without_a_pipe_is_left_alone(), test_csv_blank_lines_between_rows_are_kept(), test_csv_carriage_returns_in_quoted_cell_collapse_to_spaces(), test_csv_leading_blank_line_does_not_destroy_the_table(), test_csv_long_backslash_runs() (+13 more)

### Community 43 - "correctness.js"
Cohesion: 0.20
Nodes (8): CHECKS, correctnessTimeoutMs(), exec(), { execSync }, fs, os, path, python()

### Community 44 - "PPTX OCR Inheritance Tests"
Cohesion: 0.22
Nodes (17): PptxConverterWithOCR, _convert(), _presentation(), _service(), test_native_caption_precedes_ocr_and_does_not_escape_existing_markdown(), test_no_service_or_empty_recognition_matches_native_core(), test_ocr_cache_is_document_local_and_honors_service_override(), test_ocr_text_is_escaped_with_normalized_html_breaks_and_html_options() (+9 more)

### Community 45 - "OCR Service Interface Standard"
Cohesion: 0.13
Nodes (14): OCRResult, recognize(), test_bound_service_receives_metadata_by_keyword(), extract_text(), test_internal_type_error_is_not_retried(), test_legacy_positional_only_service_remains_supported(), extract_text(), test_service_accepting_kwargs_receives_only_image_metadata() (+6 more)

### Community 46 - "DOCX OCR Inheritance Tests"
Cohesion: 0.23
Nodes (15): DocxConverterWithOCR, _convert(), _document(), _service(), test_docx_ocr_is_a_thin_subclass(), test_image_identity_not_relationship_order_and_failed_images_stay_native(), test_no_service_or_empty_text_matches_core(), test_ocr_inside_a_table_reaches_html_conversion_inside_the_cell() (+7 more)

### Community 47 - "ref_fs"
Cohesion: 0.07
Nodes (27): fs, path, system, fs, path, system, BUDGET, buildMap() (+19 more)

### Community 48 - "ExifTool Image Metadata Extraction"
Cohesion: 0.10
Nodes (11): exiftool_metadata(), _parse_version(), test_exiftool_metadata_invocation_oserror(), test_exiftool_metadata_with_no_path(), test_exiftool_metadata_with_nonexistent_binary(), test_image_caption_error_allows_fallback(), test_image_caption_errors_propagate(), test_image_successful_caption_response_is_unchanged() (+3 more)

### Community 49 - "Benchmark Answer Quality Judge"
Cohesion: 0.16
Nodes (14): _cells(), _fixed_diff(), _gate_ok(), judge_reply(), main(), _pair_call(), pairwise(), one() (+6 more)

### Community 50 - "EPUB Conversion Unit Testing"
Cohesion: 0.14
Nodes (11): _build_epub(), _build_epub_with_data_uri(), _convert(), test_epub_honors_keep_data_uris(), test_epub_metadata_and_text_are_unchanged(), test_epub_metadata_nodevalue(), test_epub_truncates_data_uris_by_default(), test_literally_encoded_zip_entry_still_resolves() (+3 more)

### Community 51 - "Ponytail Python Plugin Module"
Cohesion: 0.19
Nodes (15): build_injected_context(), _config_dir(), _default_mode(), _fallback_instructions(), _filter_skill_body_for_mode(), _handle_mode_command(), _make_skill_command_handler(), handler() (+7 more)

### Community 52 - "OpenClaw Skill Publishing System"
Cohesion: 0.09
Nodes (17): fs, passthrough, path, root, skillsDir, slugs, { spawnSync }, assert (+9 more)

### Community 54 - "GitHub Actions Publish Workflow"
Cohesion: 0.10
Nodes (20): jobs, publish, test, name, on, push, workflow_dispatch, permissions (+12 more)

### Community 56 - "URI and Data Stream Testing"
Cohesion: 0.13
Nodes (9): test_convert_data_uri(), test_convert_file_uri(), test_convert_http_uri(), test_convert_keep_data_uris(), test_convert_local(), test_convert_stream_keep_data_uris(), test_convert_stream_with_hints(), test_convert_stream_without_hints() (+1 more)

### Community 57 - "ZIP Archive Conversion Testing"
Cohesion: 0.12
Nodes (7): _RecordingConverter, test_zip_does_not_forward_outer_file_metadata(), test_zip_duplicate_filenames_preserve_each_entry(), test_zip_forwards_kwargs_to_nested_converters(), test_zip_member_docx_converts_as_docx(), test_zip_member_reaches_its_own_converter(), test_zip_stream_no_filename_header()

### Community 58 - "PDF OCR Conversion Testing"
Cohesion: 0.25
Nodes (14): _convert(), MockOCRService, svc(), test_pdf_complex_layout(), test_pdf_image_end(), test_pdf_image_middle(), test_pdf_image_start(), test_pdf_multipage() (+6 more)

### Community 60 - "Promptfoo Test Metric Configuration"
Cohesion: 0.11
Nodes (18): metric, type, value, max_tokens, temperature, defaultTest, assert, description (+10 more)

### Community 61 - "Promptfoo GPT Configuration"
Cohesion: 0.11
Nodes (18): metric, type, value, max_completion_tokens, max_tokens, temperature, defaultTest, assert (+10 more)

### Community 62 - "GitHub Actions CI Test Workflow"
Cohesion: 0.11
Nodes (18): jobs, test, name, on, pull_request, push, workflow_call, permissions (+10 more)

### Community 63 - "XLSX OCR Conversion Testing"
Cohesion: 0.20
Nodes (9): _convert(), MockOCRService, svc(), test_xlsx_complex_layout(), test_xlsx_image_end(), test_xlsx_image_middle(), test_xlsx_image_start(), test_xlsx_multiple_images() (+1 more)

### Community 64 - "Promptfoo Default Configuration"
Cohesion: 0.11
Nodes (17): metric, type, value, max_tokens, temperature, defaultTest, assert, description (+9 more)

### Community 65 - "Promptfoo Gemini Configuration"
Cohesion: 0.11
Nodes (17): metric, type, value, maxOutputTokens, temperature, defaultTest, assert, description (+9 more)

### Community 69 - "main"
Cohesion: 0.05
Nodes (12): _exit_with_error(), _handle_output(), main(), test_windows_pipe_input_is_buffered_before_conversion(), seek(), TestCLIArgs, TestEndpointEnvVars, test_youtube_converter_accepts_supported_url_formats() (+4 more)

### Community 71 - "PDF Fixtures and Comparison Script"
Cohesion: 0.20
Nodes (4): main(), load(), main(), sign_p()

### Community 72 - "MarkItDown CLI Output Testing"
Cohesion: 0.11
Nodes (9): test_converter(), test_markitdown(), shared_tmp_dir(), test_convert_url(), test_input_from_stdin_without_hints(), test_output_to_file(), test_output_to_file_with_data_uris(), test_output_to_stdout() (+1 more)

### Community 73 - "_images.py"
Cohesion: 0.10
Nodes (4): _DocxImages, _lift_out_of_parent(), _parse_image_html(), _read_embedded_style_map()

### Community 74 - "_ImageConverter"
Cohesion: 0.15
Nodes (17): _ImageConverter, _presentation(), test_caption_failure_precedes_hook_with_fresh_image_stream(), test_custom_fragment_uses_html_options_without_reprocessing_generated_images(), test_declining_hook_preserves_native_output_and_metadata(), test_declining_hook_preserves_real_presentation(), test_full_documents_fail_explicitly(), test_missing_image_bytes_keep_native_placeholder() (+9 more)

### Community 75 - "DocxConverter"
Cohesion: 0.17
Nodes (7): DocxConverter, test_dispatcher_can_fall_back_to_native_docx_after_hook_error(), test_hook_reads_images_from_the_preprocessed_archive(), test_image_hook_does_not_change_public_conversion_signature(), render(), test_override_can_delegate_to_super(), _image_to_html()

### Community 76 - "._image_to_html"
Cohesion: 0.17
Nodes (7): test_group_images_follow_native_negative_and_zero_coordinate_order(), test_hook_errors_propagate_close_stream_and_use_dispatcher_fallback(), test_inherited_hook_receives_real_images_and_options_in_reading_order(), render(), test_override_can_delegate_to_super(), _image_to_html(), test_svg_without_raster_fallback_reaches_image_hook()

### Community 77 - "PDF Document Converter Logic"
Cohesion: 0.19
Nodes (4): _extract_form_content_from_words(), _extract_tables_from_words(), _merge_partial_numbering_lines(), PdfConverter

### Community 78 - "YouTube Helper Utilities"
Cohesion: 0.18
Nodes (3): YouTubeConverter, test_youtube_converter_extracts_supported_video_ids(), test_youtube_converter_missing_title_metadata()

### Community 79 - "OpenClaw Skill Generator System"
Cohesion: 0.23
Nodes (11): DESCRIPTIONS, fs, NAMES, outPath(), path, render(), ROOT, sourceBody() (+3 more)

### Community 80 - "Pre-Commit CI Workflow Configuration"
Cohesion: 0.17
Nodes (11): jobs, pre-commit, name, on, runs-on, steps, name, run (+3 more)

### Community 84 - "Gemini Extension Test Suite"
Cohesion: 0.18
Nodes (11): assert, fs, loadManifest(), path, read(), REUSED_COMMANDS, REUSED_SKILLS, root (+3 more)

### Community 85 - "Hermes Plugin Test Suite"
Cohesion: 0.17
Nodes (12): filterSkillBodyForMode(), assert, commands, fs, os, path, python(), pythonExe() (+4 more)

### Community 86 - "CSV Document Converter"
Cohesion: 0.22
Nodes (3): CsvConverter, _escape_table_cell(), _trim_outer_blank_rows()

### Community 88 - "Content Understanding File Detection"
Cohesion: 0.14
Nodes (6): _canonical_mime_type(), _clean_mime_type(), _content_type_for(), _detect_file_type(), _detect_file_type_from_mime(), TestDetectFileType

### Community 89 - "Windows Hooks Integration Tests"
Cohesion: 0.18
Nodes (8): assert, fs, HOST_PLUGIN_MANIFESTS, os, path, root, { spawn, execFileSync }, test

### Community 90 - "Dependabot Dependency Update Config"
Cohesion: 0.20
Nodes (9): default-days, interval, updates, cooldown, directories, directory, package-ecosystem, schedule (+1 more)

### Community 91 - "opencode-plugin.test.js"
Cohesion: 0.17
Nodes (8): assert, fs, os, path, { pathToFileURL }, statePath, test, tmp

### Community 92 - "ExifTool Path Discovery Tests"
Cohesion: 0.43
Nodes (5): _discovered_exiftool(), test_exiftool_found_in_windows_directory_of_any_case(), test_exiftool_outside_trusted_directories_is_ignored(), test_exiftool_posix_directory_match_is_exact(), test_speech_transcription_uses_https()

### Community 94 - "GitHub Action Workflow Definition"
Cohesion: 0.22
Nodes (8): description, name, runs, steps, using, name, run, shell

### Community 96 - "File URI Path Conversion"
Cohesion: 0.14
Nodes (11): file_uri_to_path(), _is_unc_or_device_path(), test_convert_case_insensitive_uri_schemes(), test_convert_rejects_remote_file_uri_before_file_access(), test_file_uri_rejects_unc_after_conversion(), test_file_uri_rejects_unc_or_device_path(), test_file_uri_with_percent_encoded_windows_drive(), test_file_uris() (+3 more)

### Community 97 - "MarkItDown Local Conversion Testing"
Cohesion: 0.25
Nodes (7): markitdown(), no_file_access_markitdown(), _NoFileAccessMarkItDown, _split_utf8_json(), test_charset_guesses_restore_nonzero_stream_position(), test_charset_sample_completes_only_the_split_character(), test_explicit_charset_still_takes_precedence()

### Community 100 - "load_string"
Cohesion: 0.18
Nodes (8): load_string(), _latex_for_accent(), test_caron_and_ring_accents(), test_omml_function_name_split_across_runs(), test_omml_known_function(), test_omml_known_function_split_across_runs(), test_omml_unknown_function_fallback(), test_unmodified_accent_still_converts()

### Community 101 - "_latex"
Cohesion: 0.22
Nodes (6): _accent_latex(), _latex(), _run_latex(), test_arrow_accents_are_consistent(), test_math_italic_expression_is_fully_normalized(), test_math_italic_latin_alphabet_is_complete()

### Community 104 - "Marketplace Configuration"
Cohesion: 0.25
Nodes (7): description, name, owner, name, url, plugins, $schema

### Community 105 - "Plugin Manifest"
Cohesion: 0.25
Nodes (7): author, description, name, provides_commands, provides_hooks, provides_skills, version

### Community 106 - "Version Check Script"
Cohesion: 0.29
Nodes (7): distinct, fs, path, readVersion(), root, VERSION_FILES, versions

### Community 108 - "Document Intelligence Tests"
Cohesion: 0.38
Nodes (5): _make_converter(), test_docintel_accepts_html_extension(), test_docintel_accepts_html_mimetype(), test_docintel_api_version_custom(), test_docintel_api_version_default_none()

### Community 111 - "Pre-commit Configuration"
Cohesion: 0.33
Nodes (5): id, repos, hooks, repo, rev

### Community 112 - "TypeScript Type Definitions"
Cohesion: 0.33
Nodes (5): Band, claude-code, PluginState, Tests, Tokens

### Community 113 - "Extension Package Config"
Cohesion: 0.33
Nodes (5): name, private, scripts, test, type

### Community 114 - "parametrize"
Cohesion: 0.25
Nodes (5): test_declining_hook_preserves_a_real_document(), test_docx_styles_with_redundant_default_namespace(), test_full_document_is_not_a_valid_fragment(), test_hook_errors_propagate_and_close_the_image_stream(), test_invalid_return_is_not_silent_native_fallback()

### Community 116 - "MarkItDown Modules"
Cohesion: 0.50
Nodes (4): markitdown, markitdown-mcp, markitdown-ocr, markitdown-sample-plugin

### Community 119 - "skipif"
Cohesion: 0.33
Nodes (4): test_markitdown_llm(), test_speech_transcription(), test_windows_local_drive_uri(), validate_strings()

### Community 123 - "_FakeSvgPlaceholderShape"
Cohesion: 0.25
Nodes (3): _FakePart, _FakeSvgPlaceholderShape, test_is_picture_true_for_svg_placeholder()

## Knowledge Gaps
- **16 isolated node(s):** `RFC-4180`, `markitdown-mcp`, `markitdown-ocr`, `markitdown-sample-plugin`, `DRIZZLE` (+11 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1186 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **52 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `StreamInfo` connect `Document Converter Stream Interface` to `Document Intelligence YAML Conversion`, `Base Document Converter Infrastructure`, `HTML Element Markdown Conversion`, `MarkItDown OCR Service Plugin`, `BingSerpConverter`, `.convert`, `AudioConverter`, `XLSX Image Conversion Testing`, `MarkItDown Conversion Result Object`, `Azure Document Intelligence Converter`, `PPTX OCR Converter Testing`, `ZIP File Document Extractor`, `DOCX OCR Converter Testing`, `EPUB and HTML Converters`, `_cu_converter.py`, `PPTX Presentation Document Converter`, `ZIP Archive Conversion Testing`, `Outlook MSG File Converter`, `XLSX OCR Conversion Testing`, `MarkItDown Sample Plugin Implementation`, `_images.py`, `DocxConverter`, `._image_to_html`, `PDF Document Converter Logic`, `YouTube Helper Utilities`, `CSV Document Converter`, `Content Understanding File Detection`, `Analyzer Compatibility and Conversion`, `Jupyter Notebook Document Converter`, `Wikipedia Converter`?**
  _High betweenness centrality (0.056) - this node is a cross-community bridge._
- **Are the 39 inferred relationships involving `StreamInfo` (e.g. with `DocumentConverter` and `_DocxImages`) actually correct?**
  _`StreamInfo` has 39 INFERRED edges - model-reasoned connections that need verification._
- **What connects `RFC-4180`, `markitdown-mcp`, `markitdown-ocr` to the rest of the system?**
  _16 weakly-connected nodes found - possible missing edges._
- **Should `Board UI Formatting Utilities` be split into smaller, more focused modules?**
  _Cohesion score 0.06191222570532915 - nodes in this community are weakly interconnected._
- **Why does `DocumentConverterResult` connect `MarkItDown Conversion Result Object` to `Base Document Converter Infrastructure`, `HTML Element Markdown Conversion`, `MarkItDown OCR Service Plugin`, `BingSerpConverter`, `.convert`, `AudioConverter`, `Outlook MSG File Conversion`, `Document Converter Stream Interface`, `Azure Document Intelligence Converter`, `PPTX OCR Converter Testing`, `ZIP File Document Extractor`, `DOCX OCR Converter Testing`, `EPUB and HTML Converters`, `_cu_converter.py`, `PPTX Presentation Document Converter`, `ZIP Archive Conversion Testing`, `Outlook MSG File Converter`, `XLSX OCR Conversion Testing`, `MarkItDown Sample Plugin Implementation`, `main`, `_images.py`, `DocxConverter`, `PDF Document Converter Logic`, `YouTube Helper Utilities`, `CSV Document Converter`, `Analyzer Compatibility and Conversion`, `Jupyter Notebook Document Converter`, `Wikipedia Converter`?**
  _High betweenness centrality (0.020) - this node is a cross-community bridge._
- **Are the 21 inferred relationships involving `DocumentConverterResult` (e.g. with `AudioConverter` and `BingSerpConverter`) actually correct?**
  _`DocumentConverterResult` has 21 INFERRED edges - model-reasoned connections that need verification._
- **Should `test_pptx.py` be split into smaller, more focused modules?**
  _Cohesion score 0.10574712643678161 - nodes in this community are weakly interconnected._