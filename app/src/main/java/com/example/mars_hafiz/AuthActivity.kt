package com.example.mars_hafiz

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.mars_hafiz.data.api.ApiClient
import com.example.mars_hafiz.databinding.ActivityAuthBinding
import kotlinx.coroutines.launch

class AuthActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAuthBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityAuthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)

        val isLogin = sharedPref.getBoolean("isLogin", false)
        if (isLogin) {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
            return
        }

        binding.btnRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        binding.btnLogin.setOnClickListener {
            val email = binding.etUsername.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                AlertDialog.Builder(this)
                    .setTitle("Peringatan")
                    .setMessage("Email dan Password tidak boleh kosong")
                    .setPositiveButton("OK", null)
                    .show()
                return@setOnClickListener
            }

            binding.btnLogin.isEnabled = false

            lifecycleScope.launch {
                try {
                    val response = ApiClient.apiService.loginUser("eq.$email", "eq.$password")
                    if (response.isSuccessful) {
                        val users = response.body()
                        if (!users.isNullOrEmpty()) {
                            val user = users[0]
                            sharedPref.edit()
                                .putBoolean("isLogin", true)
                                .putString("user_nama", user.nama)
                                .putString("user_email", user.email)
                                .apply()

                            Toast.makeText(
                                this@AuthActivity,
                                "Login Berhasil! Selamat Datang, ${user.nama}",
                                Toast.LENGTH_SHORT
                            ).show()

                            val intent = Intent(this@AuthActivity, MainActivity::class.java)
                            startActivity(intent)
                            finish()
                        } else {
                            AlertDialog.Builder(this@AuthActivity)
                                .setTitle("Gagal Login")
                                .setMessage("Email atau Password salah!")
                                .setPositiveButton("OK", null)
                                .show()
                        }
                    } else {
                        AlertDialog.Builder(this@AuthActivity)
                            .setTitle("Gagal Login")
                            .setMessage("Server error: ${response.code()} ${response.message()}")
                            .setPositiveButton("OK", null)
                            .show()
                    }
                } catch (e: Exception) {
                    AlertDialog.Builder(this@AuthActivity)
                        .setTitle("Koneksi Gagal")
                        .setMessage("Terjadi kesalahan: ${e.message}")
                        .setPositiveButton("OK", null)
                        .show()
                } finally {
                    binding.btnLogin.isEnabled = true
                }
            }
        }
    }
}
