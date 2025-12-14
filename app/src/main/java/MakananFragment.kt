package uts.app.pesanmakanan

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import uts.pesanmakanan.Makanan
import uts.pesanmakanan.MakananAdapter
import uts.pesanmakanan.R
import uts.pesanmakanan.RegisterActivity


class MakananFragment : Fragment() {

    private lateinit var rvMakanan: RecyclerView
    private lateinit var makananAdapter: MakananAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_makanan, container, false)

        val tvWelcome: TextView = view.findViewById(R.id.tvWelcome)
        // Mengatur teks selamat datang (bisa diambil dari Login/Session)
        val sharedPrefs = requireContext().getSharedPreferences(
            RegisterActivity.PREFS_NAME, // Nama file preferences
            Context.MODE_PRIVATE
        )
        // 2. Ambil username yang tersimpan
        // Default value 'Guest' digunakan jika belum ada data yang tersimpan
        val username = sharedPrefs.getString(RegisterActivity.KEY_USERNAME, "Guest")

        // 3. Update header dengan username yang berhasil didapat
        tvWelcome.text = "Halo ${username},"

        rvMakanan = view.findViewById(R.id.rvMakanan)
        rvMakanan.layoutManager = LinearLayoutManager(context)

        // Membuat data dummy untuk ditampilkan
        val dataMakanan = createDummyData()

        // Inisialisasi dan pasang Adapter
        makananAdapter = MakananAdapter(dataMakanan)
        rvMakanan.adapter = makananAdapter

        return view
    }

    // Fungsi untuk membuat data contoh
    private fun createDummyData(): List<Makanan> {
        // PERHATIAN: Pastikan R.drawable.* yang digunakan di sini sudah Anda buat/impor (misalnya ic_food_placeholder)
        return listOf(
            Makanan(1, "Nasi Goreng", "Nasi digoreng bumbu rempah.", 20000, R.drawable.ic_food_placeholder),
            Makanan(2, "Mie Ayam", "Mie dengan topping ayam manis.", 18000, R.drawable.ic_food_placeholder),
            Makanan(3, "Sate Kambing", "Daging kambing bakar khas Madura.", 35000, R.drawable.ic_food_placeholder),
            Makanan(4, "Nasi Goreng", "Nasi digoreng bumbu rempah.", 20000, R.drawable.ic_food_placeholder),
            Makanan(5, "Sate Maranggi", "Sate yang terbuat dari daging sapi yang empuk.", 18000, R.drawable.ic_food_placeholder),
            Makanan(6, "Nasi Gorang Magelang", "Nasi digoreng yang dicampur dengan mie.", 35000, R.drawable.ic_food_placeholder),
            Makanan(7, "Omlet", "Telur yang diisi dengan mie didalamnya.", 20000, R.drawable.ic_food_placeholder),
            Makanan(8, "Extra Joss Susu", "Minuman yang meningkat semangat membara.", 18000, R.drawable.ic_food_placeholder),
            Makanan(9, "Nasi Telur Dadar", "Nasi dengan topping telur yang beredar.", 35000, R.drawable.ic_food_placeholder),
            Makanan(10, "Fanta Susu", "Minuman bersoda bikin kamu tergila-gila.", 28000, R.drawable.ic_food_placeholder)
        )
    }
}
