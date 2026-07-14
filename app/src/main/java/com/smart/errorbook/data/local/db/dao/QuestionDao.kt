package com.smart.errorbook.data.local.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.smart.errorbook.data.local.db.entity.QuestionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface QuestionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(question: QuestionEntity)

    @Update
    suspend fun update(question: QuestionEntity)

    @Delete
    suspend fun delete(question: QuestionEntity)

    @Query("SELECT * FROM questions WHERE id = :id")
    suspend fun getById(id: Long): QuestionEntity?

    @Query("SELECT * FROM questions ORDER BY createdAt DESC")
    fun getAll(): Flow<List<QuestionEntity>>

    @Query("SELECT * FROM questions WHERE subjectId = :subjectId ORDER BY createdAt DESC")
    suspend fun getBySubject(subjectId: Long): List<QuestionEntity>

    @Query("SELECT * FROM questions WHERE nextReviewAt IS NULL OR nextReviewAt <= :currentTime ORDER BY nextReviewAt ASC")
    suspend fun getForReview(currentTime: Long): List<QuestionEntity>

    @Query("SELECT COUNT(*) FROM questions WHERE nextReviewAt IS NULL OR nextReviewAt <= :currentTime")
    suspend fun getTodayReviewCount(currentTime: Long): Int
}