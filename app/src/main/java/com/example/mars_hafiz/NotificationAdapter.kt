package com.example.mars_hafiz

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class NotificationAdapter(
    private val listNotif: List<NotificationModel>
) : RecyclerView.Adapter<NotificationAdapter.NotifViewHolder>() {

    class NotifViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvJudul: TextView = itemView.findViewById(R.id.tvJudulNotif)
        val tvPesan: TextView = itemView.findViewById(R.id.tvPesanNotif)
        val tvWaktu: TextView = itemView.findViewById(R.id.tvWaktuNotif)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotifViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_notification, parent, false)
        return NotifViewHolder(view)
    }

    override fun onBindViewHolder(holder: NotifViewHolder, position: Int) {
        val notif = listNotif[position]
        holder.tvJudul.text = notif.judul
        holder.tvPesan.text = notif.pesan
        holder.tvWaktu.text = notif.waktu
    }

    override fun getItemCount(): Int = listNotif.size
}
