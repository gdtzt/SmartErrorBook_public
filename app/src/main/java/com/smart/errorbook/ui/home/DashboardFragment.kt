package com.smart.errorbook.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.smart.errorbook.R
import com.smart.errorbook.databinding.FragmentDashboardBinding
import com.smart.errorbook.domain.model.ReviewStats
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DashboardViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.fabAddQuestion.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_camera)
        }

        binding.cardReviewToday.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_review)
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.stats.collect { stats ->
                    updateStats(stats)
                }
            }
        }
    }

    private fun updateStats(stats: ReviewStats) {
        binding.tvTotalQuestions.text = stats.totalQuestions.toString()
        binding.tvTodayReview.text = stats.todayReviewCount.toString()
        binding.tvMastered.text = stats.masteredCount.toString()
        binding.tvStreak.text = "${stats.streak}天"
        binding.tvAccuracy.text = "${stats.averageAccuracy.toInt()}%"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}