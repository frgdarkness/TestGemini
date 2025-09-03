package com.example.testgeminiapi

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.testgeminiapi.databinding.ActivityMainBinding
import com.example.testgeminiapi.ui.chat.ChatActivity
import com.example.testgeminiapi.ui.image.ImageGenerationActivity
import timber.log.Timber

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        Timber.d("MainActivity created")
        
        setupClickListeners()
    }
    
    private fun setupClickListeners() {
        binding.btnChat.setOnClickListener {
            Timber.d("Chat button clicked")
            startActivity(Intent(this, ChatActivity::class.java))
        }
        
        binding.btnGenerateImage.setOnClickListener {
            Timber.d("Generate Image button clicked")
            startActivity(Intent(this, ImageGenerationActivity::class.java))
        }
    }
}