package com.example.testgeminiapi.ui.image

import android.Manifest
import android.content.ContentResolver
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.util.Base64
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.example.testgeminiapi.R
import com.example.testgeminiapi.databinding.ActivityImageGenerationBinding
import dagger.hilt.android.AndroidEntryPoint
import timber.log.Timber
import java.io.InputStream

@AndroidEntryPoint
class ImageGenerationActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityImageGenerationBinding
    private val viewModel: ImageGenerationViewModel by viewModels()
    private var selectedImageUri: Uri? = null
    private var currentMimeType: String? = null
    
    private val getContent = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            selectedImageUri = it
            Timber.d("Selected image: $it")
            loadImage(it)
        }
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityImageGenerationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        Timber.d("ImageGenerationActivity created")
        
        setupViewModel()
        setupClickListeners()
    }
    
    private fun setupViewModel() {
        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            binding.btnGenerate.isEnabled = !isLoading
        }
        
        viewModel.generatedImage.observe(this) { resultBase64 ->
            if (resultBase64.isNotEmpty()) {
                Timber.d("Image generation result received (length=${resultBase64.length})")
                val intent = Intent(this, ImageResultActivity::class.java).apply {
                    putExtra(ImageResultActivity.EXTRA_IMAGE_BASE64, resultBase64)
                    putExtra(ImageResultActivity.EXTRA_MIME_TYPE, currentMimeType ?: "image/png")
                }
                startActivity(intent)
            }
        }
        
        viewModel.error.observe(this) { error ->
            if (error.isNotEmpty()) {
                Timber.e("Error: $error")
                Toast.makeText(this, error, Toast.LENGTH_LONG).show()
            }
        }
    }
    
    private fun setupClickListeners() {
        binding.btnSelectImage.setOnClickListener {
            checkPermissionAndSelectImage()
        }
        
        binding.btnGenerate.setOnClickListener {
            val prompt = binding.etPrompt.text.toString().trim()
            val uri = selectedImageUri
            if (uri == null) {
                Toast.makeText(this, getString(R.string.no_image_selected), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (prompt.isEmpty()) {
                Toast.makeText(this, getString(R.string.no_prompt_entered), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            val mimeType = resolveMimeType(uri)
            currentMimeType = mimeType
            val base64 = encodeImageToBase64(uri)
            if (base64 == null || mimeType == null) {
                Toast.makeText(this, getString(R.string.error_occurred), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            Timber.d("Generating image with mime=$mimeType, b64 length=${base64.length}")
            viewModel.generateImage(prompt, base64, mimeType)
        }
    }
    
    private fun resolveMimeType(uri: Uri): String? {
        val cr: ContentResolver = contentResolver
        return cr.getType(uri) ?: run {
            val path = uri.toString().lowercase()
            when {
                path.endsWith(".png") -> "image/png"
                path.endsWith(".jpg") || path.endsWith(".jpeg") -> "image/jpeg"
                path.endsWith(".webp") -> "image/webp"
                else -> null
            }
        }
    }
    
    private fun encodeImageToBase64(uri: Uri): String? {
        return try {
            val inputStream: InputStream? = contentResolver.openInputStream(uri)
            val bytes = inputStream?.use { it.readBytes() }
            if (bytes == null) null else Base64.encodeToString(bytes, Base64.NO_WRAP)
        } catch (e: Exception) {
            Timber.e(e, "Failed to encode image to base64")
            null
        }
    }
    
    private fun checkPermissionAndSelectImage() {
        val permission = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            Manifest.permission.READ_MEDIA_IMAGES
        } else {
            Manifest.permission.READ_EXTERNAL_STORAGE
        }
        
        if (ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED) {
            selectImage()
        } else {
            ActivityCompat.requestPermissions(this, arrayOf(permission), 100)
        }
    }
    
    private fun selectImage() {
        getContent.launch("image/*")
    }
    
    private fun loadImage(uri: Uri) {
        Glide.with(this)
            .load(uri)
            .centerCrop()
            .into(binding.ivSelectedImage)
    }
    
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 100 && grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            selectImage()
        } else {
            Toast.makeText(this, "Permission denied", Toast.LENGTH_SHORT).show()
        }
    }
}
