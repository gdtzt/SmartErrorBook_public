package com.smart.errorbook.data.ml

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import com.google.android.gms.tasks.Tasks
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.Text
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.chinese.ChineseTextRecognizerOptions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

class OCRService {

    private val recognizer = TextRecognition.getClient(ChineseTextRecognizerOptions.Builder().build())

    suspend fun extractText(imagePath: String): String {
        return withContext(Dispatchers.IO) {
            val file = File(imagePath)
            val bitmap = BitmapFactory.decodeFile(file.absolutePath)
            val image = InputImage.fromBitmap(bitmap, 0)

            val result = Tasks.await(recognizer.process(image))
            extractTextFromResult(result)
        }
    }

    private fun extractTextFromResult(result: Text): String {
        val stringBuilder = StringBuilder()
        for (block in result.textBlocks) {
            for (line in block.lines) {
                stringBuilder.append(line.text)
                stringBuilder.append("\n")
            }
            stringBuilder.append("\n")
        }
        return stringBuilder.toString().trim()
    }
}