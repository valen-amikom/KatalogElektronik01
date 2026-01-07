package com.example.projectbp2.ui.history

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.projectbp2.R

class HistoryFragment : Fragment(R.layout.fragment_history) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Handle klik "Cari Barang?" -> kembali ke Home
        view.findViewById<TextView>(R.id.tvCariBarang).setOnClickListener {
            findNavController().navigate(R.id.homeFragment)
        }
    }
}
