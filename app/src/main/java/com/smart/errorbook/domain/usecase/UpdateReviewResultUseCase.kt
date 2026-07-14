package com.smart.errorbook.domain.usecase

import com.smart.errorbook.domain.model.MasteryLevel
import com.smart.errorbook.domain.repository.QuestionRepository
import com.smart.errorbook.domain.sm2.SM2Algorithm
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UpdateReviewResultUseCase(
    private val questionRepository: QuestionRepository
) {

    suspend operator fun invoke(questionId: Long, quality: Int) {
        withContext(Dispatchers.IO) {
            val question = questionRepository.getQuestionById(questionId) ?: return@withContext
            val result = SM2Algorithm.calculate(
                quality = quality,
                currentEaseFactor = question.easeFactor,
                currentInterval = question.interval,
                lastReviewAt = question.lastReviewAt
            )
            questionRepository.updateQuestion(
                question.copy(
                    easeFactor = result.easeFactor,
                    interval = result.interval,
                    nextReviewAt = result.nextReviewAt,
                    lastReviewAt = java.time.LocalDateTime.now(),
                    reviewCount = question.reviewCount + 1,
                    masteryLevel = MasteryLevel.valueOf(result.masteryLevel)
                )
            )
        }
    }
}