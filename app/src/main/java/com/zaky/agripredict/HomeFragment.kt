package com.zaky.agripredict

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.zaky.agripredict.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val dummyProducts = listOf(
            Product(1, "Tomat Roma", "Rp 15.000 / kg", ""),
            Product(2, "Tomat Cherry", "Rp 25.000 / kg", ""),
            Product(3, "Pupuk Organik", "Rp 50.000", ""),
            Product(4, "Bibit Unggul", "Rp 10.000", ""),
            Product(5, "Tomat Hijau", "Rp 12.000 / kg", ""),
            Product(6, "Pestisida Alami", "Rp 35.000", "")
        )

        val adapter = ProductAdapter(dummyProducts) { product ->
            Toast.makeText(context, "${product.name} ditambahkan ke keranjang", Toast.LENGTH_SHORT).show()
        }

        binding.rvRecommendations.apply {
            layoutManager = GridLayoutManager(context, 2)
            this.adapter = adapter
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}