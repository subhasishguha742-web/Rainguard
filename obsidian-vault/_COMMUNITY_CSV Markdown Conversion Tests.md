---
type: community
cohesion: 0.15
members: 25
---

# CSV Markdown Conversion Tests

**Cohesion:** 0.15 - loosely connected
**Members:** 25 nodes

## Members
- [[CSV conversion, escaping, blank rows, and line endings.]] - rationale - markitdown/packages/markitdown/tests/test_csv.py
- [[_convert_csv()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[converter()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[fixture_4]] - code
- [[parametrize_12]] - code
- [[test_csv.py]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_all_blank_input_returns_empty_markdown()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_backslash_without_a_pipe_is_left_alone()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_blank_lines_between_rows_are_kept()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_carriage_returns_in_quoted_cell_collapse_to_spaces()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_leading_blank_line_does_not_destroy_the_table()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_long_backslash_runs()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_long_blank_runs()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_newline_in_quoted_cell_does_not_split_the_row()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_pipe_in_cell_is_escaped()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_pipe_in_header_is_escaped()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_pipe_preceded_by_backslash_is_still_escaped()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_pipe_preceded_by_two_backslashes_is_still_escaped()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_plain_values_are_unchanged()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_quoted_line_break_stays_inside_its_cell()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_record_separators_produce_a_table()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_table_matches_widest_row()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_trailing_blank_lines_are_skipped()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_utf8_bom_is_stripped_from_the_header()]] - code - markitdown/packages/markitdown/tests/test_csv.py
- [[test_csv_utf8_bom_is_stripped_when_charset_is_known()]] - code - markitdown/packages/markitdown/tests/test_csv.py

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/CSV_Markdown_Conversion_Tests
SORT file.name ASC
```

## Connections to other communities
- 5 edges to [[_COMMUNITY_RSS and Atom Feed Conversion]]
- 3 edges to [[_COMMUNITY_MarkItDown Conversion Result Object]]
- 1 edge to [[_COMMUNITY_DOCX OCR Converter Testing]]

## Top bridge nodes
- [[test_csv.py]] - degree 24, connects to 2 communities
- [[test_csv_quoted_line_break_stays_inside_its_cell()]] - degree 4, connects to 2 communities
- [[test_csv_record_separators_produce_a_table()]] - degree 4, connects to 2 communities
- [[_convert_csv()]] - degree 18, connects to 1 community
- [[converter()]] - degree 3, connects to 1 community