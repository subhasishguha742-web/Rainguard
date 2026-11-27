---
type: community
cohesion: 0.07
members: 53
---

# Outlook MSG File Conversion

**Cohesion:** 0.07 - loosely connected
**Members:** 53 nodes

## Members
- [[A CP1251 header is decoded from the declared code page, not detected. Detection…]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[A code page Python cannot decode must not lose the message either.]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[A declaration the bytes contradict must not raise, nor drop the field.]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[A non-Unicode .msg must convert like its Unicode counterpart.]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[A short CP1252 header is decoded from the declared code page. Detection reads…]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[Build a stand-in for olefile.OleFileIO serving a fixed set of streams.]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[Build a top-level message property stream declaring the given code pages. A…]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[CP1253 bytes are Greek, however little of the alphabet a header shows.]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[Code pages whose codec is not named cpCPID still have to map. Python has no…]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[Invalid Katakana must still reach detection with the original bytes.]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[Outlook MSG conversion and property encodings.]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[PT_STRING8 may be UTF-8, which the message declares as code page 65001.]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[PidTagInternetCodepage describes the body, PidTagMessageCodepage the rest.]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[Regression guard over the checked-in .msg, read through real olefile.]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[Strip terminators with declared, detected, and contradicted code pages.]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[The Unicode format must keep taking the same path as before.]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[The failure mode was scaffolding with every field dropped.]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[The same message saved in the non-Unicode format, in a declared code page.…]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[The streams Outlook writes when saving in the Unicode format.]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[Use literal wire bytes so an incorrect encoder cannot mask a decoder bug.]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[Without a declaration there is nothing to go on but the bytes.]] - rationale - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[__init__()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[_ansi_streams()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[_convert()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[_convert_result()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[_fake_olefile()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[_properties_stream()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[_unicode_streams()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[close()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[exists()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[olefile]] - concept
- [[openstream()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[parametrize_3]] - code
- [[test_ansi_message_is_not_silently_empty()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_ansi_message_keeps_headers_and_body()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_ansi_terminators_are_removed()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_ansi_terminators_are_removed_without_a_detected_charset()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_codepage_needing_a_codec_alias_is_honored()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_declared_codepage_decodes_cyrillic_headers()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_declared_codepage_decodes_short_latin_headers()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_empty_ansi_properties_are_omitted()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_greek_codepage_is_honored()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_internet_codepage_decodes_the_body()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_invalid_japanese_bytes_fall_back_to_detection()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_japanese_codepages_decode_without_detection()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_japanese_internet_codepage_decodes_body()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_missing_codepage_falls_back_to_detection()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_outlook_msg.py]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_real_unicode_fixture_still_converts()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_undecodable_bytes_fall_back_to_detection()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_unicode_message_is_unaffected()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_unsupported_codepage_falls_back_to_detection()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py
- [[test_utf8_codepage_is_honored()]] - code - markitdown/packages/markitdown/tests/test_outlook_msg.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/Outlook_MSG_File_Conversion
SORT file.name ASC
```

## Connections to other communities
- 3 edges to [[_COMMUNITY_DOCX OCR Converter Testing]]
- 2 edges to [[_COMMUNITY_RSS and Atom Feed Conversion]]
- 2 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 1 edge to [[_COMMUNITY_MarkItDown Conversion Result Object]]
- 1 edge to [[_COMMUNITY_Outlook MSG File Converter]]
- 1 edge to [[_COMMUNITY_MarkItDown CLI Output Testing]]
- 1 edge to [[_COMMUNITY_main]]

## Top bridge nodes
- [[test_outlook_msg.py]] - degree 33, connects to 5 communities
- [[_convert_result()]] - degree 12, connects to 3 communities
- [[_properties_stream()]] - degree 15, connects to 1 community
- [[olefile]] - degree 2, connects to 1 community