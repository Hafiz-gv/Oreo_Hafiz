package com.example.mars_hafiz

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ReviewAdapter(
    private val listReview: List<ReviewModel>
) : RecyclerView.Adapter<ReviewAdapter.ReviewViewHolder>() {

    class ReviewViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tvNamaReviewer)
        val tvTanggal: TextView = itemView.findViewById(R.id.tvTanggalReview)
        val rbRating: RatingBar = itemView.findViewById(R.id.rbItemReview)
        val tvUlasan: TextView = itemView.findViewById(R.id.tvUlasanText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReviewViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_review, parent, false)
        return ReviewViewHolder(view)
    }

    override fun onBindViewHolder(holder: ReviewViewHolder, position: Int) {
        val review = listReview[position]
        holder.tvNama.text = review.namaUser
        holder.tvTanggal.text = review.tanggal
        holder.rbRating.rating = review.rating
        holder.tvUlasan.text = review.ulasan
    }

    override fun getItemCount(): Int = listReview.size
}
