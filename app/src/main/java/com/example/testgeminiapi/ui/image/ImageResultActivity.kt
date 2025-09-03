package com.example.testgeminiapi.ui.image

import android.graphics.BitmapFactory
import android.os.Bundle
import android.util.Base64
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.testgeminiapi.databinding.ActivityImageResultBinding
import timber.log.Timber

class ImageResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityImageResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityImageResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val base64 = intent.getStringExtra(EXTRA_IMAGE_BASE64)
        val mime = intent.getStringExtra(EXTRA_MIME_TYPE)
        Timber.d("ImageResultActivity received image base64 length=${base64?.length ?: 0}, mime=$mime")

        if (base64.isNullOrEmpty()) {
            Toast.makeText(this, "No image data", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        try {
            val bytes = Base64.decode(base64, Base64.DEFAULT)
            val bmp = BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
            binding.ivResult.setImageBitmap(bmp)
        } catch (e: Exception) {
            Timber.e(e, "Failed to decode base64 image")
            Toast.makeText(this, "Failed to display image", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    companion object {
        const val EXTRA_IMAGE_BASE64 = "extra_image_base64"
        const val EXTRA_MIME_TYPE = "extra_mime_type"
    }
}
