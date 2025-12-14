package uts.app.pesanmakanan

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import uts.pesanmakanan.CartManager
import uts.pesanmakanan.AlamatPengirimanActivity
import uts.pesanmakanan.R

class OrderFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_order, container, false)

        val btnCheckout: Button = view.findViewById(R.id.btnCheckout)
        val tvCartSummary: TextView = view.findViewById(R.id.tvCartSummary) // Asumsi ID baru di layout

        // Tampilkan ringkasan keranjang
        updateCartSummary(tvCartSummary)

        btnCheckout.setOnClickListener {
            // Cek apakah keranjang kosong sebelum checkout
            if (CartManager.getItems().isNotEmpty()) {
                val intent = Intent(activity, AlamatPengirimanActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(context, "Keranjang belanja kosong!", Toast.LENGTH_SHORT).show()
            }
        }
        return view
    }

    // Fungsi untuk memperbarui ringkasan
    private fun updateCartSummary(tv: TextView) {
        val itemCount = CartManager.getItems().size
        val totalPrice = CartManager.getTotalPrice()

        if (itemCount > 0) {
            tv.text = "Total Item: $itemCount\nTotal Harga: Rp ${String.format("%,d", totalPrice)}"
        } else {
            tv.text = "Keranjang belanja kosong."
        }
    }
}