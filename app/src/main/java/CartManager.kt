package uts.pesanmakanan

// Menggunakan object agar hanya ada satu instance (Singleton) di seluruh aplikasi
object CartManager {
    // List mutable untuk menyimpan item makanan yang ditambahkan
    private val cartItems = mutableListOf<Makanan>()

    // Fungsi untuk mendapatkan semua item di keranjang
    fun getItems(): List<Makanan> {
        return cartItems
    }

    // Fungsi untuk menambahkan satu item ke keranjang
    fun addItem(makanan: Makanan) {
        cartItems.add(makanan)
    }

    // Fungsi untuk menghapus semua item (saat checkout sukses atau reset)
    fun clearCart() {
        cartItems.clear()
    }

    // Fungsi untuk menghitung total harga
    fun getTotalPrice(): Int {
        return cartItems.sumOf { it.harga }
    }
}