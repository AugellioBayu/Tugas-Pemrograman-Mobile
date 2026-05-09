package com.example.belajar

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.belajar.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->

            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left, systemBars.top, systemBars.right, systemBars.bottom
            )
            insets
        }

        val savedUsername = intent.getStringExtra("USERNAME")
        val savedPassword = intent.getStringExtra("PASSWORD")
        val fullName = intent.getStringExtra("FULLNAME")

        binding.buttonLogin.setOnClickListener {

            val username = binding.editTextUsername.text.toString()
            val password = binding.editTextPassword.text.toString()

            if (username.isEmpty()) {
                Toast.makeText(
                    this,
                    "Mohon isi username",
                    Toast.LENGTH_SHORT
                ).show()
            } else if (password.isEmpty()) {
                Toast.makeText(
                    this,
                    "Mohon isi password",
                    Toast.LENGTH_SHORT
                ).show()
            } else if (username != savedUsername || password != savedPassword) {
                Toast.makeText(
                    this,
                    "Username atau password salah",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "LOGIN BERHASIL",
                    Toast.LENGTH_SHORT
                ).show()
                val intent =
                    Intent(this, HomePage::class.java)

                intent.putExtra("FULLNAME", fullName)
                startActivity(intent)
            }
        }
    }
}