---
type: community
cohesion: 0.08
members: 63
---

# Weather Alert Model Classes

**Cohesion:** 0.08 - loosely connected
**Members:** 63 nodes

## Members
- [[dot-`consecutive qualifying hours merge into one event`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`drizzle always alerts regardless of threshold`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`empty forecast list returns no alerts`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`gap larger than 1 hour creates separate events`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`mixed rain and drizzle hours merge into rain event`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`no alert for clear weather codes`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`rain tier high confidence for 85+ probability`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`rain tier strong for 70-84 probability`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`rain tier warning for 50-69 probability`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`rain without probability or precipitation`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`rain without probability uses rain+showers fallback`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`storm always alerts`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`storm severity bumps with high CAPE`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`storm severity bumps with high gusts`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`storm severity moderate for code 95 without factors`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`storm severity severe for code 96 99`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`storm stays separate from rain`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`threshold above 50 should alert`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`threshold at 50 should alert`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-`threshold below 50 should not alert`()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-classify()]] - code - app/src/main/java/com/rainguard/engine/WeatherCode.kt
- [[dot-createForecast()]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[dot-detect()]] - code - app/src/main/java/com/rainguard/engine/DetectionEngine.kt
- [[dot-groupIntoEvents()]] - code - app/src/main/java/com/rainguard/engine/DetectionEngine.kt
- [[dot-isDrizzle()]] - code - app/src/main/java/com/rainguard/engine/WeatherCode.kt
- [[dot-isRain()]] - code - app/src/main/java/com/rainguard/engine/WeatherCode.kt
- [[dot-isStorm()]] - code - app/src/main/java/com/rainguard/engine/WeatherCode.kt
- [[dot-toAlert()]] - code - app/src/main/java/com/rainguard/engine/DetectionEngine.kt
- [[Alert]] - code - app/src/main/java/com/rainguard/engine/Alert.kt
- [[Alert.kt]] - code - app/src/main/java/com/rainguard/engine/Alert.kt
- [[AlertType]] - code - app/src/main/java/com/rainguard/engine/Alert.kt
- [[DRIZZLE]] - code - app/src/main/java/com/rainguard/engine/Alert.kt
- [[DRIZZLE_1]] - code - app/src/main/java/com/rainguard/engine/WeatherCode.kt
- [[DetectionEngine]] - code - app/src/main/java/com/rainguard/engine/DetectionEngine.kt
- [[DetectionEngine.kt]] - code - app/src/main/java/com/rainguard/engine/DetectionEngine.kt
- [[DetectionEngineTest]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[DetectionEngineTest.kt]] - code - app/src/test/java/com/rainguard/engine/DetectionEngineTest.kt
- [[DetectionResult]] - code - app/src/main/java/com/rainguard/engine/DetectionEngine.kt
- [[Event]] - code - app/src/main/java/com/rainguard/engine/DetectionEngine.kt
- [[HIGH_CONFIDENCE]] - code - app/src/main/java/com/rainguard/engine/Alert.kt
- [[HourlyForecast]] - code - app/src/main/java/com/rainguard/engine/HourlyForecast.kt
- [[HourlyForecast.kt]] - code - app/src/main/java/com/rainguard/engine/HourlyForecast.kt
- [[MODERATE]] - code - app/src/main/java/com/rainguard/engine/Alert.kt
- [[NONE]] - code - app/src/main/java/com/rainguard/engine/WeatherCode.kt
- [[QualifyingHour]] - code - app/src/main/java/com/rainguard/engine/DetectionEngine.kt
- [[RAIN]] - code - app/src/main/java/com/rainguard/engine/Alert.kt
- [[RAIN_1]] - code - app/src/main/java/com/rainguard/engine/WeatherCode.kt
- [[RainSeverity]] - code - app/src/main/java/com/rainguard/engine/Alert.kt
- [[SEVERE]] - code - app/src/main/java/com/rainguard/engine/Alert.kt
- [[STORM]] - code - app/src/main/java/com/rainguard/engine/Alert.kt
- [[STORM_1]] - code - app/src/main/java/com/rainguard/engine/WeatherCode.kt
- [[STRONG]] - code - app/src/main/java/com/rainguard/engine/Alert.kt
- [[StormSeverity]] - code - app/src/main/java/com/rainguard/engine/Alert.kt
- [[Test_9]] - code
- [[WARNING]] - code - app/src/main/java/com/rainguard/engine/Alert.kt
- [[WeatherCode]] - code - app/src/main/java/com/rainguard/engine/WeatherCode.kt
- [[WeatherCode.kt]] - code - app/src/main/java/com/rainguard/engine/WeatherCode.kt
- [[WeatherType]] - code - app/src/main/java/com/rainguard/engine/WeatherCode.kt
- [[assertequals]] - concept
- [[instant]] - concept
- [[zoneddatetime]] - concept
- [[zoneid]] - concept
- [[zoneoffset]] - concept

## Live Query (requires Dataview plugin)

```dataview
TABLE source_file, type FROM #community/Weather_Alert_Model_Classes
SORT file.name ASC
```
