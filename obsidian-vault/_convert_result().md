---
source_file: "markitdown/packages/markitdown/tests/test_outlook_msg.py"
type: "code"
community: "Outlook MSG File Conversion"
location: "L116"
tags:
  - graphify/code
  - graphify/EXTRACTED
  - community/Outlook_MSG_File_Conversion
---

# _convert_result()

## Connections
- [[DocumentConverterResult]] - `references` [EXTRACTED]
- [[OutlookMsgConverter]] - `uses` [INFERRED]
- [[_convert()]] - `calls` [EXTRACTED]
- [[_fake_olefile()]] - `calls` [EXTRACTED]
- [[io]] - `calls` [EXTRACTED]
- [[test_ansi_terminators_are_removed()]] - `calls` [EXTRACTED]
- [[test_ansi_terminators_are_removed_without_a_detected_charset()]] - `calls` [EXTRACTED]
- [[test_empty_ansi_properties_are_omitted()]] - `calls` [EXTRACTED]
- [[test_invalid_japanese_bytes_fall_back_to_detection()]] - `calls` [EXTRACTED]
- [[test_japanese_codepages_decode_without_detection()]] - `calls` [EXTRACTED]
- [[test_japanese_internet_codepage_decodes_body()]] - `calls` [EXTRACTED]
- [[test_outlook_msg.py]] - `contains` [EXTRACTED]

#graphify/code #graphify/EXTRACTED #community/Outlook_MSG_File_Conversion