package com.hastashilpa.app.activities

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.auth.FirebaseAuth
import com.hastashilpa.app.R

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var btnLogin: MaterialButton
    private lateinit var btnGoToRegister: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        
        try {
            setContentView(R.layout.activity_login)
        } catch (e: Exception) {
            Log.e("LoginActivity", "Failed to set layout", e)
            finish()
            return
        }

        try {
            auth = FirebaseAuth.getInstance()

            // Check if user is already logged in
            if (auth.currentUser != null) {
                startActivity(Intent(this, SplashActivity::class.java))
                finish()
                return
            }

            etEmail = findViewById(R.id.etEmail)
            etPassword = findViewById(R.id.etPassword)
            btnLogin = findViewById(R.id.btnLogin)
            btnGoToRegister = findViewById(R.id.btnGoToRegister)

            btnLogin.setOnClickListener {
                loginUser()
            }

            btnGoToRegister.setOnClickListener {
                startActivity(Intent(this, RegisterActivity::class.java))
            }
        } catch (e: Exception) {
            Log.e("LoginActivity", "Error initializing activity", e)
            Toast.makeText(this, "App initialization failed", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun loginUser() {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()

        if (email.isEmpty()) {
            etEmail.error = "Please enter email"
            return
        }
        if (password.isEmpty()) {
            etPassword.error = "Please enter password"
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Please enter valid email"
            return
        }

        btnLogin.isEnabled = false
        btnLogin.text = "Logging in..."

        try {
            auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this) { task ->
                    btnLogin.isEnabled = true
                    btnLogin.text = "Login"

                    if (task.isSuccessful) {
                        Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this, SplashActivity::class.java))
                        finish()
                    } else {
                        val errorMsg = task.exception?.message ?: "Unknown error"
                        Log.e("LoginActivity", "Login failed: $errorMsg")
                        Toast.makeText(this, "Login failed: $errorMsg", Toast.LENGTH_SHORT).show()
                    }
                }
        } catch (e: Exception) {
            btnLogin.isEnabled = true
            btnLogin.text = "Login"
            Log.e("LoginActivity", "Exception during login", e)
            Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }
}