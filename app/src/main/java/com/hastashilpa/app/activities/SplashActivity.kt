package com.hastashilpa.app.activities

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.hastashilpa.app.R

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        
        try {
            setContentView(R.layout.activity_splash)
            
            Handler(Looper.getMainLooper()).postDelayed({
                try {
                    startActivity(Intent(this, HomeActivity::class.java))
                    finish()
                } catch (e: Exception) {
                    Log.e("SplashActivity", "Error starting HomeActivity", e)
                    Toast.makeText(this, "Navigation error", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }, 2000)
        } catch (e: Exception) {
            Log.e("SplashActivity", "Error in onCreate", e)
            Toast.makeText(this, "Failed to load splash screen", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}