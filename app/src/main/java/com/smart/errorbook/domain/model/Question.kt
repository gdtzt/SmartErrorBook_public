package com.smart.errorbook.domain.model

import java.time.LocalDateTime

data class Question(
    val id: Long = 0,
    val subjectId: Long,
    val content: String,
    val imagePath: String? = null,
    val correctAnswer: String,
    val userAnswer: String,
    val analysis: String,
    val tags: List<Long> = emptyList(),
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val lastReviewAt: LocalDateTime? = null,
    val nextReviewAt: LocalDateTime? = null,
    val reviewCount: Int = 0,
    val easeFactor: Double = 2.5,
    val interval: Int = 1,
    val masteryLevel: MasteryLevel = MasteryLevel.NEW
)

enum class MasteryLevel {
    NEW,
    LEARNING,
    REVIEWING,
    MASTERED
}