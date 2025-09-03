package com.example.testgeminiapi.data.repository

import com.example.testgeminiapi.data.api.GeminiApiService
import com.example.testgeminiapi.data.model.ChatRequest
import com.example.testgeminiapi.data.model.Content
import com.example.testgeminiapi.data.model.ImageGenerationRequest
import com.example.testgeminiapi.data.model.InlineData
import com.example.testgeminiapi.data.model.Part
import com.dex.base.baseandroidcompose.utils.Logger
import javax.inject.Inject

class GeminiRepository @Inject constructor(
    private val apiService: GeminiApiService
) {
    
    companion object {
//        private const val API_KEY = "AIzaSyD8JCY0umHdG9Cq1CDwIgjv5mUhjbwAMAs"
        private const val API_KEY = "AIzaSyDbGI2kl-nNBlUbTExX0lOIynaVWeTl73s"
        private const val BASE_URL = "https://generativelanguage.googleapis.com/"
    }
    
    suspend fun generateText(prompt: String): Result<String> {
        return try {
            Logger.d("Generating text for prompt: $prompt")
            
            val request = ChatRequest(
                contents = listOf(
                    Content(
                        parts = listOf(Part(text = prompt))
                    )
                )
            )
            
            val response = apiService.generateText(API_KEY, request)
            
            if (response.candidates.isNotEmpty()) {
                val generatedText = response.candidates[0].content.parts.firstOrNull()?.text ?: ""
                Logger.d("Generated text: $generatedText")
                Result.success(generatedText)
            } else {
                Logger.w("No candidates in response")
                Result.failure(Exception("No response generated"))
            }
        } catch (e: Exception) {
            Logger.e("Error generating text: ${e.message}")
            Result.failure(e)
        }
    }
    
    suspend fun generateImage(prompt: String, imageBase64: String, mimeType: String): Result<String> {
        return try {
            Logger.d("Generating image with prompt: $prompt, mime: $mimeType, base64 length: ${imageBase64.length}")

            val request = ImageGenerationRequest(
                contents = listOf(
                    Content(
                        parts = listOf(
                            Part(text = prompt),
                            Part(inlineData = InlineData(mimeType = mimeType, data = imageBase64))
                        )
                    )
                )
            )
            
            val response = apiService.generateImage(API_KEY, request)
            
            if (response.candidates.isNotEmpty()) {
                val parts = response.candidates[0].content.parts
                val inlineResult = parts.firstOrNull { it.inlineData != null }?.inlineData?.data
                val textResult = parts.firstOrNull { it.text != null }?.text
                val resultData = inlineResult ?: textResult ?: ""
                Logger.d("Image generation result length: ${resultData.length}")
                Result.success(resultData)
            } else {
                Logger.w("No candidates in image response")
                Result.failure(Exception("No image generated"))
            }
        } catch (e: Exception) {
            Logger.e("Error generating image: ${e.message}")
            Result.failure(e)
        }
    }
}
