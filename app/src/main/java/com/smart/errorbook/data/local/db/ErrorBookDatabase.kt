package com.smart.errorbook.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.smart.errorbook.data.local.db.converter.DateConverter
import com.smart.errorbook.data.local.db.converter.ListConverter
import com.smart.errorbook.data.local.db.dao.QuestionDao
import com.smart.errorbook.data.local.db.dao.SubjectDao
import com.smart.errorbook.data.local.db.dao.TagDao
import com.smart.errorbook.data.local.db.dao.VariantDao
import com.smart.errorbook.data.local.db.entity.QuestionEntity
import com.smart.errorbook.data.local.db.entity.SubjectEntity
import com.smart.errorbook.data.local.db.entity.TagEntity
import com.smart.errorbook.data.local.db.entity.VariantEntity

@Database(
    entities = [QuestionEntity::class, SubjectEntity::class, TagEntity::class, VariantEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(DateConverter::class, ListConverter::class)
abstract class ErrorBookDatabase : RoomDatabase() {
    abstract fun questionDao(): QuestionDao
    abstract fun subjectDao(): SubjectDao
    abstract fun tagDao(): TagDao
    abstract fun variantDao(): VariantDao
}