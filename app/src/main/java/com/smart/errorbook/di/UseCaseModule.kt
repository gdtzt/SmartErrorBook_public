package com.smart.errorbook.di

import com.smart.errorbook.domain.usecase.AddQuestionUseCase
import com.smart.errorbook.domain.usecase.GetQuestionsBySubjectUseCase
import com.smart.errorbook.domain.usecase.GetQuestionsForReviewUseCase
import com.smart.errorbook.domain.usecase.UpdateReviewResultUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideAddQuestionUseCase(questionRepository: com.smart.errorbook.domain.repository.QuestionRepository): AddQuestionUseCase {
        return AddQuestionUseCase(questionRepository)
    }

    @Provides
    @Singleton
    fun provideGetQuestionsBySubjectUseCase(questionRepository: com.smart.errorbook.domain.repository.QuestionRepository): GetQuestionsBySubjectUseCase {
        return GetQuestionsBySubjectUseCase(questionRepository)
    }

    @Provides
    @Singleton
    fun provideGetQuestionsForReviewUseCase(questionRepository: com.smart.errorbook.domain.repository.QuestionRepository): GetQuestionsForReviewUseCase {
        return GetQuestionsForReviewUseCase(questionRepository)
    }

    @Provides
    @Singleton
    fun provideUpdateReviewResultUseCase(questionRepository: com.smart.errorbook.domain.repository.QuestionRepository): UpdateReviewResultUseCase {
        return UpdateReviewResultUseCase(questionRepository)
    }
}