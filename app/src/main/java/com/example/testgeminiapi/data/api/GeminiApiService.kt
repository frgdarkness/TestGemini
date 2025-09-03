package com.example.testgeminiapi.data.api

import com.example.testgeminiapi.data.model.ChatRequest
import com.example.testgeminiapi.data.model.ChatResponse
import com.example.testgeminiapi.data.model.ImageGenerationRequest
import com.example.testgeminiapi.data.model.ImageGenerationResponse
import okhttp3.RequestBody
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.Response
interface GeminiApiService {
    
    @POST("v1beta/models/gemini-2.5-flash:generateContent")
    suspend fun generateText(
        @Header("x-goog-api-key") apiKey: String,
        @Body request: ChatRequest
    ): ChatResponse
    
//    @POST("v1beta/models/gemini-2.5-flash-image-preview:generateContent")
    @POST("v1beta/models/gemini-2.5-flash:generateContent")
    suspend fun generateImage(
        @Header("x-goog-api-key") apiKey: String,
        @Body request: ImageGenerationRequest
    ): ImageGenerationResponse

    interface GeminiImageApi {
        // v1beta (cập nhật nếu bạn dùng v1)
        @POST("v1beta/models/{model}:generateContent")
        suspend fun generateContentMultipart(
            @Path("model") model: String = "gemini-2.5-flash",
            @Header("x-goog-api-key") apiKey: String,
            @Body body: RequestBody // multipart/related body
        ): Response<GeminiResponse>
    }
}
