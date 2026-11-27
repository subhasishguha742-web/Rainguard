---
source_file: "app/src/main/java/com/rainguard/engine/DetectionEngine.kt"
type: "code"
community: "Weather Alert Model Classes"
location: "L5"
tags:
  - graphify/code
  - graphify/INFERRED
  - community/Weather_Alert_Model_Classes
---

# DetectionEngine

## Connections
- [[dot-`consecutive qualifying hours merge into one event`()]] - `calls` [INFERRED]
- [[dot-`drizzle always alerts regardless of threshold`()]] - `calls` [INFERRED]
- [[dot-`empty forecast list returns no alerts`()]] - `calls` [INFERRED]
- [[dot-`gap larger than 1 hour creates separate events`()]] - `calls` [INFERRED]
- [[dot-`mixed rain and drizzle hours merge into rain event`()]] - `calls` [INFERRED]
- [[dot-`no alert for clear weather codes`()]] - `calls` [INFERRED]
- [[dot-`rain tier high confidence for 85+ probability`()]] - `calls` [INFERRED]
- [[dot-`rain tier strong for 70-84 probability`()]] - `calls` [INFERRED]
- [[dot-`rain tier warning for 50-69 probability`()]] - `calls` [INFERRED]
- [[dot-`rain without probability or precipitation`()]] - `calls` [INFERRED]
- [[dot-`rain without probability uses rain+showers fallback`()]] - `calls` [INFERRED]
- [[dot-`storm always alerts`()]] - `calls` [INFERRED]
- [[dot-`storm severity bumps with high CAPE`()]] - `calls` [INFERRED]
- [[dot-`storm severity bumps with high gusts`()]] - `calls` [INFERRED]
- [[dot-`storm severity moderate for code 95 without factors`()]] - `calls` [INFERRED]
- [[dot-`storm severity severe for code 96 99`()]] - `calls` [INFERRED]
- [[dot-`storm stays separate from rain`()]] - `calls` [INFERRED]
- [[dot-`threshold above 50 should alert`()]] - `calls` [INFERRED]
- [[dot-`threshold at 50 should alert`()]] - `calls` [INFERRED]
- [[dot-`threshold below 50 should not alert`()]] - `calls` [INFERRED]
- [[dot-detect()]] - `method` [EXTRACTED]
- [[dot-groupIntoEvents()]] - `method` [EXTRACTED]
- [[DetectionEngine.kt]] - `contains` [EXTRACTED]
- [[DetectionResult]] - `contains` [EXTRACTED]
- [[Event]] - `contains` [EXTRACTED]
- [[QualifyingHour]] - `contains` [EXTRACTED]

#graphify/code #graphify/INFERRED #community/Weather_Alert_Model_Classes