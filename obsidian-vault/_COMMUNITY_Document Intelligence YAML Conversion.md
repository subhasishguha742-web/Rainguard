---
type: community
cohesion: 0.06
members: 58
---

# Document Intelligence YAML Conversion

**Cohesion:** 0.06 - loosely connected
**Members:** 58 nodes

## Members
- [[A SimpleNamespace with all DocumentField value_ attrs defaulting to None.]] - rationale - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[Build a YAML front matter block from ``AnalyzeResult.documents.fields``.…]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[Build a converter without calling __init__ (no real DI client).]] - rationale - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[Default model_id preserves existing behavior.]] - rationale - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[Extract a serializable Python value from a Document Intelligence DocumentField.…]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[MarkItDown(...) should forward Document Intelligence configuration.]] - rationale - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[Minimal YAML emitter for scalars, lists, and dicts of scalarslistsdicts.]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[The default api_version must defer to the Document Intelligence SDK.]] - rationale - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[Unit tests for the DocumentIntelligenceConverter improvements. These tests…]] - rationale - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[User agent should start with 'markitdown-docintel'.]] - rationale - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[Without overrides, convert() calls begin_analyze_document with prebuilt-layout.]] - rationale - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[__init__ should pass user_agent without overriding the SDK API version.]] - rationale - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[__init__()_1]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[_bare_converter()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[_field_value()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[_fields_to_front_matter()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[_mock_field()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[_yaml_dump()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[azure_ai_documentintelligence_models]] - concept
- [[datetime]] - concept
- [[parametrize_10]] - code
- [[test_client_constructed_with_user_agent_and_sdk_default_api_version()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_convert_no_front_matter_when_no_documents()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_convert_prepends_front_matter_when_fields_present()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_convert_uses_default_model_id()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_convert_uses_overridden_model_id()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_default_api_version_uses_sdk_default()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_default_model_id()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_docintel_converter.py]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_empty_features_disable_all_addons()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_empty_selection_group_does_not_fall_back_to_content()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_explicit_features_are_copied()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_explicit_features_are_not_sent_for_office_types()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_field_value_array_of_scalars()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_field_value_currency()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_field_value_falls_back_to_content()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_field_value_typed_scalars()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_fields_to_front_matter_basic()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_fields_to_front_matter_empty_when_no_documents()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_fields_to_front_matter_empty_when_no_fields()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_fields_to_front_matter_omits_model_id_when_not_provided()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_fields_with_special_chars_are_quoted()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_front_matter_floats_round_trip()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_front_matter_preserves_empty_document_positions()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_front_matter_preserves_separate_documents()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_front_matter_string_keys_and_values_round_trip()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_markitdown_forwards_docintel_kwargs()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_no_features_are_enabled_by_default()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_query_fields_adds_feature_for_ocr_types()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_query_fields_extend_explicit_features_without_mutating_them()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_query_fields_not_passed_for_office_types()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_query_fields_passed_to_begin_analyze_document_for_pdf()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_query_fields_skipped_for_office_types()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_selection_group_preserves_selected_values_in_front_matter()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_user_agent_string_format()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[test_yaml_dump_nested_dict()]] - code - markitdown/packages/markitdown/tests/test_docintel_converter.py
- [[unittest]] - concept
- [[yaml]] - concept

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/Document_Intelligence_YAML_Conversion
SORT file.name ASC
```

## Connections to other communities
- 16 edges to [[_COMMUNITY_Azure Document Intelligence Converter]]
- 13 edges to [[_COMMUNITY_Document Converter Stream Interface]]
- 2 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 1 edge to [[_COMMUNITY_Benchmark Code Analysis Execution]]
- 1 edge to [[_COMMUNITY_DOCX OCR Converter Testing]]
- 1 edge to [[_COMMUNITY_RSS and Atom Feed Conversion]]
- 1 edge to [[_COMMUNITY_main]]

## Top bridge nodes
- [[test_docintel_converter.py]] - degree 47, connects to 5 communities
- [[datetime]] - degree 3, connects to 2 communities
- [[_bare_converter()]] - degree 17, connects to 1 community
- [[_fields_to_front_matter()]] - degree 16, connects to 1 community
- [[_field_value()]] - degree 12, connects to 1 community