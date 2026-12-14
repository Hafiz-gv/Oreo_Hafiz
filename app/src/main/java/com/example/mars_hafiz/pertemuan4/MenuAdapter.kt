package com.example.mars_hafiz.pertemuan4

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mars_hafiz.R
import com.example.mars_hafiz.data.model.MenuSupabaseModel
import java.text.NumberFormat
import java.util.Locale

class MenuAdapter(
    private var listMenu: List<MenuSupabaseModel>,
    private val onPesanClick: (MenuSupabaseModel) -> Unit,
    private val onEditClick: (MenuSupabaseModel) -> Unit,
    private val onDeleteClick: (MenuSupabaseModel) -> Unit,
    private val onItemClick: ((MenuSupabaseModel) -> Unit)? = null
) : RecyclerView.Adapter<MenuAdapter.MenuViewHolder>() {

    class MenuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgMenu: ImageView = itemView.findViewById(R.id.imgMenu)
        val tvNamaMenu: TextView = itemView.findViewById(R.id.tvNamaMenu)
        val tvKategoriMenu: TextView = itemView.findViewById(R.id.tvKategoriMenu)
        val tvHargaMenu: TextView = itemView.findViewById(R.id.tvHargaMenu)
        val tvDeskripsiMenu: TextView = itemView.findViewById(R.id.tvDeskripsiMenu)
        val btnPesanItem: Button = itemView.findViewById(R.id.btnPesanItem)
        val btnEditMenu: ImageButton = itemView.findViewById(R.id.btnEditMenu)
        val btnDeleteMenu: ImageButton = itemView.findViewById(R.id.btnDeleteMenu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_menu, parent, false)
        return MenuViewHolder(view)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        val menu = listMenu[position]
        holder.tvNamaMenu.text = menu.nama_menu
        holder.tvKategoriMenu.text = menu.kategori

        val formatRp = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
        holder.tvHargaMenu.text = formatRp.format(menu.harga)
        holder.tvDeskripsiMenu.text = menu.deskripsi

        holder.imgMenu.setImageResource(R.drawable.gadoca)

        holder.itemView.setOnClickListener {
            onItemClick?.invoke(menu)
        }

        holder.btnPesanItem.setOnClickListener {
            onPesanClick(menu)
        }

        holder.btnEditMenu.setOnClickListener {
            onEditClick(menu)
        }

        holder.btnDeleteMenu.setOnClickListener {
            onDeleteClick(menu)
        }
    }

    override fun getItemCount(): Int = listMenu.size

    fun updateList(newList: List<MenuSupabaseModel>) {
        listMenu = newList
        notifyDataSetChanged()
    }
}
