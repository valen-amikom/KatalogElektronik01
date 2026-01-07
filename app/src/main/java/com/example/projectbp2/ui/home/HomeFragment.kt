package com.example.projectbp2.ui.home

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.projectbp2.R
import com.example.projectbp2.ui.SharedViewModel

class HomeFragment : Fragment(R.layout.fragment_home) {

    private val homeViewModel: HomeViewModel by viewModels()
    private val sharedViewModel: SharedViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rv = view.findViewById<RecyclerView>(R.id.rvProducts)
        rv.layoutManager = LinearLayoutManager(requireContext())

        val adapter = ProductAdapter { product ->
            // Data yang akan dikirim ke halaman Detail
            val bundle = Bundle().apply {
                putString("productName", product.name)
                putString("productImageUrl", product.imageUrl)
                putString("productDesc", product.description)
            }
            findNavController().navigate(R.id.detailFragment, bundle)
        }

        rv.adapter = adapter

        // Observe produk dan search
        sharedViewModel.searchQuery.observe(viewLifecycleOwner) { query ->
            if (query.isNullOrEmpty()) {
                homeViewModel.products.observe(viewLifecycleOwner) {
                    adapter.submitList(it)
                }
            } else {
                homeViewModel.searchProducts(query).observe(viewLifecycleOwner) {
                    adapter.submitList(it)
                }
            }
        }
    }
}
