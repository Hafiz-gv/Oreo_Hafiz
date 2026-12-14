package com.example.mars_hafiz

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mars_hafiz.databinding.ActivityNotificationBinding

class NotificationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNotificationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityNotificationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.toolbar.setNavigationOnClickListener { finish() }

        val notifList = listOf(
            NotificationModel(
                judul = "Pesanan Siap Diambil!",
                pesan = "Kopi Gadoca Espresso pesanan Anda sudah selesai diramu dan siap diambil di meja kasir PCR Rumbai.",
                waktu = "5 menit lalu"
            ),
            NotificationModel(
                judul = "Promo Spesial Civitas PCR 50%",
                pesan = "Gunakan kode 'PCR50OFF' untuk diskon 50% semua varian minuman kopi Gadocaa khusus mahasiswa & dosen.",
                waktu = "1 jam lalu"
            ),
            NotificationModel(
                judul = "Selamat Datang di Gadocaa App!",
                pesan = "Terima kasih telah bergabung dengan Gadocaa Coffee PCR. Nikmati kemudahan memesan kopi favoritmu secara digital.",
                waktu = "Kemarin"
            )
        )

        val adapter = NotificationAdapter(notifList)
        binding.rvNotifications.layoutManager = LinearLayoutManager(this)
        binding.rvNotifications.adapter = adapter
    }
}
