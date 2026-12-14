package com.example.mars_hafiz

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mars_hafiz.databinding.ActivityPromoBinding
import com.example.mars_hafiz.pertemuan4.FourthActivity

class PromoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPromoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityPromoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.toolbar.setNavigationOnClickListener { finish() }

        val promoList = listOf(
            PromoModel(
                judul = "Diskon Mahasiswa PCR 50%",
                kode = "PCR50OFF",
                diskon = "Diskon 50%",
                deskripsi = "Khusus mahasiswa & dosen PCR untuk semua varian Gadocaa Coffee.",
                berlakuHingga = "31 Des 2025"
            ),
            PromoModel(
                judul = "Buy 1 Get 1 Free Espresso",
                kode = "B1G1PCR",
                diskon = "B1G1 Free",
                deskripsi = "Beli 1 Gadocaa Espresso gratis 1 varian Americano Ice.",
                berlakuHingga = "15 Nov 2025"
            ),
            PromoModel(
                judul = "Cashback 30% QRIS",
                kode = "QRISGADOCAA",
                diskon = "Cashback 30%",
                deskripsi = "Khusus pembayaran via QRIS Gadocaa di kasir PCR Rumbai.",
                berlakuHingga = "28 Feb 2026"
            ),
            PromoModel(
                judul = "Voucher Nugas Malam",
                kode = "NUGASPCR",
                diskon = "Potongan 10rb",
                deskripsi = "Potongan Rp 10.000 untuk pembelian di atas jam 18:00 WIB.",
                berlakuHingga = "30 Des 2025"
            )
        )

        val adapter = PromoAdapter(promoList) { promo ->
            Toast.makeText(this, "Voucher '${promo.kode}' dipasang! Menuju Katalog Menu...", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, FourthActivity::class.java)
            startActivity(intent)
        }

        binding.rvPromo.layoutManager = LinearLayoutManager(this)
        binding.rvPromo.adapter = adapter
    }
}
