package com.example.belajar

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.belajar.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->

            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left, systemBars.top, systemBars.right, systemBars.bottom
            )
            insets
        }

        binding.buttonRegister.setOnClickListener {

            val username = binding.editTextUsername.text.toString()
            val fullName = binding.editTextFullName.text.toString()
            val password = binding.editTextPassword.text.toString()
            val confirmPassword = binding.editTextKPassword.text.toString()

            if (username.isEmpty()) {
                Toast.makeText(
                    this,
                    "Mohon isi username",
                    Toast.LENGTH_SHORT
                ).show()
            } else if (fullName.isEmpty()) {
                Toast.makeText(
                    this,
                    "Mohon isi full name",
                    Toast.LENGTH_SHORT
                ).show()
            } else if (password.isEmpty()) {
                Toast.makeText(
                    this,
                    "Mohon isi password",
                    Toast.LENGTH_SHORT
                ).show()
            } else if (confirmPassword.isEmpty()) {
                Toast.makeText(
                    this,
                    "Mohon isi konfirmasi password",
                    Toast.LENGTH_SHORT
                ).show()
            } else if (password != confirmPassword) {
                Toast.makeText(
                    this,
                    "Password tidak sama!",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "Username: $username\nPassword: $password",
                    Toast.LENGTH_LONG
                ).show()

                val intent = Intent(this, LoginActivity::class.java)

                intent.putExtra("USERNAME", username)
                intent.putExtra("PASSWORD", password)
                intent.putExtra("FULLNAME", fullName)

                startActivity(intent)
            }
        }
    }
}