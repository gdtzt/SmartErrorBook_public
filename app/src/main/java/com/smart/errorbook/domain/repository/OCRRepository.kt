package com.smart.errorbook.domain.repository

interface OCRRepository {
    suspend fun extractText(imagePath: String): String
}