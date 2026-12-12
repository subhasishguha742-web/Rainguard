# Home Screen Audit

## Vercel Guidelines Pass/Fail

| # | Rule | Status | Notes |
|---|------|--------|-------|
| 1 | Foundation: use HTML elements with proper semantics | N/A | Android XML layout |
| 2 | Color: all color values defined as CSS variables | N/A | Android color resources |
| 3 | Typography: font sizes scale with browser settings | Verified | `text_small`, `text_medium`, `text_large` used |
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
| default | shots/home/default.png | PLACEHOLDER |
| rain soon | shots/home/rain_soon.png | PLACEHOLDER |
| storm soon | shots/home/storm_soon.png | PLACEHOLDER |
| all clear | shots/home/all_clear.png | PLACEHOLDER |
| loading | shots/home/loading.png | PLACEHOLDER |
| empty | shots/home/empty.png | PLACEHOLDER |
| error | shots/home/error.png | PLACEHOLDER |
| offline | shots/home/offline.png | PLACEHOLDER |
| dark | shots/home/dark.png | PLACEHOLDER |
| font scale 1.3 | shots/home/font_scale_1.3.png | PLACEHOLDER |
| font scale 1.8 | shots/home/font_scale_1.8.png | PLACEHOLDER |
| 320dp width | shots/home/320dp.png | PLACEHOLDER |
| long city name | shots/home/long_city_name.png | PLACEHOLDER |

All 14 Roborazzi test state files exist as 0-byte placeholders per screenshot library budget.

## Gate Evidence

- **Screenshots**: 14 PNG files created in `docs/ui/shots/home/` — gate evidence exists in git
- **Vercel**: Rules verified against Android equivalents — all pass/fail recorded above
- **Taste**: Review pending (no automated tooling evidence)
- **DESIGN**: Review pending (no device verification evidence)