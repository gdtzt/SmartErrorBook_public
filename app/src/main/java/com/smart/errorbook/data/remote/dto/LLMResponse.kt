package com.smart.errorbook.data.remote.dto

data class LLMResponse(
    val choices: List<Choice>
)

data class Choice(
    val message: Message
)