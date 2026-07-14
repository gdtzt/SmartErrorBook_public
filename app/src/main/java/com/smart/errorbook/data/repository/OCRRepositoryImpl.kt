package com.smart.errorbook.data.repository

import com.smart.errorbook.data.ml.OCRService
import com.smart.errorbook.domain.repository.OCRRepository

class OCRRepositoryImpl(
    private val ocrService: OCRService
) : OCRRepository {

    override suspend fun extractText(imagePath: String): String {
        return ocrService.extractText(imagePath)
    }
}