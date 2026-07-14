package com.smart.errorbook.domain.usecase

import com.smart.errorbook.domain.model.Question
import com.smart.errorbook.domain.repository.QuestionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class GetQuestionsBySubjectUseCase(
    private val questionRepository: QuestionRepository
) {

    suspend operator fun invoke(subjectId: Long): List<Question> {
        return withContext(Dispatchers.IO) {
            questionRepository.getQuestionsBySubject(subjectId)
        }
    }
}