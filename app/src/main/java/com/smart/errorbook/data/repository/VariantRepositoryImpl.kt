package com.smart.errorbook.data.repository

import com.smart.errorbook.data.local.db.dao.VariantDao
import com.smart.errorbook.data.local.db.entity.VariantEntity
import com.smart.errorbook.data.remote.api.LLMApiService
import com.smart.errorbook.data.remote.dto.LLMRequest
import com.smart.errorbook.data.remote.dto.Message
import com.smart.errorbook.domain.model.VariantQuestion
import com.smart.errorbook.domain.repository.VariantRepository

class VariantRepositoryImpl(
    private val variantDao: VariantDao,
    private val llmApiService: LLMApiService
) : VariantRepository {

    override suspend fun generateVariants(questionId: Long): List<VariantQuestion> {
        val prompt = """
            请为以下题目生成3道变式题，保持知识点相同但改变数值或条件。
            题目ID: $questionId
            返回格式为JSON数组，包含content、correctAnswer、analysis字段。
        """.trimIndent()

        val request = LLMRequest(
            messages = listOf(
                Message(role = "user", content = prompt)
            )
        )

        val response = llmApiService.generateVariants(request)
        val variants = parseVariantsResponse(response.choices.firstOrNull()?.message?.content ?: "")

        val entities = variants.map {
            VariantEntity(
                originalQuestionId = questionId,
                content = it.content,
                correctAnswer = it.correctAnswer,
                analysis = it.analysis
            )
        }

        variantDao.insertAll(entities)
        return variants
    }

    override suspend fun getVariantsByQuestion(questionId: Long): List<VariantQuestion> {
        return variantDao.getByQuestion(questionId).map { it.toDomain() }
    }

    private fun parseVariantsResponse(json: String): List<VariantQuestion> {
        return emptyList()
    }

    private fun VariantEntity.toDomain(): VariantQuestion {
        return VariantQuestion(
            id = id,
            originalQuestionId = originalQuestionId,
            content = content,
            correctAnswer = correctAnswer,
            analysis = analysis,
            createdAt = createdAt
        )
    }
}