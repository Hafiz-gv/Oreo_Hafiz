package com.example.mars_hafiz

import android.graphics.Bitmap
import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mars_hafiz.databinding.ActivityMemberCardBinding
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter

class MemberCardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMemberCardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMemberCardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.toolbar.setNavigationOnClickListener { finish() }

        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)
        val userNama = sharedPref.getString("user_nama", "Pelanggan Setia") ?: "Pelanggan Setia"
        val userEmail = sharedPref.getString("user_email", "member@gadocaa.com") ?: "member@gadocaa.com"

        binding.tvMemberName.text = userNama
        binding.tvMemberId.text = "ID: GAD-${(userEmail.hashCode() and 0xffff)}"

        val memberQrData = "GADOCAA_MEMBER:${userEmail}:${userNama}"
        try {
            val qrBitmap = generateMemberQr(memberQrData)
            binding.ivMemberQr.setImageBitmap(qrBitmap)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun generateMemberQr(text: String): Bitmap {
        val width = 400
        val height = 400
        val hints = mapOf(EncodeHintType.CHARACTER_SET to "UTF-8")
        val writer = QRCodeWriter()
        val bitMatrix = writer.encode(text, BarcodeFormat.QR_CODE, width, height, hints)

        val bmp = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565)
        for (x in 0 until width) {
            for (y in 0 until height) {
                bmp.setPixel(x, y, if (bitMatrix.get(x, y)) Color.BLACK else Color.WHITE)
            }
        }
        return bmp
    }
}
