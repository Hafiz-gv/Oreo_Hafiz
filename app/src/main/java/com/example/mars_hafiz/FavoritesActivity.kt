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
import com.example.mars_hafiz.databinding.ActivityFavoritesBinding

class FavoritesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFavoritesBinding
    private val favoriteList = mutableListOf<FavoriteModel>()
    private lateinit var adapter: FavoriteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityFavoritesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.toolbar.setNavigationOnClickListener { finish() }

        favoriteList.add(
            FavoriteModel(
                id = 1,
                namaMenu = "Kopi Gadoca Espresso",
                kategori = "Minuman Kopi",
                harga = 18000,
                deskripsi = "Kopi arabika racikan khas Gadocaa PCR Rumbai."
            )
        )
        favoriteList.add(
            FavoriteModel(
                id = 2,
                namaMenu = "Matcha Latte Ice",
                kategori = "Non-Kopi",
                harga = 22000,
                deskripsi = "Matcha Jepang segar manis pas."
            )
        )
        favoriteList.add(
            FavoriteModel(
                id = 3,
                namaMenu = "Croissant Cokelat",
                kategori = "Pastry / Snack",
                harga = 20000,
                deskripsi = "Pastry lezat renyah bermentega."
            )
        )

        adapter = FavoriteAdapter(
            listFavorite = favoriteList,
            onPesanClick = { fav ->
                val intent = Intent(this, MenuDetailActivity::class.java)
                intent.putExtra("NAMA_MENU", fav.namaMenu)
                intent.putExtra("HARGA_MENU", fav.harga)
                intent.putExtra("DESKRIPSI_MENU", fav.deskripsi)
                startActivity(intent)
            },
            onRemoveClick = { fav, pos ->
                favoriteList.removeAt(pos)
                adapter.notifyItemRemoved(pos)
                adapter.notifyItemRangeChanged(pos, favoriteList.size)
                Toast.makeText(this, "'${fav.namaMenu}' dihapus dari favorit", Toast.LENGTH_SHORT).show()
                if (favoriteList.isEmpty()) {
                    binding.tvEmptyFavorites.visibility = View.VISIBLE
                }
            }
        )

        binding.rvFavorites.layoutManager = LinearLayoutManager(this)
        binding.rvFavorites.adapter = adapter
    }
}
