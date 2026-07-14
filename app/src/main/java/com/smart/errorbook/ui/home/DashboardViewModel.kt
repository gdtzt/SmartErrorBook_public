package com.smart.errorbook.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smart.errorbook.domain.model.ReviewStats
import com.smart.errorbook.domain.repository.QuestionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val questionRepository: QuestionRepository
) : ViewModel() {

    private val _stats = MutableStateFlow(ReviewStats(0, 0, 0, 0, 0, 0, 0.0))
    val stats: StateFlow<ReviewStats> = _stats

    init {
        loadStats()
    }

    private fun loadStats() {
        viewModelScope.launch {
            val todayReviewCount = questionRepository.getTodayReviewCount()
            _stats.value = _stats.value.copy(
                todayReviewCount = todayReviewCount
            )
        }
    }
}