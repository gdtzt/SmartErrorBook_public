package com.smart.errorbook.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smart.errorbook.domain.model.Question
import com.smart.errorbook.domain.usecase.GetQuestionsForReviewUseCase
import com.smart.errorbook.domain.usecase.UpdateReviewResultUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReviewViewModel @Inject constructor(
    private val getQuestionsForReviewUseCase: GetQuestionsForReviewUseCase,
    private val updateReviewResultUseCase: UpdateReviewResultUseCase
) : ViewModel() {

    private val _questions = MutableStateFlow<List<Question>>(emptyList())
    val questions: StateFlow<List<Question>> = _questions

    init {
        loadQuestions()
    }

    private fun loadQuestions() {
        viewModelScope.launch {
            _questions.value = getQuestionsForReviewUseCase()
        }
    }

    fun updateReviewResult(questionId: Long, quality: Int) {
        viewModelScope.launch {
            updateReviewResultUseCase(questionId, quality)
            loadQuestions()
        }
    }
}