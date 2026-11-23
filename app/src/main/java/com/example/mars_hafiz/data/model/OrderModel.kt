package com.example.mars_hafiz.data.model

import com.google.gson.annotations.SerializedName

data class OrderModel(
    @SerializedName("id")
    val id: Int? = null,
    @SerializedName("nama_pemesan")
    val nama_pemesan: String,
    @SerializedName("nama_menu")
    val nama_menu: String,
    @SerializedName("jumlah")
    val jumlah: Int,
    @SerializedName("total_harga")
    val total_harga: Int,
    @SerializedName("status")
    val status: String
)
