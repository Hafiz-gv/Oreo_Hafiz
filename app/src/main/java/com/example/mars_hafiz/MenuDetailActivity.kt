package com.example.mars_hafiz

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mars_hafiz.databinding.ActivityMenuDetailBinding
import java.text.NumberFormat
import java.util.Locale

class MenuDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMenuDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMenuDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.toolbar.setNavigationOnClickListener { finish() }

        val namaMenu = intent.getStringExtra("NAMA_MENU") ?: "Kopi Gadoca"
        val hargaMenu = intent.getIntExtra("HARGA_MENU", 18000)
        val deskripsiMenu = intent.getStringExtra("DESKRIPSI_MENU") ?: "Kopi racikan nikmat khas Gadocaa PCR Rumbai."

        binding.tvNamaMenuDetail.text = namaMenu

        val formatRp = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
        binding.tvHargaMenuDetail.text = formatRp.format(hargaMenu)
        binding.tvDeskripsiMenuDetail.text = deskripsiMenu

        binding.btnAddToCart.setOnClickListener {
            val ukuran = if (binding.rbLarge.isChecked) "Large" else "Regular"
            val gula = if (binding.rbLessSugar.isChecked) "Less Sugar (50%)" else "Normal Sugar"
            val catatan = binding.etCatatan.text.toString().trim()

            val newItem = CartItem(
                namaMenu = namaMenu,
                hargaSatuan = hargaMenu,
                jumlah = 1,
                ukuran = ukuran,
                gula = gula,
                catatan = catatan
            )

            CartManager.addItem(newItem)

            Toast.makeText(this, "'$namaMenu' berhasil ditambahkan ke keranjang!", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
