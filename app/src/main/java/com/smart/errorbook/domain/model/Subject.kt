package com.smart.errorbook.domain.model

data class Subject(
    val id: Long = 0,
    val name: String,
    val color: Int,
    val icon: String,
    val questionCount: Int = 0
)