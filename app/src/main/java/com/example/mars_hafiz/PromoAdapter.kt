package com.example.mars_hafiz

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class PromoAdapter(
    private val listPromo: List<PromoModel>,
    private val onPakaiClick: (PromoModel) -> Unit
) : RecyclerView.Adapter<PromoAdapter.PromoViewHolder>() {

    class PromoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvJudul: TextView = itemView.findViewById(R.id.tvJudulPromo)
        val tvKode: TextView = itemView.findViewById(R.id.tvKodePromo)
        val tvDiskon: TextView = itemView.findViewById(R.id.tvDiskonPromo)
        val tvDeskripsi: TextView = itemView.findViewById(R.id.tvDeskripsiPromo)
        val tvBerlaku: TextView = itemView.findViewById(R.id.tvBerlakuPromo)
        val btnSalin: Button = itemView.findViewById(R.id.btnSalinKode)
        val btnPakai: Button = itemView.findViewById(R.id.btnPakaiPromo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PromoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_promo, parent, false)
        return PromoViewHolder(view)
    }

    override fun onBindViewHolder(holder: PromoViewHolder, position: Int) {
        val promo = listPromo[position]
        holder.tvJudul.text = promo.judul
        holder.tvKode.text = promo.kode
        holder.tvDiskon.text = promo.diskon
        holder.tvDeskripsi.text = promo.deskripsi
        holder.tvBerlaku.text = "Berlaku s/d ${promo.berlakuHingga}"

        holder.btnSalin.setOnClickListener {
            val clipboard = holder.itemView.context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("Kode Promo", promo.kode)
            clipboard.setPrimaryClip(clip)
            Toast.makeText(holder.itemView.context, "Kode '${promo.kode}' berhasil disalin!", Toast.LENGTH_SHORT).show()
        }

        holder.btnPakai.setOnClickListener {
            onPakaiClick(promo)
        }
    }

    override fun getItemCount(): Int = listPromo.size
}
