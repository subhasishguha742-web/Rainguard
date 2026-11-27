---
type: community
cohesion: 0.14
members: 22
---

# EPUB Conversion Unit Testing

**Cohesion:** 0.14 - loosely connected
**Members:** 22 nodes

## Members
- [[A space in a filename arrives percent-encoded in the manifest href.]] - rationale - markitdown/packages/markitdown/tests/test_epub.py
- [[An archive storing the encoded name verbatim keeps working.]] - rationale - markitdown/packages/markitdown/tests/test_epub.py
- [[Assemble a minimal EPUB from manifest entries and ZIP member names.]] - rationale - markitdown/packages/markitdown/tests/test_epub.py
- [[BytesIO_5]] - code
- [[EPUB chapters must be converted with the options the caller passed.]] - rationale - markitdown/packages/markitdown/tests/test_epub.py
- [[EPUB conversion, archive paths, metadata, and embedded images.]] - rationale - markitdown/packages/markitdown/tests/test_epub.py
- [[Hrefs may point outside the OPF's own directory.]] - rationale - markitdown/packages/markitdown/tests/test_epub.py
- [[Non-ASCII filenames are percent-encoded UTF-8 in the manifest href.]] - rationale - markitdown/packages/markitdown/tests/test_epub.py
- [[The rest of the conversion must not move.]] - rationale - markitdown/packages/markitdown/tests/test_epub.py
- [[Without the option, the default truncation must still apply.]] - rationale - markitdown/packages/markitdown/tests/test_epub.py
- [[_build_epub()]] - code - markitdown/packages/markitdown/tests/test_epub.py
- [[_build_epub_with_data_uri()]] - code - markitdown/packages/markitdown/tests/test_epub.py
- [[_convert()_7]] - code - markitdown/packages/markitdown/tests/test_epub.py
- [[test_epub.py]] - code - markitdown/packages/markitdown/tests/test_epub.py
- [[test_epub_honors_keep_data_uris()]] - code - markitdown/packages/markitdown/tests/test_epub.py
- [[test_epub_metadata_and_text_are_unchanged()]] - code - markitdown/packages/markitdown/tests/test_epub.py
- [[test_epub_metadata_nodevalue()]] - code - markitdown/packages/markitdown/tests/test_epub.py
- [[test_epub_truncates_data_uris_by_default()]] - code - markitdown/packages/markitdown/tests/test_epub.py
- [[test_literally_encoded_zip_entry_still_resolves()]] - code - markitdown/packages/markitdown/tests/test_epub.py
- [[test_non_ascii_percent_encoded_href_resolves()]] - code - markitdown/packages/markitdown/tests/test_epub.py
- [[test_parent_relative_href_resolves()]] - code - markitdown/packages/markitdown/tests/test_epub.py
- [[test_percent_encoded_href_resolves_to_zip_entry()]] - code - markitdown/packages/markitdown/tests/test_epub.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/EPUB_Conversion_Unit_Testing
SORT file.name ASC
```

## Connections to other communities
- 6 edges to [[_COMMUNITY_RSS and Atom Feed Conversion]]
- 2 edges to [[_COMMUNITY_EPUB and HTML Converters]]
- 2 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 1 edge to [[_COMMUNITY_DOCX OCR Converter Testing]]

## Top bridge nodes
- [[test_epub.py]] - degree 16, connects to 3 communities
- [[_build_epub()]] - degree 8, connects to 1 community
- [[_convert()_7]] - degree 7, connects to 1 community
- [[_build_epub_with_data_uri()]] - degree 5, connects to 1 community
- [[test_epub_honors_keep_data_uris()]] - degree 4, connects to 1 community