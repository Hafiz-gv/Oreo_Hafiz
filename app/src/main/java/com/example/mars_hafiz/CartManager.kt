package com.example.mars_hafiz

data class CartItem(
    val namaMenu: String,
    val hargaSatuan: Int,
    var jumlah: Int,
    val ukuran: String,
    val gula: String,
    val catatan: String
) {
    val totalHarga: Int get() = (hargaSatuan + if (ukuran == "Large") 4000 else 0) * jumlah
}

object CartManager {
    val cartList = mutableListOf<CartItem>()

    fun addItem(item: CartItem) {
        val existing = cartList.find { it.namaMenu == item.namaMenu && it.ukuran == item.ukuran && it.gula == item.gula }
        if (existing != null) {
            existing.jumlah += item.jumlah
        } else {
            cartList.add(item)
        }
    }

    fun getTotalBayar(): Int {
        return cartList.sumOf { it.totalHarga }
    }

    fun clear() {
        cartList.clear()
    }
}
