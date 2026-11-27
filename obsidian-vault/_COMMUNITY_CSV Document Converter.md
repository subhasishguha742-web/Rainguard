---
type: community
cohesion: 0.22
members: 11
---

# CSV Document Converter

**Cohesion:** 0.22 - loosely connected
**Members:** 11 nodes

## Members
- [[dot-__init__()_29]] - code - markitdown/packages/markitdown/src/markitdown/converters/_csv_converter.py
- [[dot-accepts()_21]] - code - markitdown/packages/markitdown/src/markitdown/converters/_csv_converter.py
- [[dot-convert()_25]] - code - markitdown/packages/markitdown/src/markitdown/converters/_csv_converter.py
- [[Any_42]] - code
- [[BinaryIO_33]] - code
- [[Converts CSV files to Markdown tables.]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_csv_converter.py
- [[CsvConverter]] - code - markitdown/packages/markitdown/src/markitdown/converters/_csv_converter.py
- [[Remove empty rows from the beginning and end, and immediately after the header.…]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_csv_converter.py
- [[_escape_table_cell()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_csv_converter.py
- [[_trim_outer_blank_rows()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_csv_converter.py
- [[rEscape a CSV value so it is safe inside a Markdown table cell. A pipe is a…]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_csv_converter.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/CSV_Document_Converter
SORT file.name ASC
```

## Connections to other communities
- 5 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 3 edges to [[_COMMUNITY_Document Converter Stream Interface]]
- 2 edges to [[_COMMUNITY_MarkItDown Conversion Result Object]]
- 1 edge to [[_COMMUNITY_EPUB and HTML Converters]]
- 1 edge to [[_COMMUNITY_ZIP File Document Extractor]]

## Top bridge nodes
- [[CsvConverter]] - degree 11, connects to 5 communities
- [[dot-convert()_25]] - degree 7, connects to 2 communities
- [[dot-accepts()_21]] - degree 4, connects to 1 community
- [[_escape_table_cell()]] - degree 3, connects to 1 community
- [[_trim_outer_blank_rows()]] - degree 3, connects to 1 community