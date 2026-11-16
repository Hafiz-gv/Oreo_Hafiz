package com.example.mars_hafiz.pertemuan4
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.mars_hafiz.R

class MenuAdapter(private var listMenu: List<MenuModel>) :
    RecyclerView.Adapter<MenuAdapter.MenuViewHolder>() {

    class MenuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgMenu: ImageView = itemView.findViewById(R.id.imgMenu)
        val tvNamaMenu: TextView = itemView.findViewById(R.id.tvNamaMenu)
        val tvHargaMenu: TextView = itemView.findViewById(R.id.tvHargaMenu)
        val btnPesanItem: Button = itemView.findViewById(R.id.btnPesanItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_menu, parent, false)
        return MenuViewHolder(view)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        val menu = listMenu[position]
        holder.tvNamaMenu.text = menu.nama
        holder.tvHargaMenu.text = menu.harga
        holder.imgMenu.setImageResource(menu.gambarResId)

        holder.btnPesanItem.setOnClickListener {
            Toast.makeText(
                holder.itemView.context,
                "${menu.nama} telah ditambahkan ke pesanan!",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun getItemCount(): Int = listMenu.size

    fun filterList(filteredList: List<MenuModel>) {
        listMenu = filteredList
        notifyDataSetChanged()
    }
}