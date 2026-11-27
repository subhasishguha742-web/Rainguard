---
type: community
cohesion: 0.14
members: 16
---

# File URI Path Conversion

**Cohesion:** 0.14 - loosely connected
**Members:** 16 nodes

## Members
- [[Convert a file URI to a path, rejecting UNC and Windows device paths.]] - rationale - markitdown/packages/markitdown/src/markitdown/_uri_utils.py
- [[Path_41]] - code
- [[Recognize Windows UNC and device namespace prefixes on any platform.]] - rationale - markitdown/packages/markitdown/src/markitdown/_uri_utils.py
- [[_is_unc_or_device_path()]] - code - markitdown/packages/markitdown/src/markitdown/_uri_utils.py
- [[file_uri_to_path()]] - code - markitdown/packages/markitdown/src/markitdown/_uri_utils.py
- [[ntpath]] - concept
- [[parametrize_24]] - code
- [[test_convert_case_insensitive_uri_schemes()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_convert_rejects_remote_file_uri_before_file_access()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_file_uri_rejects_unc_after_conversion()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_file_uri_rejects_unc_or_device_path()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_file_uri_with_percent_encoded_windows_drive()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_file_uris()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_local_file_uri_conversion()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_other_charset_samples_are_unchanged()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_resolved_path_validation()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/File_URI_Path_Conversion
SORT file.name ASC
```

## Connections to other communities
- 10 edges to [[_COMMUNITY_Converter Infrastructure Miscellaneous Tests]]
- 6 edges to [[_COMMUNITY_MarkItDown Conversion Result Object]]
- 4 edges to [[_COMMUNITY_ExifTool Path Discovery Tests]]
- 3 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 2 edges to [[_COMMUNITY_skipif]]
- 1 edge to [[_COMMUNITY_ZIP File Document Extractor]]
- 1 edge to [[_COMMUNITY_MarkItDown Local Conversion Testing]]

## Top bridge nodes
- [[file_uri_to_path()]] - degree 12, connects to 4 communities
- [[parametrize_24]] - degree 10, connects to 4 communities
- [[test_local_file_uri_conversion()]] - degree 5, connects to 2 communities
- [[test_convert_case_insensitive_uri_schemes()]] - degree 3, connects to 2 communities
- [[test_convert_rejects_remote_file_uri_before_file_access()]] - degree 3, connects to 2 communities