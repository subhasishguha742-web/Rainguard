---
type: community
cohesion: 0.13
members: 50
---

# Base Document Converter Infrastructure

**Cohesion:** 0.13 - loosely connected
**Members:** 50 nodes

## Members
- [[Abstract superclass of all DocumentConverters.]] - rationale - markitdown/packages/markitdown/src/markitdown/_base_converter.py
- [[Anything with content type textplain]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_plain_text_converter.py
- [[BinaryIO_19]] - code
- [[DocumentConverter]] - code - markitdown/packages/markitdown/src/markitdown/_base_converter.py
- [[PlainTextConverter]] - code - markitdown/packages/markitdown/src/markitdown/converters/_plain_text_converter.py
- [[Read spreadsheet drawing images without reloading or resaving the workbook.]] - rationale - markitdown/packages/markitdown/src/markitdown/converter_utils/_xlsx_images.py
- [[Shared validation for Office image-rendering hooks.]] - rationale - markitdown/packages/markitdown/src/markitdown/converter_utils/_image.py
- [[ZipFile]] - code
- [[_audio_converter.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/_audio_converter.py
- [[_base_converter.py]] - code - markitdown/packages/markitdown/src/markitdown/_base_converter.py
- [[_bing_serp_converter.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/_bing_serp_converter.py
- [[_csv_converter.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/_csv_converter.py
- [[_docx_converter.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/_docx_converter.py
- [[_epub_converter.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/_epub_converter.py
- [[_html_converter.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/_html_converter.py
- [[_image.py]] - code - markitdown/packages/markitdown/src/markitdown/converter_utils/_image.py
- [[_image_converter.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/_image_converter.py
- [[_ipynb_converter.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/_ipynb_converter.py
- [[_llm_caption.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/_llm_caption.py
- [[_markdownify.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/_markdownify.py
- [[_outlook_msg_converter.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/_outlook_msg_converter.py
- [[_pdf_converter.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/_pdf_converter.py
- [[_plain_text_converter.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/_plain_text_converter.py
- [[_pptx_converter.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/_pptx_converter.py
- [[_relationships()]] - code - markitdown/packages/markitdown/src/markitdown/converter_utils/_xlsx_images.py
- [[_rss_converter.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/_rss_converter.py
- [[_stream_info.py]] - code - markitdown/packages/markitdown/src/markitdown/_stream_info.py
- [[_test_vectors.py]] - code - markitdown/packages/markitdown/tests/_test_vectors.py
- [[_uri_utils.py]] - code - markitdown/packages/markitdown/src/markitdown/_uri_utils.py
- [[_wikipedia_converter.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/_wikipedia_converter.py
- [[_xlsx_images.py]] - code - markitdown/packages/markitdown/src/markitdown/converter_utils/_xlsx_images.py
- [[_youtube_converter.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/_youtube_converter.py
- [[base64]] - concept
- [[binascii]] - concept
- [[bs4]] - concept
- [[charset_normalizer]] - concept
- [[converters__init__.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/__init__.py
- [[csv]] - concept
- [[dataclasses]] - concept
- [[defusedxml]] - concept
- [[llm_caption()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_llm_caption.py
- [[mimetypes]] - concept
- [[parse_data_uri()]] - code - markitdown/packages/markitdown/src/markitdown/_uri_utils.py
- [[posixpath]] - concept
- [[re]] - concept
- [[typing]] - concept
- [[urllib_parse]] - concept
- [[warnings]] - concept
- [[xml_dom_minidom]] - concept
- [[youtube_transcript_api]] - concept

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/Base_Document_Converter_Infrastructure
SORT file.name ASC
```

## Connections to other communities
- 42 edges to [[_COMMUNITY_ZIP File Document Extractor]]
- 41 edges to [[_COMMUNITY_Document Converter Stream Interface]]
- 21 edges to [[_COMMUNITY_MarkItDown OCR Service Plugin]]
- 19 edges to [[_COMMUNITY_MarkItDown Conversion Result Object]]
- 11 edges to [[_COMMUNITY_HTML Element Markdown Conversion]]
- 11 edges to [[_COMMUNITY__images.py]]
- 11 edges to [[_COMMUNITY_ExifTool Image Metadata Extraction]]
- 10 edges to [[_COMMUNITY_Azure Document Intelligence Converter]]
- 10 edges to [[_COMMUNITY_EPUB and HTML Converters]]
- 9 edges to [[_COMMUNITY_XLSX Image Conversion Testing]]
- 9 edges to [[_COMMUNITY_LLM Benchmark Completeness Evaluation]]
- 7 edges to [[_COMMUNITY__cu_converter.py]]
- 7 edges to [[_COMMUNITY_RSS and Atom Feed Conversion]]
- 6 edges to [[_COMMUNITY_PDF Document Converter Logic]]
- 6 edges to [[_COMMUNITY_MarkItDown CLI Output Testing]]
- 6 edges to [[_COMMUNITY_DOCX Math and Style Parsing]]
- 5 edges to [[_COMMUNITY_CSV Document Converter]]
- 5 edges to [[_COMMUNITY_main]]
- 4 edges to [[_COMMUNITY_PPTX Presentation Document Converter]]
- 4 edges to [[_COMMUNITY_URI and Data Stream Testing]]
- 4 edges to [[_COMMUNITY_test_pptx.py]]
- 4 edges to [[_COMMUNITY_XLSX OCR Inheritance Tests]]
- 4 edges to [[_COMMUNITY_PPTX OCR Inheritance Tests]]
- 4 edges to [[_COMMUNITY_DOCX OCR Inheritance Tests]]
- 3 edges to [[_COMMUNITY_Wikipedia Converter]]
- 3 edges to [[_COMMUNITY_Converter Registration]]
- 3 edges to [[_COMMUNITY_BingSerpConverter]]
- 3 edges to [[_COMMUNITY_AudioConverter]]
- 3 edges to [[_COMMUNITY_Jupyter Notebook Document Converter]]
- 3 edges to [[_COMMUNITY_Outlook MSG File Converter]]
- 3 edges to [[_COMMUNITY_YouTube Helper Utilities]]
- 3 edges to [[_COMMUNITY_ZIP Archive Conversion Testing]]
- 3 edges to [[_COMMUNITY_Converter Infrastructure Miscellaneous Tests]]
- 3 edges to [[_COMMUNITY_File URI Path Conversion]]
- 3 edges to [[_COMMUNITY_HTML Wikipedia Page Parsing]]
- 3 edges to [[_COMMUNITY_DOCX OCR Converter Testing]]
- 2 edges to [[_COMMUNITY_MarkItDown Sample Plugin Implementation]]
- 2 edges to [[_COMMUNITY_dot-convert]]
- 2 edges to [[_COMMUNITY_DocxConverter]]
- 2 edges to [[_COMMUNITY_Benchmark Code Analysis Execution]]
- 2 edges to [[_COMMUNITY_Outlook MSG File Conversion]]
- 2 edges to [[_COMMUNITY_test_pdf.py]]
- 2 edges to [[_COMMUNITY_PPTX OCR Converter Testing]]
- 2 edges to [[_COMMUNITY_Document Intelligence YAML Conversion]]
- 2 edges to [[_COMMUNITY_EPUB Conversion Unit Testing]]
- 2 edges to [[_COMMUNITY_Ponytail Python Plugin Module]]
- 1 edge to [[_COMMUNITY_Content Understanding File Types]]
- 1 edge to [[_COMMUNITY_Markdown Table Formatting]]
- 1 edge to [[_COMMUNITY_MarkItDown MCP Server Protocol]]
- 1 edge to [[_COMMUNITY_Dynamic Module Import Utilities]]
- 1 edge to [[_COMMUNITY_OMML Math to LaTeX Translation]]
- 1 edge to [[_COMMUNITY_PDF OCR Conversion Testing]]
- 1 edge to [[_COMMUNITY_XLSX OCR Conversion Testing]]

## Top bridge nodes
- [[converters__init__.py]] - degree 57, connects to 30 communities
- [[typing]] - degree 56, connects to 22 communities
- [[DocumentConverter]] - degree 49, connects to 21 communities
- [[_pptx_converter.py]] - degree 23, connects to 11 communities
- [[re]] - degree 23, connects to 10 communities