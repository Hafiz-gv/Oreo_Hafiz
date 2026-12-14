package com.example.mars_hafiz.pertemuan4

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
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
import com.example.mars_hafiz.data.model.MenuSupabaseModel
import com.example.mars_hafiz.data.model.OrderModel
import com.example.mars_hafiz.databinding.ActivityFourthBinding
import com.example.mars_hafiz.databinding.DialogMenuBinding
import com.example.mars_hafiz.databinding.DialogPesanBinding
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale

class FourthActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFourthBinding
    private lateinit var menuAdapter: MenuAdapter
    private var allMenuList: List<MenuSupabaseModel> = ArrayList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityFourthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()
        fetchMenus()

        binding.btnKembali.setOnClickListener {
            finish()
        }

        binding.btnTambahMenu.setOnClickListener {
            showMenuDialog(null)
        }

        binding.etSearchMenu.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterMenu(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun setupRecyclerView() {
        menuAdapter = MenuAdapter(
            listMenu = emptyList(),
            onPesanClick = { menu -> showOrderDialog(menu) },
            onEditClick = { menu -> showMenuDialog(menu) },
            onDeleteClick = { menu -> confirmDeleteMenu(menu) },
            onItemClick = { menu ->
                val intent = android.content.Intent(this, com.example.mars_hafiz.MenuDetailActivity::class.java)
                intent.putExtra("NAMA_MENU", menu.nama_menu)
                intent.putExtra("HARGA_MENU", menu.harga)
                intent.putExtra("DESKRIPSI_MENU", menu.deskripsi)
                startActivity(intent)
            }
        )
        binding.rvMenu.layoutManager = LinearLayoutManager(this)
        binding.rvMenu.adapter = menuAdapter
    }

    private fun fetchMenus() {
        lifecycleScope.launch {
            try {
                val response = ApiClient.apiService.getMenus()
                if (response.isSuccessful) {
                    allMenuList = response.body() ?: emptyList()
                    val currentQuery = binding.etSearchMenu.text.toString()
                    filterMenu(currentQuery)
                } else {
                    Toast.makeText(
                        this@FourthActivity,
                        "Gagal mengambil menu: ${response.code()}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@FourthActivity,
                    "Kesalahan jaringan: ${e.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun filterMenu(query: String) {
        val q = query.lowercase().trim()
        val filtered = if (q.isEmpty()) {
            allMenuList
        } else {
            allMenuList.filter {
                it.nama_menu.lowercase().contains(q) ||
                        it.kategori.lowercase().contains(q) ||
                        it.deskripsi.lowercase().contains(q)
            }
        }
        menuAdapter.updateList(filtered)
    }

    private fun showMenuDialog(menuToEdit: MenuSupabaseModel?) {
        val dialogBinding = DialogMenuBinding.inflate(LayoutInflater.from(this))

        if (menuToEdit != null) {
            dialogBinding.tvDialogTitle.text = "Edit Menu Gadocaa"
            dialogBinding.etNamaMenu.setText(menuToEdit.nama_menu)
            dialogBinding.etKategori.setText(menuToEdit.kategori)
            dialogBinding.etHarga.setText(menuToEdit.harga.toString())
            dialogBinding.etDeskripsi.setText(menuToEdit.deskripsi)
        } else {
            dialogBinding.tvDialogTitle.text = "Tambah Menu Baru"
        }

        AlertDialog.Builder(this)
            .setView(dialogBinding.root)
            .setPositiveButton("Simpan") { dialog, _ ->
                val nama = dialogBinding.etNamaMenu.text.toString().trim()
                val kategori = dialogBinding.etKategori.text.toString().trim()
                val hargaStr = dialogBinding.etHarga.text.toString().trim()
                val deskripsi = dialogBinding.etDeskripsi.text.toString().trim()

                if (nama.isEmpty() || kategori.isEmpty() || hargaStr.isEmpty()) {
                    Toast.makeText(this, "Nama, kategori, dan harga wajib diisi", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                val harga = hargaStr.toIntOrNull() ?: 0

                if (menuToEdit == null) {
                    createMenu(MenuSupabaseModel(
                        nama_menu = nama,
                        kategori = kategori,
                        harga = harga,
                        deskripsi = deskripsi
                    ))
                } else {
                    menuToEdit.id?.let { id ->
                        updateMenu(id, MenuSupabaseModel(
                            nama_menu = nama,
                            kategori = kategori,
                            harga = harga,
                            deskripsi = deskripsi
                        ))
                    }
                }
                dialog.dismiss()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun createMenu(menu: MenuSupabaseModel) {
        lifecycleScope.launch {
            try {
                val response = ApiClient.apiService.createMenu(menu)
                if (response.isSuccessful) {
                    Toast.makeText(this@FourthActivity, "Menu berhasil ditambahkan!", Toast.LENGTH_SHORT).show()
                    fetchMenus()
                } else {
                    Toast.makeText(this@FourthActivity, "Gagal tambah menu: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@FourthActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun updateMenu(id: Int, menu: MenuSupabaseModel) {
        lifecycleScope.launch {
            try {
                val response = ApiClient.apiService.updateMenu("eq.$id", menu)
                if (response.isSuccessful) {
                    Toast.makeText(this@FourthActivity, "Menu berhasil diperbarui!", Toast.LENGTH_SHORT).show()
                    fetchMenus()
                } else {
                    Toast.makeText(this@FourthActivity, "Gagal update menu: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@FourthActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun confirmDeleteMenu(menu: MenuSupabaseModel) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Menu")
            .setMessage("Apakah Anda yakin ingin menghapus menu '${menu.nama_menu}'?")
            .setPositiveButton("Hapus") { _, _ ->
                menu.id?.let { id ->
                    deleteMenu(id)
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun deleteMenu(id: Int) {
        lifecycleScope.launch {
            try {
                val response = ApiClient.apiService.deleteMenu("eq.$id")
                if (response.isSuccessful) {
                    Toast.makeText(this@FourthActivity, "Menu berhasil dihapus!", Toast.LENGTH_SHORT).show()
                    fetchMenus()
                } else {
                    Toast.makeText(this@FourthActivity, "Gagal hapus menu: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@FourthActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun showOrderDialog(menu: MenuSupabaseModel) {
        val dialogBinding = DialogPesanBinding.inflate(LayoutInflater.from(this))

        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)
        val defaultNamaPemesan = sharedPref.getString("user_nama", "") ?: ""

        val formatRp = NumberFormat.getCurrencyInstance(Locale("id", "ID"))

        dialogBinding.tvNamaMenuOrder.text = "Menu: ${menu.nama_menu} (${formatRp.format(menu.harga)})"
        dialogBinding.etNamaPemesan.setText(defaultNamaPemesan)

        fun recalculateTotal() {
            val jumlah = dialogBinding.etJumlah.text.toString().toIntOrNull() ?: 1
            val total = menu.harga * jumlah
            dialogBinding.tvTotalHargaCalculated.text = "Total Harga: ${formatRp.format(total)}"
        }

        recalculateTotal()

        dialogBinding.etJumlah.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                recalculateTotal()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        AlertDialog.Builder(this)
            .setView(dialogBinding.root)
            .setPositiveButton("Kirim Pesanan") { dialog, _ ->
                val namaPemesan = dialogBinding.etNamaPemesan.text.toString().trim()
                val jumlah = dialogBinding.etJumlah.text.toString().toIntOrNull() ?: 1

                if (namaPemesan.isEmpty() || jumlah <= 0) {
                    Toast.makeText(this, "Nama pemesan dan jumlah porsi valid wajib diisi", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                val totalHarga = menu.harga * jumlah
                val newOrder = OrderModel(
                    nama_pemesan = namaPemesan,
                    nama_menu = menu.nama_menu,
                    jumlah = jumlah,
                    total_harga = totalHarga,
                    status = "Diproses"
                )

                createOrderFromCatalog(newOrder)
                dialog.dismiss()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun createOrderFromCatalog(order: OrderModel) {
        lifecycleScope.launch {
            try {
                val response = ApiClient.apiService.createOrder(order)
                if (response.isSuccessful) {
                    Toast.makeText(this@FourthActivity, "Pesanan berhasil dibuat!", Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this@FourthActivity, "Gagal membuat pesanan: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@FourthActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
