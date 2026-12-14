package com.example.mars_hafiz

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mars_hafiz.databinding.ActivityPaymentSuccessBinding
import com.example.mars_hafiz.pertemuan_5.FifthActivity
import java.text.NumberFormat
import java.util.Locale
import kotlin.random.Random

class PaymentSuccessActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPaymentSuccessBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityPaymentSuccessBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val namaPemesan = intent.getStringExtra("NAMA_PEMESAN") ?: "Pelanggan"
        val totalBayar = intent.getIntExtra("TOTAL_BAYAR", 0)
        val menuSummary = intent.getStringExtra("SUMMARY_MENU") ?: "Pesanan Gadocaa"

        val queueNum = "A-" + String.format("%03d", Random.nextInt(1, 99))
        binding.tvQueueNumber.text = queueNum

        binding.tvSuccessCustomerName.text = namaPemesan
        binding.tvSuccessMenuSummary.text = menuSummary

        val formatRp = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
        binding.tvSuccessTotal.text = formatRp.format(totalBayar)

        binding.btnToMyOrders.setOnClickListener {
            val intent = Intent(this, FifthActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.btnToHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}
