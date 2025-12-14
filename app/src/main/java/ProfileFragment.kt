package uts.pesanmakanan

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import uts.pesanmakanan.R


class ProfileFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Pastikan fragment_profile.xml ada di res/layout/
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }
}