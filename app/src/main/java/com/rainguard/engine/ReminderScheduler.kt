package com.rainguard.engine

/**
 * Stage-reminder decisions as pure functions over epoch seconds, so the "clock"
 * is injectable via `now` and JUnit runs on the JVM. Stages fire 48/24/6/1h
 * before an event's start time.
 */
object ReminderScheduler {

    /** Stage name -> offset in seconds before event start, farthest first. */
    val STAGES: List<Pair<String, Long>> = listOf(
        "48h" to 48L * 3600,
        "24h" to 24L * 3600,
        "6h" to 6L * 3600,
        "1h" to 1L * 3600,
    )

    /** Tolerance window: a stage whose fire time is within this of `now` counts as due. */
    const val GRACE_SECONDS = 300L

    data class StagePlan(val eventStart: Long, val sent: Set<String>)

    /**
     * Fire times (epoch seconds) of the stages that still need a one-shot alarm:
     * unsent and not yet due.
     */
    fun pendingAlarms(eventStart: Long, now: Long, sent: Set<String>): Map<String, Long> =
        STAGES
            .filter { it.first !in sent }
            .map { (name, offset) -> name to eventStart - offset }
            .filter { it.second > now + GRACE_SECONDS }
            .associate { it }

    /**
     * Late detection: the nearest unsent stage that is already due, or null when
     * nothing is due yet. Only this one reminder is sent.
     */
    fun nearestOverdueStage(eventStart: Long, now: Long, sent: Set<String>): String? {
        var best: String? = null
        var bestFire = Long.MIN_VALUE
        for ((name, offset) in STAGES) {
            if (name in sent) continue
            val fire = eventStart - offset
            if (fire <= now + GRACE_SECONDS && fire > bestFire) {
                best = name
                bestFire = fire
            }
        }
        return best
    }

    /**
     * Union of pending stage alarms across several events, taking the earliest
     * fire time per stage.
     */
    fun mergedPendingAlarms(now: Long, plans: List<StagePlan>): Map<String, Long> {
        val merged = mutableMapOf<String, Long>()
        for (plan in plans) {
            for ((stage, fire) in pendingAlarms(plan.eventStart, now, plan.sent)) {
                merged[stage] = minOf(merged[stage] ?: fire, fire)
            }
        }
        return merged
    }
}
