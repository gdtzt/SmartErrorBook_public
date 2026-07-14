package com.smart.errorbook.ui.export

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.smart.errorbook.databinding.FragmentExportBinding
import com.smart.errorbook.domain.model.Question
import com.smart.errorbook.domain.repository.QuestionRepository
import com.smart.errorbook.utils.ExportUtils
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.first
import java.io.File
import javax.inject.Inject

@AndroidEntryPoint
class ExportFragment : Fragment() {

    private var _binding: FragmentExportBinding? = null
    private val binding get() = _binding!!

    @Inject
    lateinit var questionRepository: QuestionRepository

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentExportBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnExportMarkdown.setOnClickListener {
            exportToMarkdown()
        }

        binding.btnExportHtml.setOnClickListener {
            exportToHtml()
        }
    }

    private fun exportToMarkdown() {
        lifecycleScope.launch {
            val questions = questionRepository.getAllQuestions().first()
            val content = ExportUtils.exportToMarkdown(questions)
            saveFile(content, "错题本.md")
        }
    }

    private fun exportToHtml() {
        lifecycleScope.launch {
            val questions = questionRepository.getAllQuestions().first()
            val content = ExportUtils.exportToHTML(questions)
            saveFile(content, "错题本.html")
        }
    }

    private fun saveFile(content: String, fileName: String) {
        val file = File(requireContext().getExternalFilesDir("exports"), fileName)
        file.parentFile?.mkdirs()
        file.writeText(content)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}