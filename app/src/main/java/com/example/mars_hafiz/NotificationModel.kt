package com.example.mars_hafiz

data class NotificationModel(
    val judul: String,
    val pesan: String,
    val waktu: String,
    val isRead: Boolean = false
)
