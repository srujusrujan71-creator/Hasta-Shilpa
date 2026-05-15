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

class RegisterActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var etConfirmPassword: TextInputEditText
    private lateinit var btnRegister: MaterialButton
    private lateinit var btnGoToLogin: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        
        try {
            setContentView(R.layout.activity_register)
        } catch (e: Exception) {
            Log.e("RegisterActivity", "Failed to set layout", e)
            finish()
            return
        }

        try {
            auth = FirebaseAuth.getInstance()

            etEmail = findViewById(R.id.etEmail)
            etPassword = findViewById(R.id.etPassword)
            etConfirmPassword = findViewById(R.id.etConfirmPassword)
            btnRegister = findViewById(R.id.btnRegister)
            btnGoToLogin = findViewById(R.id.btnGoToLogin)

            btnRegister.setOnClickListener {
                registerUser()
            }

            btnGoToLogin.setOnClickListener {
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
        } catch (e: Exception) {
            Log.e("RegisterActivity", "Error initializing activity", e)
            Toast.makeText(this, "App initialization failed", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun registerUser() {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()
        val confirmPassword = etConfirmPassword.text.toString().trim()

        if (email.isEmpty()) {
            etEmail.error = "Please enter email"
            return
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Please enter valid email"
            return
        }
        if (password.isEmpty()) {
            etPassword.error = "Please enter password"
            return
        }
        if (password.length < 6) {
            etPassword.error = "Password must be at least 6 characters"
            return
        }
        if (password != confirmPassword) {
            etConfirmPassword.error = "Passwords do not match"
            return
        }

        btnRegister.isEnabled = false
        btnRegister.text = "Registering..."

        try {
            auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this) { task ->
                    btnRegister.isEnabled = true
                    btnRegister.text = "Register"

                    if (task.isSuccessful) {
                        Toast.makeText(this, "Registration successful!", Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this, LoginActivity::class.java))
                        finish()
                    } else {
                        val errorMsg = task.exception?.message ?: "Unknown error"
                        Log.e("RegisterActivity", "Registration failed: $errorMsg")
                        Toast.makeText(this, "Registration failed: $errorMsg", Toast.LENGTH_SHORT).show()
                    }
                }
        } catch (e: Exception) {
            btnRegister.isEnabled = true
            btnRegister.text = "Register"
            Log.e("RegisterActivity", "Exception during registration", e)
            Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }
}