package com.example.mars_hafiz

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.mars_hafiz.data.api.ApiClient
import com.example.mars_hafiz.data.model.OrderModel
import com.example.mars_hafiz.databinding.ActivityCheckoutBinding
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale

class CheckoutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCheckoutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCheckoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.toolbar.setNavigationOnClickListener { finish() }

        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)
        val defaultNama = sharedPref.getString("user_nama", "Pelanggan Gadocaa") ?: "Pelanggan Gadocaa"
        binding.etCheckoutName.setText(defaultNama)

        val totalBayar = CartManager.getTotalBayar()
        val formatRp = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
        binding.tvSubtotal.text = formatRp.format(totalBayar)
        binding.tvTotalCheckout.text = formatRp.format(totalBayar)

        binding.btnPayOrder.setOnClickListener {
            val namaPemesan = binding.etCheckoutName.text.toString().trim()
            if (namaPemesan.isEmpty()) {
                Toast.makeText(this, "Nama pemesan tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val summaryMenu = if (CartManager.cartList.isNotEmpty()) {
                CartManager.cartList.joinToString(", ") { "${it.namaMenu} (${it.jumlah})" }
            } else {
                "Kopi Gadoca"
            }
            val totalJumlah = if (CartManager.cartList.isNotEmpty()) CartManager.cartList.sumOf { it.jumlah } else 1

            val newOrder = OrderModel(
                nama_pemesan = namaPemesan,
                nama_menu = summaryMenu,
                jumlah = totalJumlah,
                total_harga = totalBayar,
                status = "Diproses"
            )

            binding.btnPayOrder.isEnabled = false

            lifecycleScope.launch {
                try {
                    ApiClient.apiService.createOrder(newOrder)
                } catch (e: Exception) {
                    // Ignore or log error gracefully
                } finally {
                    CartManager.clear()
                    Toast.makeText(this@CheckoutActivity, "Pembayaran Berhasil!", Toast.LENGTH_SHORT).show()

                    val intent = Intent(this@CheckoutActivity, PaymentSuccessActivity::class.java)
                    intent.putExtra("NAMA_PEMESAN", namaPemesan)
                    intent.putExtra("TOTAL_BAYAR", totalBayar)
                    intent.putExtra("SUMMARY_MENU", summaryMenu)
                    startActivity(intent)
                    finish()
                }
            }
        }
    }
}
