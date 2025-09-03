package com.example.testgeminiapi.data.model

import com.google.gson.annotations.SerializedName

// Chat & Common Models
data class ChatRequest(
    val contents: List<Content>
)

//data class Content(
//    val parts: List<Part>
//)

//data class Part(
//    val text: String? = null,
//    @SerializedName("inline_data") val inlineData: InlineData? = null
//)

data class InlineData(
    @SerializedName("mime_type") val mimeType: String,
    val data: String
)

data class ChatResponse(
    val candidates: List<Candidate>
)

//data class Candidate(
//    val content: Content
//)

// Image Generation Models
// Reuse Content/Part with inline_data

data class ImageGenerationRequest(
    val contents: List<Content>
)

data class ImageGenerationResponse(
    val candidates: List<ImageCandidate>
)

data class ImageCandidate(
    val content: Content
)

// UI Model
data class Message(
    val text: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)


data class GeminiResponse(
    @SerializedName("candidates") val candidates: List<Candidate>?,
    @SerializedName("modelVersion") val modelVersion: String?,
    @SerializedName("responseId") val responseId: String?
)

data class Candidate(
    @SerializedName("content") val content: Content? = null,
    @SerializedName("finishReason") val finishReason: String? = null,
    @SerializedName("index") val index: Int? = null
)

data class Content(
    @SerializedName("role") val role: String? = null,
    @SerializedName("parts") val parts: List<Part>? = null
)

data class Part(
    // Model có thể trả text hoặc inline_data (ảnh base64) tuỳ config/khả năng
    @SerializedName("text") val text: String? = null,
    @SerializedName("inline_data") val inlineData: InlineData? = null
)

//data class InlineData(
//    @SerializedName("mime_type") val mimeType: String?,
//    // Khi model xuất ảnh, data sẽ là base64 encoded
//    @SerializedName("data") val dataBase64: String?
//)