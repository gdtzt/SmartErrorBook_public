package com.smart.errorbook.data.remote.api

import com.smart.errorbook.data.remote.dto.LLMRequest
import com.smart.errorbook.data.remote.dto.LLMResponse
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface LLMApiService {

    @Headers("Content-Type: application/json")
    @POST("/v1/chat/completions")
    suspend fun generateVariants(@Body request: LLMRequest): LLMResponse

    @Headers("Content-Type: application/json")
    @POST("/v1/chat/completions")
    suspend fun analyzeQuestion(@Body request: LLMRequest): LLMResponse
}