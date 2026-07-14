package com.smart.errorbook.domain.repository

import com.smart.errorbook.domain.model.VariantQuestion

interface VariantRepository {
    suspend fun generateVariants(questionId: Long): List<VariantQuestion>
    suspend fun getVariantsByQuestion(questionId: Long): List<VariantQuestion>
}