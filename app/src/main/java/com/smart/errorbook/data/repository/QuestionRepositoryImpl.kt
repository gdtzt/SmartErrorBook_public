package com.smart.errorbook.data.repository

import com.smart.errorbook.data.local.db.dao.QuestionDao
import com.smart.errorbook.data.local.db.entity.QuestionEntity
import com.smart.errorbook.domain.model.MasteryLevel
import com.smart.errorbook.domain.model.Question
import com.smart.errorbook.domain.repository.QuestionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDateTime
import java.time.ZoneOffset

class QuestionRepositoryImpl(
    private val questionDao: QuestionDao
) : QuestionRepository {

    override suspend fun addQuestion(question: Question) {
        questionDao.insert(question.toEntity())
    }

    override suspend fun updateQuestion(question: Question) {
        questionDao.update(question.toEntity())
    }

    override suspend fun deleteQuestion(id: Long) {
        questionDao.getById(id)?.let { questionDao.delete(it) }
    }

    override suspend fun getQuestionById(id: Long): Question? {
        return questionDao.getById(id)?.toDomain()
    }

    override fun getAllQuestions(): Flow<List<Question>> {
        return questionDao.getAll().map { list -> list.map { it.toDomain() } }
    }

    override suspend fun getQuestionsBySubject(subjectId: Long): List<Question> {
        return questionDao.getBySubject(subjectId).map { it.toDomain() }
    }

    override suspend fun getQuestionsForReview(): List<Question> {
        val currentTime = LocalDateTime.now().toInstant(ZoneOffset.UTC).toEpochMilli()
        return questionDao.getForReview(currentTime).map { it.toDomain() }
    }

    override suspend fun getTodayReviewCount(): Int {
        val currentTime = LocalDateTime.now().toInstant(ZoneOffset.UTC).toEpochMilli()
        return questionDao.getTodayReviewCount(currentTime)
    }

    private fun Question.toEntity(): QuestionEntity {
        return QuestionEntity(
            id = id,
            subjectId = subjectId,
            content = content,
            imagePath = imagePath,
            correctAnswer = correctAnswer,
            userAnswer = userAnswer,
            analysis = analysis,
            tags = tags,
            createdAt = createdAt.toInstant(ZoneOffset.UTC).toEpochMilli(),
            lastReviewAt = lastReviewAt?.toInstant(ZoneOffset.UTC)?.toEpochMilli(),
            nextReviewAt = nextReviewAt?.toInstant(ZoneOffset.UTC)?.toEpochMilli(),
            reviewCount = reviewCount,
            easeFactor = easeFactor,
            interval = interval,
            masteryLevel = masteryLevel.name
        )
    }

    private fun QuestionEntity.toDomain(): Question {
        return Question(
            id = id,
            subjectId = subjectId,
            content = content,
            imagePath = imagePath,
            correctAnswer = correctAnswer,
            userAnswer = userAnswer,
            analysis = analysis,
            tags = tags,
            createdAt = LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(createdAt), ZoneOffset.UTC),
            lastReviewAt = lastReviewAt?.let { LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(it), ZoneOffset.UTC) },
            nextReviewAt = nextReviewAt?.let { LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(it), ZoneOffset.UTC) },
            reviewCount = reviewCount,
            easeFactor = easeFactor,
            interval = interval,
            masteryLevel = MasteryLevel.valueOf(masteryLevel)
        )
    }
}