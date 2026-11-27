---
type: community
cohesion: 0.12
members: 20
---

# ZIP Archive Conversion Testing

**Cohesion:** 0.12 - loosely connected
**Members:** 20 nodes

## Members
- [[dot-__init__()_18]] - code - markitdown/packages/markitdown/tests/test_zip.py
- [[dot-accepts()_13]] - code - markitdown/packages/markitdown/tests/test_zip.py
- [[dot-convert()_16]] - code - markitdown/packages/markitdown/tests/test_zip.py
- [[A DOCX member converts via the DOCX converter, archive URL or not. Regression…]] - rationale - markitdown/packages/markitdown/tests/test_zip.py
- [[A ZIP-based member (docx) must not be unpacked as a nested archive.]] - rationale - markitdown/packages/markitdown/tests/test_zip.py
- [[Any_25]] - code
- [[BinaryIO_21]] - code
- [[Regression test ZipConverter must not render the literal string 'None' in the…]] - rationale - markitdown/packages/markitdown/tests/test_zip.py
- [[Same-named ZIP entries must retain their own content and archive order.]] - rationale - markitdown/packages/markitdown/tests/test_zip.py
- [[The archive's own extensionurl must not override a member's.]] - rationale - markitdown/packages/markitdown/tests/test_zip.py
- [[ZIP conversion and forwarding options to nested converters.]] - rationale - markitdown/packages/markitdown/tests/test_zip.py
- [[_RecordingConverter]] - code - markitdown/packages/markitdown/tests/test_zip.py
- [[parametrize_19]] - code
- [[test_zip.py]] - code - markitdown/packages/markitdown/tests/test_zip.py
- [[test_zip_does_not_forward_outer_file_metadata()]] - code - markitdown/packages/markitdown/tests/test_zip.py
- [[test_zip_duplicate_filenames_preserve_each_entry()]] - code - markitdown/packages/markitdown/tests/test_zip.py
- [[test_zip_forwards_kwargs_to_nested_converters()]] - code - markitdown/packages/markitdown/tests/test_zip.py
- [[test_zip_member_docx_converts_as_docx()]] - code - markitdown/packages/markitdown/tests/test_zip.py
- [[test_zip_member_reaches_its_own_converter()]] - code - markitdown/packages/markitdown/tests/test_zip.py
- [[test_zip_stream_no_filename_header()]] - code - markitdown/packages/markitdown/tests/test_zip.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/ZIP_Archive_Conversion_Testing
SORT file.name ASC
```

## Connections to other communities
- 6 edges to [[_COMMUNITY_RSS and Atom Feed Conversion]]
- 3 edges to [[_COMMUNITY_ZIP File Document Extractor]]
- 3 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 2 edges to [[_COMMUNITY_Document Converter Stream Interface]]
- 2 edges to [[_COMMUNITY_DOCX OCR Converter Testing]]
- 1 edge to [[_COMMUNITY_MarkItDown Conversion Result Object]]
- 1 edge to [[_COMMUNITY_MarkItDown CLI Output Testing]]

## Top bridge nodes
- [[test_zip.py]] - degree 14, connects to 5 communities
- [[dot-convert()_16]] - degree 5, connects to 2 communities
- [[test_zip_does_not_forward_outer_file_metadata()]] - degree 5, connects to 2 communities
- [[test_zip_duplicate_filenames_preserve_each_entry()]] - degree 4, connects to 2 communities
- [[test_zip_forwards_kwargs_to_nested_converters()]] - degree 4, connects to 2 communities