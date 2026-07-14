package com.smart.errorbook.domain.model

data class VariantQuestion(
    val id: Long = 0,
    val originalQuestionId: Long,
    val content: String,
    val correctAnswer: String,
    val analysis: String,
    val createdAt: Long = System.currentTimeMillis()
)