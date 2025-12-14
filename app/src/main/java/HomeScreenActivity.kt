package uts.pesanmakanan

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import uts.app.pesanmakanan.MakananFragment
import uts.pesanmakanan.R
import uts.app.pesanmakanan.OrderFragment
import uts.pesanmakanan.ProfileFragment

class HomeScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home_screen)

        val bottomNav: BottomNavigationView = findViewById(R.id.bottom_navigation)

        // Load fragment default (Home/Makanan)
        if (savedInstanceState == null) {
            loadFragment(MakananFragment())
        }

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> loadFragment(MakananFragment())
                R.id.nav_order -> loadFragment(OrderFragment())
                R.id.nav_profile -> loadFragment(ProfileFragment()) // Perlu dibuat
            }
            true
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment) // Asumsi ada FrameLayout/Container di activity_home_screen.xml
            .commit()
    }
}