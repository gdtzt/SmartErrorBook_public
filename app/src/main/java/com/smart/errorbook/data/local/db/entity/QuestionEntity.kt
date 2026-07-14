package com.smart.errorbook.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.smart.errorbook.data.local.db.converter.ListConverter
import com.smart.errorbook.domain.model.MasteryLevel

@Entity(tableName = "questions")
@TypeConverters(ListConverter::class)
data class QuestionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val subjectId: Long,
    val content: String,
    val imagePath: String? = null,
    val correctAnswer: String,
    val userAnswer: String,
    val analysis: String,
    val tags: List<Long> = emptyList(),
    val createdAt: Long = System.currentTimeMillis(),
    val lastReviewAt: Long? = null,
    val nextReviewAt: Long? = null,
    val reviewCount: Int = 0,
    val easeFactor: Double = 2.5,
    val interval: Int = 1,
    val masteryLevel: String = MasteryLevel.NEW.name
)