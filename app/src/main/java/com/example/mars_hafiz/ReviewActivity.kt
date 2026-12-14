package com.example.mars_hafiz

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mars_hafiz.databinding.ActivityReviewBinding

class ReviewActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReviewBinding
    private val reviewList = mutableListOf<ReviewModel>()
    private lateinit var adapter: ReviewAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityReviewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.toolbar.setNavigationOnClickListener { finish() }

        val namaMenu = intent.getStringExtra("NAMA_MENU") ?: "Kopi Gadocaa"
        binding.tvReviewTargetMenu.text = "Beri Ulasan: $namaMenu"

        // Initial Reviews
        reviewList.add(ReviewModel("Budi Santoso (PCR 2022)", 5f, "Hari ini", "Kopi Gadoca rasanya sangat mantap, pas banget nemenin nugas malam di laboratorium PCR."))
        reviewList.add(ReviewModel("Siti Rahma (Dosen)", 5f, "Kemarin", "Pelayanan cepat, rasa kopi arabikanya harum dan gula arennya pas! Recomended banget."))
        reviewList.add(ReviewModel("Rian Pratama", 4.5f, "3 Hari lalu", "Tempat kafe bersih, Wi-Fi kencang, roti bakarnya krispi dan enak."))

        adapter = ReviewAdapter(reviewList)
        binding.rvReviews.layoutManager = LinearLayoutManager(this)
        binding.rvReviews.adapter = adapter

        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)
        val userNama = sharedPref.getString("user_nama", "Pelanggan PCR") ?: "Pelanggan PCR"

        binding.btnSubmitReview.setOnClickListener {
            val rating = binding.rbUserRating.rating
            val ulasanText = binding.etUserReviewText.text.toString().trim()

            if (ulasanText.isEmpty()) {
                Toast.makeText(this, "Tuliskan komentar/ulasan Anda dahulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val newReview = ReviewModel(
                namaUser = userNama,
                rating = rating,
                tanggal = "Baru saja",
                ulasan = ulasanText
            )

            reviewList.add(0, newReview)
            adapter.notifyItemInserted(0)
            binding.rvReviews.scrollToPosition(0)

            binding.etUserReviewText.setText("")
            Toast.makeText(this, "Terima kasih atas ulasan Anda!", Toast.LENGTH_SHORT).show()
        }
    }
}
