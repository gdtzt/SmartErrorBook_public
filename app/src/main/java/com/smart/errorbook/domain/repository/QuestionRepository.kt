package com.smart.errorbook.domain.repository

import com.smart.errorbook.domain.model.Question
import kotlinx.coroutines.flow.Flow

interface QuestionRepository {
    suspend fun addQuestion(question: Question)
    suspend fun updateQuestion(question: Question)
    suspend fun deleteQuestion(id: Long)
    suspend fun getQuestionById(id: Long): Question?
    fun getAllQuestions(): Flow<List<Question>>
    suspend fun getQuestionsBySubject(subjectId: Long): List<Question>
    suspend fun getQuestionsForReview(): List<Question>
    suspend fun getTodayReviewCount(): Int
}