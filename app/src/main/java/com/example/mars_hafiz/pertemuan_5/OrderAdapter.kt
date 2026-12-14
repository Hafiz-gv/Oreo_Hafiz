package com.example.mars_hafiz.pertemuan_5

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mars_hafiz.R
import com.example.mars_hafiz.data.model.OrderModel
import java.text.NumberFormat
import java.util.Locale

class OrderAdapter(
    private var listOrder: List<OrderModel>,
    private val onEditClick: (OrderModel) -> Unit,
    private val onDeleteClick: (OrderModel) -> Unit,
    private val onItemClick: ((OrderModel) -> Unit)? = null
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    class OrderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvOrderNamaPemesan: TextView = itemView.findViewById(R.id.tvOrderNamaPemesan)
        val tvOrderStatus: TextView = itemView.findViewById(R.id.tvOrderStatus)
        val tvOrderNamaMenu: TextView = itemView.findViewById(R.id.tvOrderNamaMenu)
        val tvOrderTotalHarga: TextView = itemView.findViewById(R.id.tvOrderTotalHarga)
        val btnEditOrder: Button = itemView.findViewById(R.id.btnEditOrder)
        val btnDeleteOrder: Button = itemView.findViewById(R.id.btnDeleteOrder)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val order = listOrder[position]
        holder.tvOrderNamaPemesan.text = order.nama_pemesan
        holder.tvOrderStatus.text = order.status
        holder.tvOrderNamaMenu.text = "${order.nama_menu} x ${order.jumlah}"

        val formatRp = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
        holder.tvOrderTotalHarga.text = "Total: ${formatRp.format(order.total_harga)}"

        when (order.status.lowercase(Locale.ROOT)) {
            "selesai" -> {
                holder.tvOrderStatus.setTextColor(Color.parseColor("#2E7D32"))
                holder.tvOrderStatus.setBackgroundColor(Color.parseColor("#E8F5E9"))
            }
            "siap diambil" -> {
                holder.tvOrderStatus.setTextColor(Color.parseColor("#1565C0"))
                holder.tvOrderStatus.setBackgroundColor(Color.parseColor("#E3F2FD"))
            }
            else -> { // "diproses"
                holder.tvOrderStatus.setTextColor(Color.parseColor("#EF6C00"))
                holder.tvOrderStatus.setBackgroundColor(Color.parseColor("#FFF3E0"))
            }
        }

        holder.itemView.setOnClickListener {
            onItemClick?.invoke(order)
        }

        holder.btnEditOrder.setOnClickListener {
            onEditClick(order)
        }

        holder.btnDeleteOrder.setOnClickListener {
            onDeleteClick(order)
        }
    }

    override fun getItemCount(): Int = listOrder.size

    fun updateList(newList: List<OrderModel>) {
        listOrder = newList
        notifyDataSetChanged()
    }
}
