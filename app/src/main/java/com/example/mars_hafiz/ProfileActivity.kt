package com.example.mars_hafiz

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.example.mars_hafiz.pertemuan_5.FifthActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.switchmaterial.SwitchMaterial

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val switchDarkMode = findViewById<SwitchMaterial>(R.id.switchDarkMode)
        val isDarkMode = AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES
        switchDarkMode?.isChecked = isDarkMode

        switchDarkMode?.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }

        findViewById<View>(R.id.btnMemberCard)?.setOnClickListener {
            val intent = Intent(this, MemberCardActivity::class.java)
            startActivity(intent)
        }

        findViewById<View>(R.id.btnEditProfile)?.setOnClickListener {
            val intent = Intent(this, EditProfileActivity::class.java)
            startActivity(intent)
        }

        findViewById<View>(R.id.btnAboutApp)?.setOnClickListener {
            val intent = Intent(this, AboutAppActivity::class.java)
            startActivity(intent)
        }

        findViewById<View>(R.id.btnFavorites)?.setOnClickListener {
            val intent = Intent(this, FavoritesActivity::class.java)
            startActivity(intent)
        }

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav?.selectedItemId = R.id.navigation_profile

        bottomNav?.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                    true
                }
                R.id.navigation_pesanan -> {
                    val intent = Intent(this, FifthActivity::class.java)
                    startActivity(intent)
                    finish()
                    true
                }
                R.id.navigation_profile -> true
                else -> false
            }
        }
    }

    override fun onStart() {
        super.onStart()
        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)
        val userNama = sharedPref.getString("user_nama", "GADOCA") ?: "GADOCA"
        val userEmail = sharedPref.getString("user_email", "hafiz@caltex.ac.id") ?: "hafiz@caltex.ac.id"
        val userFav = sharedPref.getString("user_fav", "☕ Coffee Lover / Reguler Member") ?: "☕ Coffee Lover / Reguler Member"

        findViewById<TextView>(R.id.tvProfileName)?.text = userNama
        findViewById<TextView>(R.id.tvProfileEmail)?.text = userEmail
        findViewById<TextView>(R.id.tvProfileFav)?.text = userFav
    }
}
