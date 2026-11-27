---
type: community
cohesion: 1.00
members: 2
---

# Notebook BOM Handling

**Cohesion:** 1.00 - tightly connected
**Members:** 2 nodes

## Members
- [[A leading BOM must not stop the notebook from being parsed.]] - rationale - markitdown/packages/markitdown/tests/test_module_misc.py
- [[test_ipynb_with_a_utf8_bom_is_still_converted()]] - code - markitdown/packages/markitdown/tests/test_module_misc.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/Notebook_BOM_Handling
SORT file.name ASC
```

## Connections to other communities
- 1 edge to [[_COMMUNITY_Jupyter Notebook Document Converter]]
- 1 edge to [[_COMMUNITY_Converter Infrastructure Miscellaneous Tests]]

## Top bridge nodes
- [[test_ipynb_with_a_utf8_bom_is_still_converted()]] - degree 3, connects to 2 communities