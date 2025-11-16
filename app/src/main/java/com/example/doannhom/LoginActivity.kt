package com.example.doannhom

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Khởi tạo PrefsHelper
        PrefsHelper.init(this)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        btnLogin.setOnClickListener {
            val user = etUsername.text.toString().trim()
            val pass = etPassword.text.toString().trim()

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Nhập username và password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (user == "admin" && pass == "admin") {
                // Admin login
                PrefsHelper.setCurrentUser("admin")
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            } else {
                // Normal user login / register nhanh
                PrefsHelper.setCurrentUser(user)
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }

        btnRegister.setOnClickListener {
            Toast.makeText(this, "Đăng ký nhanh: nhập username/password bất kỳ rồi nhấn Login", Toast.LENGTH_LONG).show()
        }
    }
}
