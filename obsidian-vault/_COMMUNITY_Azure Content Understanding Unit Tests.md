---
type: community
cohesion: 0.18
members: 11
---

# Azure Content Understanding Unit Tests

**Cohesion:** 0.18 - loosely connected
**Members:** 11 nodes

## Members
- [[dot-test_cu_registered_before_docintel()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[dot-test_missing_deps_message()]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[Content Understanding routing, conversion, and registration.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Converter construction should surface the optional install hint.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Test that CU converter is registered with higher priority than Doc Intel.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[Test that MissingDependencyException is raised when CU SDK is not installed.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[TestMissingDependency]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[TestRegistrationPriority]] - code - markitdown/packages/markitdown/tests/test_cu.py
- [[When both endpoints are provided, CU should appear before Doc Intel.]] - rationale - markitdown/packages/markitdown/tests/test_cu.py
- [[azure_ai_contentunderstanding_models]] - concept
- [[test_cu.py]] - code - markitdown/packages/markitdown/tests/test_cu.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/Azure_Content_Understanding_Unit_Tests
SORT file.name ASC
```

## Connections to other communities
- 5 edges to [[_COMMUNITY__cu_converter.py]]
- 4 edges to [[_COMMUNITY_Analyzer Modality Routing Tests]]
- 1 edge to [[_COMMUNITY_Document Conversion Tests]]
- 1 edge to [[_COMMUNITY_MarkItDown Conversion Result Object]]
- 1 edge to [[_COMMUNITY_ZIP File Document Extractor]]
- 1 edge to [[_COMMUNITY_Analyzer Modality Resolution Testing]]
- 1 edge to [[_COMMUNITY_Content Understanding File Types]]
- 1 edge to [[_COMMUNITY_Content Understanding File Detection]]
- 1 edge to [[_COMMUNITY_File Type Modality Mapping]]
- 1 edge to [[_COMMUNITY_RSS and Atom Feed Conversion]]
- 1 edge to [[_COMMUNITY_DOCX OCR Converter Testing]]
- 1 edge to [[_COMMUNITY_main]]

## Top bridge nodes
- [[test_cu.py]] - degree 18, connects to 10 communities
- [[TestMissingDependency]] - degree 5, connects to 2 communities
- [[TestRegistrationPriority]] - degree 4, connects to 1 community
- [[dot-test_missing_deps_message()]] - degree 3, connects to 1 community
- [[dot-test_cu_registered_before_docintel()]] - degree 3, connects to 1 community