package uts.pesanmakanan

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import uts.pesanmakanan.R

class RegisterActivity : AppCompatActivity() {

    // Kunci untuk SharedPreferences
    companion object {
        const val PREFS_NAME = "UserPrefs"
        const val KEY_USERNAME = "registered_username"
        const val KEY_PASSWORD = "registered_password"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register) // Asumsi layout Register sudah benar

        val etNamaLengkap: EditText = findViewById(R.id.etNamaLengkap)
        val etUsername: EditText = findViewById(R.id.etUsername)
        val etPassword: EditText = findViewById(R.id.etPassword)
        val btnRegister: Button = findViewById(R.id.btnRegister)

        btnRegister.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val namaLengkap = etNamaLengkap.text.toString().trim()

            if (username.isNotEmpty() && password.isNotEmpty() && namaLengkap.isNotEmpty()) {

                // 1. Dapatkan SharedPreferences
                val sharedPrefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

                // 2. Simpan data ke SharedPreferences
                with(sharedPrefs.edit()) {
                    putString(KEY_USERNAME, username)
                    putString(KEY_PASSWORD, password)
                    apply() // Gunakan apply() untuk menyimpan secara asynchronous
                }

                Toast.makeText(this, "Pendaftaran Berhasil! Silakan Login dengan akun Anda.", Toast.LENGTH_LONG).show()

                // Transisi kembali ke LoginActivity (Screen 3)
                val intent = Intent(this, LoginActivity::class.java)
                startActivity(intent)
                finish()

            } else {
                Toast.makeText(this, "Semua kolom harus diisi!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}