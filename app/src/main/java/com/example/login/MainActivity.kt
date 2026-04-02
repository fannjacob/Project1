package com.example.login

import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var btnRegister: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        btnRegister = findViewById(R.id.btnRegister)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Email dan Password harus diisi!", Toast.LENGTH_SHORT).show()

            } else if (email == "fannyjacob61@gmail.com" && password == "123456") {
                Toast.makeText(this, "Login Berhasil", Toast.LENGTH_SHORT).show()

            } else if (email != "fannyjacob61@gmail.com" && password != "123456") {
                Toast.makeText(this, "Email dan Password salah", Toast.LENGTH_SHORT).show()

            } else if (email != "fannyjacob61@gmail.com"){
                Toast.makeText(this, "Email salah", Toast.LENGTH_SHORT).show()
            } else  {
                Toast.makeText(this, "Password salah", Toast.LENGTH_SHORT).show()
            }
        }
        btnRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}