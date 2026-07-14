package com.smart.errorbook.ui.question

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.smart.errorbook.databinding.ActivityQuestionDetailBinding
import com.smart.errorbook.domain.repository.VariantRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class QuestionDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityQuestionDetailBinding

    @Inject
    lateinit var variantRepository: VariantRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuestionDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val questionId = intent.getLongExtra("question_id", 0)

        binding.btnGenerateVariants.setOnClickListener {
            generateVariants(questionId)
        }
    }

    private fun generateVariants(questionId: Long) {
        binding.btnGenerateVariants.isEnabled = false
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val variants = variantRepository.generateVariants(questionId)
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                runOnUiThread {
                    binding.btnGenerateVariants.isEnabled = true
                }
            }
        }
    }
}