package com.example.mars_hafiz

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.mars_hafiz.data.api.ApiClient
import com.example.mars_hafiz.data.model.UserModel
import com.example.mars_hafiz.databinding.ActivityRegisterBinding
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRegister.setOnClickListener {
            val nama = binding.etNama.text.toString().trim()
            val noHp = binding.etNoHp.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (nama.isEmpty() || noHp.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Sila isi semua ruangan!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            binding.btnRegister.isEnabled = false

            lifecycleScope.launch {
                try {
                    val newUser = UserModel(
                        nama = nama,
                        email = email,
                        password = password,
                        no_hp = noHp
                    )
                    val response = ApiClient.apiService.registerUser(newUser)
                    if (response.isSuccessful) {
                        Toast.makeText(
                            this@RegisterActivity,
                            "Registrasi Berhasil! Silakan Login.",
                            Toast.LENGTH_LONG
                        ).show()
                        val intent = Intent(this@RegisterActivity, AuthActivity::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        Toast.makeText(
                            this@RegisterActivity,
                            "Gagal Registrasi: ${response.code()} ${response.message()}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(
                        this@RegisterActivity,
                        "Terjadi Kesalahan: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                } finally {
                    binding.btnRegister.isEnabled = true
                }
            }
        }

        binding.btnToLogin?.setOnClickListener {
            val intent = Intent(this, AuthActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
