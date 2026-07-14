package com.smart.errorbook.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "variants")
data class VariantEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val originalQuestionId: Long,
    val content: String,
    val correctAnswer: String,
    val analysis: String,
    val createdAt: Long = System.currentTimeMillis()
)