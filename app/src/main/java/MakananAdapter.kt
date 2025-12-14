package uts.pesanmakanan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import uts.pesanmakanan.R
import uts.pesanmakanan.Makanan

class MakananAdapter(private val makananList: List<Makanan>) :
    RecyclerView.Adapter<MakananAdapter.MakananViewHolder>() {

    // 1. ViewHolder: Menyimpan referensi ke View dari item_makanan.xml
    inner class MakananViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // ID yang direferensikan harus ada di item_makanan.xml
        val ivFotoMakanan: ImageView = itemView.findViewById(R.id.ivFotoMakanan)
        val tvNamaMakanan: TextView = itemView.findViewById(R.id.tvNamaMakanan)
        val tvDeskripsiMakanan: TextView = itemView.findViewById(R.id.tvDeskripsiMakanan)
        val tvHarga: TextView = itemView.findViewById(R.id.tvHarga)
        val btnAddToCart: ImageButton = itemView.findViewById(R.id.btnAddToCart)
    }

    // 2. onCreateViewHolder: Mengaitkan layout item ke ViewHolder
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MakananViewHolder {
        val view = LayoutInflater.from(parent.context)
            // Layout untuk setiap item
            .inflate(R.layout.item_makanan, parent, false)
        return MakananViewHolder(view)
    }

    // 3. onBindViewHolder: Mengisi data ke View berdasarkan posisi
    override fun onBindViewHolder(holder: MakananViewHolder, position: Int) {
        val currentItem = makananList[position]

        // Mengisi data ke elemen UI
        holder.ivFotoMakanan.setImageResource(currentItem.fotoResourceId)
        holder.tvNamaMakanan.text = currentItem.nama
        holder.tvDeskripsiMakanan.text = currentItem.deskripsi

        // Format harga menjadi format mata uang sederhana (Rp XX.XXX)
        // Gunakan Locale Indonesia jika diperlukan untuk format yang lebih ketat.
        val formattedPrice = String.format("%,d", currentItem.harga).replace(",", ".")
        holder.tvHarga.text = "Rp $formattedPrice"

        // Logika ketika tombol "Tambah ke Keranjang" diklik
        holder.btnAddToCart.setOnClickListener {

            // 1. Tambahkan item makanan saat ini ke Keranjang Global (CartManager)
            CartManager.addItem(currentItem)

            // 2. Berikan feedback Toast ke pengguna
            Toast.makeText(
                holder.itemView.context,
                "${currentItem.nama} ditambahkan ke keranjang! (${CartManager.getItems().size} item)",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    // 4. getItemCount: Mengembalikan jumlah total item
    override fun getItemCount() = makananList.size
}