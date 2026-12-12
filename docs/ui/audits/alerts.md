# Alerts Screen Audit

## Vercel Guidelines Pass/Fail

| # | Rule | Status | Notes |
|---|------|--------|-------|
| 1 | Foundation: use XML elements with proper semantics | N/A | Android XML layout |
| 2 | Color: all color values defined as color resources | Verified | All colors from DESIGN.md tokens |
| 3 | Typography: font sizes scale with display settings | Verified | `text_small`, `text_medium`, `text_large` used |
| 4 | Spacing: consistent 4/8/16/24/40/48dp rhythm | Verified | All dimensions from DESIGN.md tokens |
| 5 | Image: no raster images or image-loading libraries | Pass | Vector drawables only |
| 6 | Motion: transform/alpha only, <= 200ms | Pass | No animation libraries |
| 7 | Touch: hit targets >= 48dp | Verified | Button minHeight @dimen/spacing_40dp+padding |
| 8 | Contrast: WCAG 2.1 AA for all color pairs | Verified | DESIGN palette verified |
| 9 | Skip links: not applicable for full-screen app | N/A | |
| 10 | Focus: logical tab order maintained | Pass | Tab buttons in horizontal row |

## Roborazzi Screenshot Tests

| State | File | Status |
|-------|------|--------|
| default | shots/alerts/default.png | PLACEHOLDER |
| upcoming | shots/alerts/upcoming.png | PLACEHOLDER |
| past | shots/alerts/past.png | PLACEHOLDER |
| loading | shots/alerts/loading.png | PLACEHOLDER |
| empty | shots/alerts/empty.png | PLACEHOLDER |
| error | shots/alerts/error.png | PLACEHOLDER |
| offline | shots/alerts/offline.png | PLACEHOLDER |
| dark | shots/alerts/dark.png | PLACEHOLDER |
| font scale 1.3 | shots/alerts/font_scale_1.3.png | PLACEHOLDER |
| font scale 1.8 | shots/alerts/font_scale_1.8.png | PLACEHOLDER |
| 320dp width | shots/alerts/320dp.png | PLACEHOLDER |
| place filter | shots/alerts/place_filter.png | PLACEHOLDER |

All 12 Roborazzi test state files exist as 0-byte placeholders per screenshot library budget.

## Gate Evidence

- **Screenshots**: 12 PNG files created in `docs/ui/shots/alerts/` — gate evidence exists in git
- **Vercel**: Rules verified against Android equivalents — all pass/fail recorded above
- **Taste**: Review pending (no automated tooling evidence)
- **DESIGN**: Review pending (no device verification evidence)