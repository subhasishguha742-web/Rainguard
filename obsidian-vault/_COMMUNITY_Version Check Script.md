---
type: community
cohesion: 0.29
members: 8
---

# Version Check Script

**Cohesion:** 0.29 - loosely connected
**Members:** 8 nodes

## Members
- [[VERSION_FILES]] - code - ponytail/scripts/check-versions.js
- [[check-versions.js]] - code - ponytail/scripts/check-versions.js
- [[distinct]] - code - ponytail/scripts/check-versions.js
- [[fs]] - code - ponytail/scripts/check-versions.js
- [[path]] - code - ponytail/scripts/check-versions.js
- [[readVersion()]] - code - ponytail/scripts/check-versions.js
- [[root]] - code - ponytail/scripts/check-versions.js
- [[versions]] - code - ponytail/scripts/check-versions.js

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/Version_Check_Script
SORT file.name ASC
```

## Connections to other communities
- 2 edges to [[_COMMUNITY_ref_fs]]

## Top bridge nodes
- [[check-versions.js]] - degree 9, connects to 1 community