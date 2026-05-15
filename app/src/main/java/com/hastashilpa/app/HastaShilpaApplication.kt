package com.hastashilpa.app

import android.app.Application
import android.util.Log
import com.google.firebase.FirebaseApp

class HastaShilpaApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        // Initialize Firebase
        try {
            FirebaseApp.initializeApp(this)
            Log.d("HastaShilpa", "Firebase initialized successfully")
        } catch (e: Exception) {
            Log.e("HastaShilpa", "Failed to initialize Firebase", e)
        }
    }
}