package uts.pesanmakanan

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import uts.pesanmakanan.R

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etUsername: EditText = findViewById(R.id.etUsername)
        val etPassword: EditText = findViewById(R.id.etPassword)
        val btnLogin: Button = findViewById(R.id.btnLogin)

        // Akses SharedPreferences yang sama
        val sharedPrefs = getSharedPreferences(RegisterActivity.PREFS_NAME, Context.MODE_PRIVATE)

        btnLogin.setOnClickListener {
            val inputUsername = etUsername.text.toString().trim()
            val inputPassword = etPassword.text.toString().trim()

            // 1. Ambil data tersimpan (Default value adalah string kosong jika belum ada yang mendaftar)
            val storedUsername = sharedPrefs.getString(RegisterActivity.KEY_USERNAME, "")
            val storedPassword = sharedPrefs.getString(RegisterActivity.KEY_PASSWORD, "")

            // 2. Cek apakah ada data registrasi
            if (storedUsername.isNullOrEmpty() || storedPassword.isNullOrEmpty()) {
                Toast.makeText(this, "Silakan daftar akun terlebih dahulu!", Toast.LENGTH_LONG).show()
            }
            // 3. Bandingkan input dengan data tersimpan
            else if (inputUsername == storedUsername && inputPassword == storedPassword) {

                Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show()

                // Transisi ke Screen 5 (Home)
                val intent = Intent(this, HomeScreenActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finish()

            } else {
                Toast.makeText(this, "Username atau Password salah!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}