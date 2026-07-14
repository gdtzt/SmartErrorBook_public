package com.smart.errorbook.domain.sm2

import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

data class SM2Result(
    val easeFactor: Double,
    val interval: Int,
    val nextReviewAt: LocalDateTime,
    val masteryLevel: String
)

object SM2Algorithm {

    private const val MIN_EASE_FACTOR = 1.3
    private const val INITIAL_EASE_FACTOR = 2.5
    private const val INITIAL_INTERVAL = 1

    fun calculate(
        quality: Int,
        currentEaseFactor: Double = INITIAL_EASE_FACTOR,
        currentInterval: Int = INITIAL_INTERVAL,
        lastReviewAt: LocalDateTime? = null
    ): SM2Result {
        val easeFactor = when {
            quality < 3 -> {
                maxOf(MIN_EASE_FACTOR, currentEaseFactor - 0.2)
            }
            else -> {
                currentEaseFactor + (0.1 - (5 - quality) * (0.08 + (5 - quality) * 0.02))
            }
        }

        val interval = when {
            quality < 3 -> {
                INITIAL_INTERVAL
            }
            currentInterval == 0 -> {
                INITIAL_INTERVAL
            }
            currentInterval == 1 -> {
                6
            }
            else -> {
                Math.round(currentInterval * easeFactor).toInt()
            }
        }

        val baseDate = lastReviewAt ?: LocalDateTime.now()
        val nextReviewAt = baseDate.plus(interval.toLong(), ChronoUnit.DAYS)

        val masteryLevel = when {
            quality < 3 -> "NEW"
            interval < 7 -> "LEARNING"
            interval < 30 -> "REVIEWING"
            else -> "MASTERED"
        }

        return SM2Result(easeFactor, interval, nextReviewAt, masteryLevel)
    }
}