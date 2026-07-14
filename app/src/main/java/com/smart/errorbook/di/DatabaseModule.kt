package com.smart.errorbook.di

import android.content.Context
import androidx.room.Room
import com.smart.errorbook.data.local.db.ErrorBookDatabase
import com.smart.errorbook.data.local.db.dao.QuestionDao
import com.smart.errorbook.data.local.db.dao.SubjectDao
import com.smart.errorbook.data.local.db.dao.TagDao
import com.smart.errorbook.data.local.db.dao.VariantDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): ErrorBookDatabase {
        return Room.databaseBuilder(
            context,
            ErrorBookDatabase::class.java,
            "errorbook_db"
        ).build()
    }

    @Provides
    fun provideQuestionDao(database: ErrorBookDatabase): QuestionDao {
        return database.questionDao()
    }

    @Provides
    fun provideSubjectDao(database: ErrorBookDatabase): SubjectDao {
        return database.subjectDao()
    }

    @Provides
    fun provideTagDao(database: ErrorBookDatabase): TagDao {
        return database.tagDao()
    }

    @Provides
    fun provideVariantDao(database: ErrorBookDatabase): VariantDao {
        return database.variantDao()
    }
}