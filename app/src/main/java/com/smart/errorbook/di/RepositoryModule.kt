package com.smart.errorbook.di

import com.smart.errorbook.data.ml.OCRService
import com.smart.errorbook.data.remote.api.LLMApiService
import com.smart.errorbook.data.remote.api.RetrofitClient
import com.smart.errorbook.data.repository.OCRRepositoryImpl
import com.smart.errorbook.data.repository.QuestionRepositoryImpl
import com.smart.errorbook.data.repository.SubjectRepositoryImpl
import com.smart.errorbook.data.repository.TagRepositoryImpl
import com.smart.errorbook.data.repository.VariantRepositoryImpl
import com.smart.errorbook.domain.repository.OCRRepository
import com.smart.errorbook.domain.repository.QuestionRepository
import com.smart.errorbook.domain.repository.SubjectRepository
import com.smart.errorbook.domain.repository.TagRepository
import com.smart.errorbook.domain.repository.VariantRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideOCRService(): OCRService {
        return OCRService()
    }

    @Provides
    @Singleton
    fun provideOCRRepository(ocrService: OCRService): OCRRepository {
        return OCRRepositoryImpl(ocrService)
    }

    @Provides
    @Singleton
    fun provideQuestionRepository(questionDao: com.smart.errorbook.data.local.db.dao.QuestionDao): QuestionRepository {
        return QuestionRepositoryImpl(questionDao)
    }

    @Provides
    @Singleton
    fun provideSubjectRepository(subjectDao: com.smart.errorbook.data.local.db.dao.SubjectDao): SubjectRepository {
        return SubjectRepositoryImpl(subjectDao)
    }

    @Provides
    @Singleton
    fun provideTagRepository(tagDao: com.smart.errorbook.data.local.db.dao.TagDao): TagRepository {
        return TagRepositoryImpl(tagDao)
    }

    @Provides
    @Singleton
    fun provideLLMApiService(): LLMApiService {
        return RetrofitClient.create("")
    }

    @Provides
    @Singleton
    fun provideVariantRepository(
        variantDao: com.smart.errorbook.data.local.db.dao.VariantDao,
        llmApiService: LLMApiService
    ): VariantRepository {
        return VariantRepositoryImpl(variantDao, llmApiService)
    }
}