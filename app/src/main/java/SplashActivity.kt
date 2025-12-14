package uts.pesanmakanan

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import uts.pesanmakanan.R

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val btnStartNow: Button = findViewById(R.id.btnStartNow)

        btnStartNow.setOnClickListener {
            // Transisi ke Screen 2
            val intent = Intent(this, OnboardingActivity::class.java)
            startActivity(intent)
        }
    }
}