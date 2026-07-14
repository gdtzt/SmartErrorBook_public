package com.smart.errorbook.domain.model

data class Tag(
    val id: Long = 0,
    val name: String,
    val color: Int,
    val questionCount: Int = 0
)