package com.example.testgeminiapi.data.model

import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody
import okio.BufferedSink
import java.nio.charset.StandardCharsets
import java.util.UUID

/**
 * Tạo multipart/related request body theo đúng format Gemini REST:
 *
 * Content-Type: multipart/related; boundary=BOUNDARY
 *
 * --BOUNDARY
 * Content-Type: application/json; charset=UTF-8
 *
 * { ... JSON ... }
 * --BOUNDARY
 * Content-Type: image/<type>
 * Content-Disposition: inline; filename="<optional>"
 *
 * <raw image bytes>
 * --BOUNDARY--
 */
class MultipartRelatedBody(
    private val jsonUtf8: String,
    private val imageBytes: ByteArray,
    private val imageMime: String,          // ví dụ: "image/jpeg", "image/png", "image/webp"
    private val fileName: String? = null    // tuỳ chọn
) : RequestBody() {

    private val boundary: String = "====GeminiBoundary_${UUID.randomUUID()}===="

    private val contentTypeHeader: MediaType =
        "multipart/related; boundary=$boundary".toMediaType()

    override fun contentType(): MediaType = contentTypeHeader

    override fun writeTo(sink: BufferedSink) {
        fun writeLine(line: String = "") {
            sink.write((line + "\r\n").toByteArray(StandardCharsets.UTF_8))
        }

        // Part 1: JSON
        writeLine("--$boundary")
        writeLine("Content-Type: application/json; charset=UTF-8")
        writeLine()
        sink.write(jsonUtf8.toByteArray(StandardCharsets.UTF_8))
        writeLine()

        // Part 2: Image bytes
        writeLine("--$boundary")
        writeLine("Content-Type: $imageMime")
        fileName?.let { writeLine("Content-Disposition: inline; filename=\"$it\"") }
        writeLine()
        sink.write(imageBytes)
        writeLine()

        // End
        writeLine("--$boundary--")
    }
}