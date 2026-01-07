package com.example.projectbp2.ui.detail

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.example.projectbp2.R

class DetailFragment : Fragment(R.layout.fragment_detail) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvName = view.findViewById<TextView>(R.id.tvDetailName)
        val imgProduct = view.findViewById<ImageView>(R.id.imgDetail)
        val tvDesc = view.findViewById<TextView>(R.id.tvDescription)

        // Ambil data dari bundle
        val productName = arguments?.getString("productName")
        val productImageUrl = arguments?.getString("productImageUrl")
        val productDesc = arguments?.getString("productDesc")

        // Tampilkan data
        tvName.text = productName
        tvDesc.text = productDesc

        Glide.with(this)
            .load(productImageUrl)
            .placeholder(R.drawable.ic_placeholder)
            .into(imgProduct)
    }
}
