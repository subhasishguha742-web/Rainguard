---
type: community
cohesion: 0.11
members: 30
---

# Azure Document Intelligence Converter

**Cohesion:** 0.11 - loosely connected
**Members:** 30 nodes

## Members
- [[TODO currently, there is a bug in the document intelligence SDK with…]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[dot-__init__()_11]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[dot-_analysis_features()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[dot-accepts()_8]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[dot-convert()_9]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[AnalyzeDocumentRequest]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[AnalyzeResult]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[Any_10]] - code
- [[AzureKeyCredential]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[BinaryIO_11]] - code
- [[DefaultAzureCredential]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[DocumentAnalysisFeature]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[DocumentIntelligenceClient]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[DocumentIntelligenceConverter]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[DocumentIntelligenceFileType]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[Enum]] - code
- [[Enum of file types supported by the Document Intelligence Converter.]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[Get the MIME type prefixes for the given file types.]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[Get the file extensions for the given file types.]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[Helper needed to determine which analysis features to use. Certain document…]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[Initialize the DocumentIntelligenceConverter. Args endpoint (str) The…]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[Render a scalar value as a YAML string.]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[Specialized DocumentConverter that uses Document Intelligence to extract text…]] - rationale - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[TokenCredential]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[_doc_intel_converter.py]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[_get_file_extensions()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[_get_mime_type_prefixes()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[_yaml_scalar()]] - code - markitdown/packages/markitdown/src/markitdown/converters/_doc_intel_converter.py
- [[azure_ai_documentintelligence]] - concept
- [[str]] - code

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/Azure_Document_Intelligence_Converter
SORT file.name ASC
```

## Connections to other communities
- 16 edges to [[_COMMUNITY_Document Intelligence YAML Conversion]]
- 10 edges to [[_COMMUNITY_Base Document Converter Infrastructure]]
- 6 edges to [[_COMMUNITY_ZIP File Document Extractor]]
- 6 edges to [[_COMMUNITY_Document Intelligence Tests]]
- 5 edges to [[_COMMUNITY_Document Converter Stream Interface]]
- 3 edges to [[_COMMUNITY_MarkItDown Conversion Result Object]]
- 2 edges to [[_COMMUNITY__cu_converter.py]]
- 1 edge to [[_COMMUNITY_EPUB and HTML Converters]]
- 1 edge to [[_COMMUNITY_LLM Benchmark Completeness Evaluation]]
- 1 edge to [[_COMMUNITY_MarkItDown CLI Output Testing]]

## Top bridge nodes
- [[_doc_intel_converter.py]] - degree 37, connects to 9 communities
- [[DocumentIntelligenceConverter]] - degree 20, connects to 7 communities
- [[DocumentIntelligenceFileType]] - degree 11, connects to 3 communities
- [[dot-convert()_9]] - degree 8, connects to 3 communities
- [[_yaml_scalar()]] - degree 5, connects to 2 communities