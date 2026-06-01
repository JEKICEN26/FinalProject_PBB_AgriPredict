package com.zaky.agripredict

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.zaky.agripredict.databinding.ItemProductBinding

class ProductAdapter(private val products: List<Product>, private val onAddClick: (Product) -> Unit) :
    RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(val binding: ItemProductBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]
        holder.binding.apply {
            tvProductName.text = product.name
            tvProductPrice.text = product.price
            // Glide usage placeholder
            // Glide.with(ivProduct.context).load(product.imageUrl).into(ivProduct)
            btnAddToCart.setOnClickListener { onAddClick(product) }
        }
    }

    override fun getItemCount(): Int = products.size
}