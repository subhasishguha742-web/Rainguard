---
type: community
cohesion: 0.22
members: 9
---

# _latex

**Cohesion:** 0.22 - loosely connected
**Members:** 9 nodes

## Members
- [[A whole expression must come out as plain ASCII LaTeX.]] - rationale - markitdown/packages/markitdown/tests/test_docx.py
- [[Normalize the full alphabet, including U+210E (italic small h).]] - rationale - markitdown/packages/markitdown/tests/test_docx.py
- [[The three arrow accents share one naming scheme; none may be misspelled.]] - rationale - markitdown/packages/markitdown/tests/test_docx.py
- [[_accent_latex()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[_latex()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[_run_latex()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_arrow_accents_are_consistent()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_math_italic_expression_is_fully_normalized()]] - code - markitdown/packages/markitdown/tests/test_docx.py
- [[test_math_italic_latin_alphabet_is_complete()]] - code - markitdown/packages/markitdown/tests/test_docx.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/_latex
SORT file.name ASC
```

## Connections to other communities
- 6 edges to [[_COMMUNITY_DOCX Math and Style Parsing]]
- 1 edge to [[_COMMUNITY_load_string]]

## Top bridge nodes
- [[_latex()]] - degree 4, connects to 2 communities
- [[_run_latex()]] - degree 4, connects to 1 community
- [[_accent_latex()]] - degree 3, connects to 1 community
- [[test_arrow_accents_are_consistent()]] - degree 3, connects to 1 community
- [[test_math_italic_expression_is_fully_normalized()]] - degree 3, connects to 1 community