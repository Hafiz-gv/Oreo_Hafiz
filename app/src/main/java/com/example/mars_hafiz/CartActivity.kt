package com.example.mars_hafiz

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mars_hafiz.databinding.ActivityCartBinding
import java.text.NumberFormat
import java.util.Locale

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private lateinit var adapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.toolbar.setNavigationOnClickListener { finish() }

        // Mock items if cart is empty for testing convenience
        if (CartManager.cartList.isEmpty()) {
            CartManager.cartList.add(
                CartItem(
                    namaMenu = "Kopi Gadoca Espresso",
                    hargaSatuan = 18000,
                    jumlah = 2,
                    ukuran = "Large",
                    gula = "Normal Sugar",
                    catatan = "Es sedikit"
                )
            )
        }

        adapter = CartAdapter(CartManager.cartList) {
            updateCartSummary()
        }

        binding.rvCart.layoutManager = LinearLayoutManager(this)
        binding.rvCart.adapter = adapter

        updateCartSummary()

        binding.btnCheckout.setOnClickListener {
            if (CartManager.cartList.isEmpty()) {
                Toast.makeText(this, "Keranjang belanja kosong!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(this, CheckoutActivity::class.java)
            startActivity(intent)
        }
    }

    private fun updateCartSummary() {
        val total = CartManager.getTotalBayar()
        val formatRp = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
        binding.tvTotalCartPrice.text = formatRp.format(total)

        if (CartManager.cartList.isEmpty()) {
            binding.tvEmptyCart.visibility = View.VISIBLE
            binding.btnCheckout.isEnabled = false
        } else {
            binding.tvEmptyCart.visibility = View.GONE
            binding.btnCheckout.isEnabled = true
        }
    }
}
