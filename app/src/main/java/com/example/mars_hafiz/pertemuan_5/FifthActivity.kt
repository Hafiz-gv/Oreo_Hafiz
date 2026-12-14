package com.example.mars_hafiz.pertemuan_5

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mars_hafiz.R
import com.example.mars_hafiz.data.api.ApiClient
import com.example.mars_hafiz.data.model.OrderModel
import com.example.mars_hafiz.databinding.ActivityFifthBinding
import com.example.mars_hafiz.databinding.DialogOrderBinding
import kotlinx.coroutines.launch

class FifthActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFifthBinding
    private lateinit var orderAdapter: OrderAdapter
    private val statusList = listOf("Diproses", "Siap Diambil", "Selesai")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityFifthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()
        fetchOrders()

        binding.btnKembali.setOnClickListener {
            finish()
        }

        binding.btnTambahOrder.setOnClickListener {
            showOrderDialog(null)
        }
    }

    private fun setupRecyclerView() {
        orderAdapter = OrderAdapter(
            listOrder = emptyList(),
            onEditClick = { order -> showOrderDialog(order) },
            onDeleteClick = { order -> confirmDeleteOrder(order) },
            onItemClick = { order ->
                val intent = android.content.Intent(this, com.example.mars_hafiz.OrderDetailActivity::class.java)
                intent.putExtra("NAMA_PEMESAN", order.nama_pemesan)
                intent.putExtra("NAMA_MENU", order.nama_menu)
                intent.putExtra("JUMLAH", order.jumlah)
                intent.putExtra("TOTAL_HARGA", order.total_harga)
                intent.putExtra("STATUS", order.status)
                startActivity(intent)
            }
        )
        binding.rvOrders.layoutManager = LinearLayoutManager(this)
        binding.rvOrders.adapter = orderAdapter
    }

    private fun fetchOrders() {
        lifecycleScope.launch {
            try {
                val response = ApiClient.apiService.getOrders()
                if (response.isSuccessful) {
                    val orders = response.body() ?: emptyList()
                    orderAdapter.updateList(orders)
                    if (orders.isEmpty()) {
                        binding.tvEmptyOrders.visibility = View.VISIBLE
                    } else {
                        binding.tvEmptyOrders.visibility = View.GONE
                    }
                } else {
                    Toast.makeText(
                        this@FifthActivity,
                        "Gagal mengambil pesanan: ${response.code()}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@FifthActivity,
                    "Kesalahan jaringan: ${e.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun showOrderDialog(orderToEdit: OrderModel?) {
        val dialogBinding = DialogOrderBinding.inflate(LayoutInflater.from(this))

        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)
        val defaultNamaPemesan = sharedPref.getString("user_nama", "") ?: ""

        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, statusList)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        dialogBinding.spOrderStatus.adapter = spinnerAdapter

        if (orderToEdit != null) {
            dialogBinding.tvOrderDialogTitle.text = "Ubah Pesanan"
            dialogBinding.etOrderNamaPemesan.setText(orderToEdit.nama_pemesan)
            dialogBinding.etOrderNamaMenu.setText(orderToEdit.nama_menu)
            dialogBinding.etOrderJumlah.setText(orderToEdit.jumlah.toString())

            val hargaSatuan = if (orderToEdit.jumlah > 0) orderToEdit.total_harga / orderToEdit.jumlah else 0
            dialogBinding.etOrderHargaSatuan.setText(hargaSatuan.toString())

            val statusIndex = statusList.indexOf(orderToEdit.status).takeIf { it >= 0 } ?: 0
            dialogBinding.spOrderStatus.setSelection(statusIndex)
        } else {
            dialogBinding.tvOrderDialogTitle.text = "Buat Pesanan Baru"
            dialogBinding.etOrderNamaPemesan.setText(defaultNamaPemesan)
            dialogBinding.spOrderStatus.setSelection(0)
        }

        AlertDialog.Builder(this)
            .setView(dialogBinding.root)
            .setPositiveButton("Simpan") { dialog, _ ->
                val namaPemesan = dialogBinding.etOrderNamaPemesan.text.toString().trim()
                val namaMenu = dialogBinding.etOrderNamaMenu.text.toString().trim()
                val jumlahStr = dialogBinding.etOrderJumlah.text.toString().trim()
                val hargaSatuanStr = dialogBinding.etOrderHargaSatuan.text.toString().trim()
                val selectedStatus = dialogBinding.spOrderStatus.selectedItem?.toString() ?: "Diproses"

                if (namaPemesan.isEmpty() || namaMenu.isEmpty() || jumlahStr.isEmpty()) {
                    Toast.makeText(this, "Semua field wajib diisi", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                val jumlah = jumlahStr.toIntOrNull() ?: 1
                val hargaSatuan = hargaSatuanStr.toIntOrNull() ?: 0
                val totalHarga = hargaSatuan * jumlah

                if (orderToEdit == null) {
                    createOrder(OrderModel(
                        nama_pemesan = namaPemesan,
                        nama_menu = namaMenu,
                        jumlah = jumlah,
                        total_harga = totalHarga,
                        status = selectedStatus
                    ))
                } else {
                    orderToEdit.id?.let { id ->
                        updateOrder(id, OrderModel(
                            nama_pemesan = namaPemesan,
                            nama_menu = namaMenu,
                            jumlah = jumlah,
                            total_harga = totalHarga,
                            status = selectedStatus
                        ))
                    }
                }
                dialog.dismiss()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun createOrder(order: OrderModel) {
        lifecycleScope.launch {
            try {
                val response = ApiClient.apiService.createOrder(order)
                if (response.isSuccessful) {
                    Toast.makeText(this@FifthActivity, "Pesanan berhasil dibuat!", Toast.LENGTH_SHORT).show()
                    fetchOrders()
                } else {
                    Toast.makeText(this@FifthActivity, "Gagal buat pesanan: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@FifthActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun updateOrder(id: Int, order: OrderModel) {
        lifecycleScope.launch {
            try {
                val response = ApiClient.apiService.updateOrder("eq.$id", order)
                if (response.isSuccessful) {
                    Toast.makeText(this@FifthActivity, "Pesanan berhasil diperbarui!", Toast.LENGTH_SHORT).show()
                    fetchOrders()
                } else {
                    Toast.makeText(this@FifthActivity, "Gagal perbarui pesanan: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@FifthActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun confirmDeleteOrder(order: OrderModel) {
        AlertDialog.Builder(this)
            .setTitle("Batalkan Pesanan")
            .setMessage("Apakah Anda yakin ingin membatalkan pesanan '${order.nama_menu}'?")
            .setPositiveButton("Ya, Batalkan") { _, _ ->
                order.id?.let { id ->
                    deleteOrder(id)
                }
            }
            .setNegativeButton("Tidak", null)
            .show()
    }

    private fun deleteOrder(id: Int) {
        lifecycleScope.launch {
            try {
                val response = ApiClient.apiService.deleteOrder("eq.$id")
                if (response.isSuccessful) {
                    Toast.makeText(this@FifthActivity, "Pesanan berhasil dibatalkan!", Toast.LENGTH_SHORT).show()
                    fetchOrders()
                } else {
                    Toast.makeText(this@FifthActivity, "Gagal batalkan pesanan: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@FifthActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
