package com.example.practicegoogleplaces

import android.app.Application
import android.util.Log
import com.google.android.libraries.places.api.Places
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class Application: Application() {

    override fun onCreate() {
        super.onCreate()

        val apiKey = BuildConfig.PLACES_API_KEY

        if (apiKey.isEmpty() || apiKey == "DEFAULT_API_KEY") {
            Log.e("Places", "No API key found")
            return
        }

        // Initialize Places SDK
        Places.initializeWithNewPlacesApiEnabled(applicationContext, apiKey)
    }
}