package com.example.testgeminiapi.ui.image

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testgeminiapi.data.repository.GeminiRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class ImageGenerationViewModel @Inject constructor(
    private val repository: GeminiRepository
) : ViewModel() {
    
    private val _isLoading = MutableLiveData<Boolean>(false)
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _generatedImage = MutableLiveData<String>("")
    val generatedImage: LiveData<String> = _generatedImage
    
    private val _error = MutableLiveData<String>("")
    val error: LiveData<String> = _error
    
    fun generateImage(prompt: String, imageBase64: String, mimeType: String) {
        Timber.d("Generating image with prompt: $prompt, mime: $mimeType, b64 length: ${imageBase64.length}")
        
        _isLoading.value = true
        _error.value = ""
        
        viewModelScope.launch {
            try {
                val response = repository.generateImage(prompt, imageBase64, mimeType)
                response.fold(
                    onSuccess = { result ->
                        Timber.d("Image generated successfully: $result")
                        _generatedImage.value = result
                    },
                    onFailure = { exception ->
                        Timber.e(exception, "Failed to generate image")
                        _error.value = "Failed to generate image: ${exception.message}"
                    }
                )
            } finally {
                _isLoading.value = false
            }
        }
    }
}
