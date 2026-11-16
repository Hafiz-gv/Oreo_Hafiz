package com.example.mars_hafiz.pertemuan4

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mars_hafiz.R
import com.example.mars_hafiz.databinding.ActivityFourthBinding

class FourthActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFourthBinding
    private lateinit var menuAdapter: MenuAdapter
    private lateinit var allMenu: List<MenuModel>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityFourthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        allMenu = listOf(
            MenuModel("Kopi Gadoca", "Rp 18.000", R.drawable.gadoca),
            MenuModel("Roti Bakar", "Rp 15.000", R.drawable.gadoca),
            MenuModel("Matcha Latte", "Rp 22.000", R.drawable.gadoca),
            MenuModel("Americano Ice", "Rp 16.000", R.drawable.gadoca),
            MenuModel("Croissant Cokelat", "Rp 20.000", R.drawable.gadoca),
            MenuModel("Boba Milk Tea", "Rp 24.000", R.drawable.gadoca),
            MenuModel("French Fries", "Rp 14.000", R.drawable.gadoca)
        )

        menuAdapter = MenuAdapter(allMenu)
        binding.rvMenu.layoutManager = LinearLayoutManager(this)
        binding.rvMenu.adapter = menuAdapter

        binding.btnKembali.setOnClickListener {
            finish()
        }

        binding.etSearchMenu.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().lowercase().trim()
                val filtered = allMenu.filter {
                    it.nama.lowercase().contains(query)
                }
                menuAdapter.filterList(filtered)
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }
}