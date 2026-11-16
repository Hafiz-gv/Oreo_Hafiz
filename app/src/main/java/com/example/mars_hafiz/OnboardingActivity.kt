package com.example.mars_hafiz

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2

data class OnboardingItem(val title: String, val desc: String, val imageRes: Int)

class OnboardingAdapter(private val items: List<OnboardingItem>) :
    RecyclerView.Adapter<OnboardingAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgOnboard)
        val title: TextView = view.findViewById(R.id.tvTitleOnboard)
        val desc: TextView = view.findViewById(R.id.tvDescOnboard)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_onboarding, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.img.setImageResource(item.imageRes)
        holder.title.text = item.title
        holder.desc.text = item.desc
    }

    override fun getItemCount(): Int = items.size
}

class OnboardingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        val viewPager = findViewById<ViewPager2>(R.id.viewPagerOnboarding)
        val btnNext = findViewById<Button>(R.id.btnNextOnboard)
        val tvSkip = findViewById<TextView>(R.id.tvSkip)

        val slides = listOf(
            OnboardingItem(
                "Selamat Datang di Gadocaa",
                "Nikmati racikan kopi lokal terbaik langsung di area Politeknik Caltex Riau, Rumbai.",
                R.drawable.gadoca
            ),
            OnboardingItem(
                "Pesan Cepat Tanpa Antre",
                "Pilih menu kopi dan camilan favoritmu dari kampus, kami siapkan tepat waktu.",
                R.drawable.gadoca
            ),
            OnboardingItem(
                "Promo Khusus Civitas PCR",
                "Dapatkan berbagai voucher diskon harian dan pengalaman tema Dark Mode yang nyaman.",
                R.drawable.gadoca
            )
        )

        viewPager.adapter = OnboardingAdapter(slides)

        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                btnNext.text = if (position == slides.size - 1) "Mulai Sekarang" else "Lanjut"
            }
        })

        val goToAuth = {
            startActivity(Intent(this, AuthActivity::class.java))
            finish()
        }

        btnNext.setOnClickListener {
            if (viewPager.currentItem + 1 < slides.size) {
                viewPager.currentItem += 1
            } else {
                goToAuth()
            }
        }

        tvSkip.setOnClickListener {
            goToAuth()
        }
    }
}