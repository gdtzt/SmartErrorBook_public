package com.smart.errorbook.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.smart.errorbook.data.local.db.entity.VariantEntity

@Dao
interface VariantDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(variant: VariantEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(variants: List<VariantEntity>)

    @Query("SELECT * FROM variants WHERE originalQuestionId = :questionId")
    suspend fun getByQuestion(questionId: Long): List<VariantEntity>
}