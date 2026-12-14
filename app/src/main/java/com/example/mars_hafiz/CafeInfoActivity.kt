package com.example.mars_hafiz

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mars_hafiz.databinding.ActivityCafeInfoBinding

class CafeInfoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCafeInfoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCafeInfoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.btnOpenMaps.setOnClickListener {
            val gmmIntentUri = Uri.parse("geo:0.5708,101.4253?q=Politeknik+Caltex+Riau")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")
            try {
                startActivity(mapIntent)
            } catch (e: Exception) {
                // Fallback to browser map if app not installed
                val webMapIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://maps.google.com/?q=Politeknik+Caltex+Riau"))
                startActivity(webMapIntent)
            }
        }

        binding.btnWhatsAppBarista.setOnClickListener {
            val url = "https://wa.me/628123456789?text=Halo%20Barista%20Gadocaa,%20saya%20ingin%20tanya%20info%20menu"
            val waIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            try {
                startActivity(waIntent)
            } catch (e: Exception) {
                Toast.makeText(this, "Tidak dapat membuka WhatsApp", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
