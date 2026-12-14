package com.example.mars_hafiz

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mars_hafiz.databinding.ActivityMainBinding
import com.example.mars_hafiz.pertemuan4.FourthActivity
import com.example.mars_hafiz.pertemuan_13.ThirteenthActivity
import com.example.mars_hafiz.pertemuan_5.FifthActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.e("onCreate", "{MainActivity} dibuat pertama kali")

        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)
        val userNama = sharedPref.getString("user_nama", null)
        if (!userNama.isNullOrEmpty()) {
            binding.tvWelcome.text = "Selamat Datang, $userNama!"
        }

        // Header Notifikasi
        binding.btnNotif.setOnClickListener {
            val intent = Intent(this, NotificationActivity::class.java)
            startActivity(intent)
        }

        // Tombol Logout dengan AlertDialog
        binding.btnLogout.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Konfirmasi Logout")
                .setMessage("Apakah Anda yakin ingin keluar?")
                .setPositiveButton("Ya") { _, _ ->
                    sharedPref.edit().putBoolean("isLogin", false).apply()
                    val intent = Intent(this, AuthActivity::class.java)
                    startActivity(intent)
                    finish()
                }
                .setNegativeButton("Tidak", null)
                .show()
        }

        // Grid 1: Katalog Menu (FourthActivity)
        binding.btnToFourth.setOnClickListener {
            val intent = Intent(this, FourthActivity::class.java)
            startActivity(intent)
        }

        // Grid 2: Pesanan Saya (FifthActivity)
        binding.btnToFifth.setOnClickListener {
            val intent = Intent(this, FifthActivity::class.java)
            startActivity(intent)
        }

        // Grid 3: Voucher PCR (PromoActivity)
        binding.btnToPromo.setOnClickListener {
            val intent = Intent(this, PromoActivity::class.java)
            startActivity(intent)
        }

        // Grid 4: Lokasi Kafe (CafeInfoActivity)
        binding.btnToCafeInfo.setOnClickListener {
            val intent = Intent(this, CafeInfoActivity::class.java)
            startActivity(intent)
        }

        // Grid 5: Kamera & QR (ThirteenthActivity)
        binding.btnToThirteenth.setOnClickListener {
            val intent = Intent(this, ThirteenthActivity::class.java)
            startActivity(intent)
        }

        // Grid 6: Ulasan & Rating (ReviewActivity)
        binding.btnToReview.setOnClickListener {
            val intent = Intent(this, ReviewActivity::class.java)
            startActivity(intent)
        }

        // Bottom Navigation Bar
        binding.bottomNavigation.selectedItemId = R.id.navigation_home
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    Toast.makeText(this, "Anda berada di Home", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.navigation_pesanan -> {
                    val intent = Intent(this, FifthActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.navigation_profile -> {
                    val intent = Intent(this, ProfileActivity::class.java)
                    startActivity(intent)
                    true
                }
                else -> false
            }
        }
    }

    override fun onStart() {
        super.onStart()
        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)
        val userNama = sharedPref.getString("user_nama", null)
        if (!userNama.isNullOrEmpty()) {
            binding.tvWelcome.text = "Selamat Datang, $userNama!"
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.e("onDestroy", "{MainActivity} dihapus dari stack")
    }
}
