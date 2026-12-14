package com.example.mars_hafiz

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.NumberFormat
import java.util.Locale

class FavoriteAdapter(
    private val listFavorite: MutableList<FavoriteModel>,
    private val onPesanClick: (FavoriteModel) -> Unit,
    private val onRemoveClick: (FavoriteModel, Int) -> Unit
) : RecyclerView.Adapter<FavoriteAdapter.FavoriteViewHolder>() {

    class FavoriteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tvFavoriteNama)
        val tvKategori: TextView = itemView.findViewById(R.id.tvFavoriteKategori)
        val tvHarga: TextView = itemView.findViewById(R.id.tvFavoriteHarga)
        val btnRemove: ImageButton = itemView.findViewById(R.id.btnRemoveFavorite)
        val btnPesan: Button = itemView.findViewById(R.id.btnPesanFavorite)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavoriteViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_favorite, parent, false)
        return FavoriteViewHolder(view)
    }

    override fun onBindViewHolder(holder: FavoriteViewHolder, position: Int) {
        val item = listFavorite[position]
        holder.tvNama.text = item.namaMenu
        holder.tvKategori.text = item.kategori

        val formatRp = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
        holder.tvHarga.text = formatRp.format(item.harga)

        holder.btnPesan.setOnClickListener {
            onPesanClick(item)
        }

        holder.btnRemove.setOnClickListener {
            val currentPos = holder.adapterPosition
            if (currentPos != RecyclerView.NO_POSITION) {
                onRemoveClick(item, currentPos)
            }
        }
    }

    override fun getItemCount(): Int = listFavorite.size
}
