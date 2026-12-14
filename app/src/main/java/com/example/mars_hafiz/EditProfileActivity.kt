package com.example.mars_hafiz

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mars_hafiz.databinding.ActivityEditProfileBinding

class EditProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityEditProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.toolbar.setNavigationOnClickListener { finish() }

        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)
        val curNama = sharedPref.getString("user_nama", "Hafiz PCR") ?: "Hafiz PCR"
        val curEmail = sharedPref.getString("user_email", "hafiz@caltex.ac.id") ?: "hafiz@caltex.ac.id"
        val curNoHp = sharedPref.getString("user_nohp", "081234567890") ?: "081234567890"
        val curFav = sharedPref.getString("user_fav", "☕ Espresso Lover") ?: "☕ Espresso Lover"

        binding.etEditNama.setText(curNama)
        binding.etEditEmail.setText(curEmail)
        binding.etEditNoHp.setText(curNoHp)
        binding.etEditFavorit.setText(curFav)

        binding.btnSaveProfile.setOnClickListener {
            val nama = binding.etEditNama.text.toString().trim()
            val email = binding.etEditEmail.text.toString().trim()
            val noHp = binding.etEditNoHp.text.toString().trim()
            val fav = binding.etEditFavorit.text.toString().trim()

            if (nama.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Nama dan Email wajib diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            sharedPref.edit()
                .putString("user_nama", nama)
                .putString("user_email", email)
                .putString("user_nohp", noHp)
                .putString("user_fav", fav)
                .apply()

            Toast.makeText(this, "Profil berhasil diperbarui!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
