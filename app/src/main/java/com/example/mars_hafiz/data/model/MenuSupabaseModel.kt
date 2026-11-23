package com.example.mars_hafiz.data.model

import com.google.gson.annotations.SerializedName

data class MenuSupabaseModel(
    @SerializedName("id")
    val id: Int? = null,
    @SerializedName("nama_menu")
    val nama_menu: String,
    @SerializedName("kategori")
    val kategori: String,
    @SerializedName("harga")
    val harga: Int,
    @SerializedName("deskripsi")
    val deskripsi: String
)
