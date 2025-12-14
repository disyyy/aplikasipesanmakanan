package uts.pesanmakanan

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Tugas utama: Langsung arahkan ke SplashActivity.kt (Screen 1)
        val intent = Intent(this, SplashActivity::class.java)
        startActivity(intent)

        // Tutup MainActivity agar tidak bisa kembali ke layar kosong ini
        finish()
    }
}