package com.example.mars_hafiz

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mars_hafiz.databinding.ActivityOrderDetailBinding
import java.text.NumberFormat
import java.util.Locale

class OrderDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOrderDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityOrderDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.toolbar.setNavigationOnClickListener { finish() }

        val namaPemesan = intent.getStringExtra("NAMA_PEMESAN") ?: "Pelanggan"
        val namaMenu = intent.getStringExtra("NAMA_MENU") ?: "Kopi Gadoca"
        val jumlah = intent.getIntExtra("JUMLAH", 1)
        val totalHarga = intent.getIntExtra("TOTAL_HARGA", 18000)
        val status = intent.getStringExtra("STATUS") ?: "Diproses"

        binding.tvDetailOrderNamaPemesan.text = "Pemesan: $namaPemesan"
        binding.tvDetailOrderNamaMenu.text = "Menu: $namaMenu (x$jumlah)"

        val formatRp = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
        binding.tvDetailOrderTotal.text = "Total Harga: ${formatRp.format(totalHarga)}"
        binding.tvDetailOrderStatus.text = "Status: $status"

        if (status.equals("Siap Diambil", ignoreCase = true) || status.equals("Selesai", ignoreCase = true)) {
            binding.ivStep3Icon.setImageResource(android.R.drawable.checkbox_on_background)
            binding.tvStep3Title.text = "Siap Diambil di Meja Kasir (Selesai)"
        }

        binding.btnGiveReview.setOnClickListener {
            val intent = Intent(this, ReviewActivity::class.java)
            intent.putExtra("NAMA_MENU", namaMenu)
            startActivity(intent)
        }
    }
}
