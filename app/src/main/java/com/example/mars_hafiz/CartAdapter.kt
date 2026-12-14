package com.example.mars_hafiz

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.NumberFormat
import java.util.Locale

class CartAdapter(
    private val listCart: MutableList<CartItem>,
    private val onItemChanged: () -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tvNamaMenuCart)
        val tvDetail: TextView = itemView.findViewById(R.id.tvDetailCart)
        val tvHarga: TextView = itemView.findViewById(R.id.tvHargaCart)
        val tvJumlah: TextView = itemView.findViewById(R.id.tvJumlahCart)
        val btnMinus: Button = itemView.findViewById(R.id.btnMinusCart)
        val btnPlus: Button = itemView.findViewById(R.id.btnPlusCart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = listCart[position]
        holder.tvNama.text = item.namaMenu
        holder.tvDetail.text = "${item.ukuran} | ${item.gula}"

        val formatRp = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
        holder.tvHarga.text = formatRp.format(item.totalHarga)
        holder.tvJumlah.text = item.jumlah.toString()

        holder.btnPlus.setOnClickListener {
            item.jumlah++
            notifyItemChanged(position)
            onItemChanged()
        }

        holder.btnMinus.setOnClickListener {
            if (item.jumlah > 1) {
                item.jumlah--
                notifyItemChanged(position)
                onItemChanged()
            } else {
                listCart.removeAt(position)
                notifyItemRemoved(position)
                notifyItemRangeChanged(position, listCart.size)
                onItemChanged()
            }
        }
    }

    override fun getItemCount(): Int = listCart.size
}
