package com.hastashilpa.app

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.hastashilpa.app.activities.SplashActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Redirect to SplashActivity and close this one
        startActivity(Intent(this, SplashActivity::class.java))
        finish()
    }
}