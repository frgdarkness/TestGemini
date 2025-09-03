package com.example.testgeminiapi

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

@HiltAndroidApp
class GeminiApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        
        // Setup Timber for logging
//        if (BuildConfig.DEBUG) {
//            Timber.plant(Timber.DebugTree())
//        }
        
        Timber.d("GeminiApplication created")
    }
}
