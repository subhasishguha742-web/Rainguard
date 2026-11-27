---
type: community
cohesion: 0.38
members: 7
---

# Wikipedia Converter

**Cohesion:** 0.38 - loosely connected
**Members:** 7 nodes

## Members
- [[dot-accepts()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_wikipedia_converter.py
- [[dot-convert()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_wikipedia_converter.py
- [[Any]] - code
- [[BinaryIO]] - code
- [[Handle Wikipedia pages separately, focusing only on the main document content.]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_wikipedia_converter.py
- [[Make sure we're dealing with HTML content from Wikipedia.]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_wikipedia_converter.py
- [[WikipediaConverter]] - code - markitdown/packages/markitdown/src/markitdown/converters/_wikipedia_converter.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/Wikipedia_Converter
SORT file.name ASC
```

## Connections to other communities
- 3 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 3 edges to [[_COMMUNITY_Document Converter Stream Interface]]
- 2 edges to [[_COMMUNITY_MarkItDown Conversion Result Object]]
- 1 edge to [[_COMMUNITY_EPUB and HTML Converters]]
- 1 edge to [[_COMMUNITY_ZIP File Document Extractor]]
- 1 edge to [[_COMMUNITY_HTML Element Markdown Conversion]]

## Top bridge nodes
- [[WikipediaConverter]] - degree 10, connects to 5 communities
- [[dot-convert()]] - degree 6, connects to 3 communities
- [[dot-accepts()]] - degree 5, connects to 1 community