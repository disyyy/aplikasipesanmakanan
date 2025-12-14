package uts.pesanmakanan

// Menggunakan Data Class karena tujuannya hanya menyimpan data
data class Makanan(
    val id: Int,
    val nama: String,
    val deskripsi: String,
    val harga: Int,
    val fotoResourceId: Int // Resource ID untuk gambar
)