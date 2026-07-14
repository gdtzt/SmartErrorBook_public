package com.smart.errorbook.domain.model

data class ReviewStats(
    val totalQuestions: Int,
    val todayReviewCount: Int,
    val masteredCount: Int,
    val learningCount: Int,
    val newCount: Int,
    val streak: Int,
    val averageAccuracy: Double
)