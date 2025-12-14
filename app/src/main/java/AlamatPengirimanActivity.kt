package uts.pesanmakanan

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import uts.pesanmakanan.R

class AlamatPengirimanActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_alamat_pengiriman)

        val btnOrderAndPay: Button = findViewById(R.id.btnOrderAndPay)

        btnOrderAndPay.setOnClickListener {
            // ... (Logika pemrosesan pesanan) ...

            Toast.makeText(this, "Memproses pesanan...", Toast.LENGTH_SHORT).show()

            // Transisi ke SuccessActivity (Pastikan SuccessActivity.kt juga sudah dibuat)
            val intent = Intent(this, SuccessActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}