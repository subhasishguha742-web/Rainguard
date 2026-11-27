---
type: community
cohesion: 0.33
members: 6
---

# Converter Registration

**Cohesion:** 0.33 - loosely connected
**Members:** 6 nodes

## Members
- [[dot-register_converter()]] - code - markitdown/packages/markitdown/src/markitdown/_markitdown.py
- [[dot-register_page_converter()]] - code - markitdown/packages/markitdown/src/markitdown/_markitdown.py
- [[A registration of a converter with its priority and other metadata.]] - rationale - markitdown/packages/markitdown/src/markitdown/_markitdown.py
- [[ConverterRegistration]] - code - markitdown/packages/markitdown/src/markitdown/_markitdown.py
- [[DEPRECATED Use register_converter instead.]] - rationale - markitdown/packages/markitdown/src/markitdown/_markitdown.py
- [[Register a DocumentConverter with a given priority. Priorities work as follows…]] - rationale - markitdown/packages/markitdown/src/markitdown/_markitdown.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/Converter_Registration
SORT file.name ASC
```

## Connections to other communities
- 3 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 2 edges to [[_COMMUNITY_MarkItDown Conversion Result Object]]
- 1 edge to [[_COMMUNITY_ZIP File Document Extractor]]
- 1 edge to [[_COMMUNITY_EPUB and HTML Converters]]
- 1 edge to [[_COMMUNITY_DOCX OCR Inheritance Tests]]
- 1 edge to [[_COMMUNITY_PPTX OCR Inheritance Tests]]
- 1 edge to [[_COMMUNITY_XLSX OCR Inheritance Tests]]

## Top bridge nodes
- [[dot-register_converter()]] - degree 9, connects to 6 communities
- [[ConverterRegistration]] - degree 4, connects to 2 communities
- [[dot-register_page_converter()]] - degree 4, connects to 2 communities