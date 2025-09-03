package com.example.testgeminiapi.ui.chat

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testgeminiapi.data.model.Message
import com.example.testgeminiapi.data.repository.GeminiRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val repository: GeminiRepository
) : ViewModel() {
    
    private val _messages = MutableLiveData<List<Message>>(emptyList())
    val messages: LiveData<List<Message>> = _messages
    
    private val _isLoading = MutableLiveData<Boolean>(false)
    val isLoading: LiveData<Boolean> = _isLoading
    
    fun sendMessage(text: String) {
        Timber.d("Sending message: $text")
        
        // Add user message
        addMessage(Message(text = text, isUser = true))
        
        // Show loading indicator
        _isLoading.value = true
        
        // Generate response
        viewModelScope.launch {
            try {
                val response = repository.generateText(text)
                response.fold(
                    onSuccess = { generatedText ->
                        Timber.d("Received response: $generatedText")
                        addMessage(Message(text = generatedText, isUser = false))
                    },
                    onFailure = { error ->
                        Timber.e(error, "Failed to generate response")
                        addMessage(Message(text = "Sorry, I couldn't generate a response. Please try again.", isUser = false))
                    }
                )
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    private fun addMessage(message: Message) {
        val currentMessages = _messages.value.orEmpty().toMutableList()
        currentMessages.add(message)
        _messages.value = currentMessages
    }
}
