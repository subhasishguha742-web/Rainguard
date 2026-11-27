---
source_file: "app/src/main/java/com/rainguard/engine/DetectionEngine.kt"
type: "code"
community: "Weather Alert Model Classes"
location: "L13"
tags:
  - graphify/code
  - graphify/EXTRACTED
  - community/Weather_Alert_Model_Classes
---

# .detect()

## Connections
- [[dot-`consecutive qualifying hours merge into one event`()]] - `calls` [EXTRACTED]
- [[dot-`drizzle always alerts regardless of threshold`()]] - `calls` [EXTRACTED]
- [[dot-`empty forecast list returns no alerts`()]] - `calls` [EXTRACTED]
- [[dot-`gap larger than 1 hour creates separate events`()]] - `calls` [EXTRACTED]
- [[dot-`mixed rain and drizzle hours merge into rain event`()]] - `calls` [EXTRACTED]
- [[dot-`no alert for clear weather codes`()]] - `calls` [EXTRACTED]
- [[dot-`rain tier high confidence for 85+ probability`()]] - `calls` [EXTRACTED]
- [[dot-`rain tier strong for 70-84 probability`()]] - `calls` [EXTRACTED]
- [[dot-`rain tier warning for 50-69 probability`()]] - `calls` [EXTRACTED]
- [[dot-`rain without probability or precipitation`()]] - `calls` [EXTRACTED]
- [[dot-`rain without probability uses rain+showers fallback`()]] - `calls` [EXTRACTED]
- [[dot-`storm always alerts`()]] - `calls` [EXTRACTED]
- [[dot-`storm severity bumps with high CAPE`()]] - `calls` [EXTRACTED]
- [[dot-`storm severity bumps with high gusts`()]] - `calls` [EXTRACTED]
- [[dot-`storm severity moderate for code 95 without factors`()]] - `calls` [EXTRACTED]
- [[dot-`storm severity severe for code 96 99`()]] - `calls` [EXTRACTED]
- [[dot-`storm stays separate from rain`()]] - `calls` [EXTRACTED]
- [[dot-`threshold above 50 should alert`()]] - `calls` [EXTRACTED]
- [[dot-`threshold at 50 should alert`()]] - `calls` [EXTRACTED]
- [[dot-`threshold below 50 should not alert`()]] - `calls` [EXTRACTED]
- [[dot-classify()]] - `calls` [EXTRACTED]
- [[dot-groupIntoEvents()]] - `calls` [EXTRACTED]
- [[dot-toAlert()]] - `calls` [EXTRACTED]
- [[DetectionEngine]] - `method` [EXTRACTED]
- [[DetectionResult]] - `calls` [EXTRACTED]
- [[HourlyForecast]] - `references` [EXTRACTED]
- [[QualifyingHour]] - `calls` [EXTRACTED]

#graphify/code #graphify/EXTRACTED #community/Weather_Alert_Model_Classes