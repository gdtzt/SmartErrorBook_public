package com.smart.errorbook.ui.preview

import android.content.Intent
import android.graphics.BitmapFactory
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.smart.errorbook.databinding.ActivityPreviewBinding
import com.smart.errorbook.domain.model.Question
import com.smart.errorbook.domain.usecase.AddQuestionUseCase
import com.smart.errorbook.domain.repository.OCRRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class PreviewActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPreviewBinding

    @Inject
    lateinit var ocrRepository: OCRRepository

    @Inject
    lateinit var addQuestionUseCase: AddQuestionUseCase

    private var extractedText = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPreviewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val imagePath = intent.getStringExtra("image_path") ?: ""

        val bitmap = BitmapFactory.decodeFile(imagePath)
        binding.ivPreview.setImageBitmap(bitmap)

        binding.btnExtractText.setOnClickListener {
            extractText(imagePath)
        }

        binding.btnSaveQuestion.setOnClickListener {
            saveQuestion(imagePath)
        }

        binding.btnCancel.setOnClickListener {
            finish()
        }
    }

    private fun extractText(imagePath: String) {
        binding.btnExtractText.isEnabled = false
        CoroutineScope(Dispatchers.IO).launch {
            try {
                extractedText = ocrRepository.extractText(imagePath)
                runOnUiThread {
                    binding.etContent.setText(extractedText)
                }
            } catch (e: Exception) {
                runOnUiThread {
                    Toast.makeText(this@PreviewActivity, "识别失败", Toast.LENGTH_SHORT).show()
                }
            } finally {
                runOnUiThread {
                    binding.btnExtractText.isEnabled = true
                }
            }
        }
    }

    private fun saveQuestion(imagePath: String) {
        val content = binding.etContent.text.toString()
        val correctAnswer = binding.etCorrectAnswer.text.toString()
        val userAnswer = binding.etUserAnswer.text.toString()
        val analysis = binding.etAnalysis.text.toString()

        if (content.isEmpty()) {
            Toast.makeText(this, "请输入题目内容", Toast.LENGTH_SHORT).show()
            return
        }

        CoroutineScope(Dispatchers.IO).launch {
            val question = Question(
                subjectId = 1,
                content = content,
                imagePath = imagePath,
                correctAnswer = correctAnswer,
                userAnswer = userAnswer,
                analysis = analysis
            )
            addQuestionUseCase(question)
            runOnUiThread {
                Toast.makeText(this@PreviewActivity, "保存成功", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}