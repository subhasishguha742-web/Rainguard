---
type: community
cohesion: 0.24
members: 12
---

# MarkItDown Sample Plugin Implementation

**Cohesion:** 0.24 - loosely connected
**Members:** 12 nodes

## Members
- [[dot-accepts()_16]] - code - markitdown/packages/markitdown-sample-plugin/src/markitdown_sample_plugin/_plugin.py
- [[dot-convert()_20]] - code - markitdown/packages/markitdown-sample-plugin/src/markitdown_sample_plugin/_plugin.py
- [[Any_32]] - code
- [[BinaryIO_25]] - code
- [[Called during construction of MarkItDown instances to register converters…]] - rationale - markitdown/packages/markitdown-sample-plugin/src/markitdown_sample_plugin/_plugin.py
- [[Converts an RTF file in the simplest possible way.]] - rationale - markitdown/packages/markitdown-sample-plugin/src/markitdown_sample_plugin/_plugin.py
- [[RtfConverter]] - code - markitdown/packages/markitdown-sample-plugin/src/markitdown_sample_plugin/_plugin.py
- [[markitdown_sample_plugin__about__.py]] - code - markitdown/packages/markitdown-sample-plugin/src/markitdown_sample_plugin/__about__.py
- [[markitdown_sample_plugin__init__.py]] - code - markitdown/packages/markitdown-sample-plugin/src/markitdown_sample_plugin/__init__.py
- [[markitdown_sample_plugin_plugin.py]] - code - markitdown/packages/markitdown-sample-plugin/src/markitdown_sample_plugin/_plugin.py
- [[register_converters()]] - code - markitdown/packages/markitdown-sample-plugin/src/markitdown_sample_plugin/_plugin.py
- [[striprtf_striprtf]] - concept

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/MarkItDown_Sample_Plugin_Implementation
SORT file.name ASC
```

## Connections to other communities
- 2 edges to [[_COMMUNITY_Document Converter Stream Interface]]
- 2 edges to [[_COMMUNITY_MarkItDown Conversion Result Object]]
- 2 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 2 edges to [[_COMMUNITY_MarkItDown CLI Output Testing]]

## Top bridge nodes
- [[markitdown_sample_plugin_plugin.py]] - degree 6, connects to 2 communities
- [[dot-convert()_20]] - degree 5, connects to 2 communities
- [[RtfConverter]] - degree 7, connects to 1 community
- [[markitdown_sample_plugin__init__.py]] - degree 5, connects to 1 community
- [[register_converters()]] - degree 5, connects to 1 community