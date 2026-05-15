package com.hastashilpa.app.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.android.material.button.MaterialButton
import com.hastashilpa.app.R
import com.hastashilpa.app.models.Product

class ProductAdapter(
    private val products: List<Product>,
    private val onBlueprintClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val productImage: ImageView = itemView.findViewById(R.id.productImage)
        val productName: TextView = itemView.findViewById(R.id.productName)
        val productDescription: TextView = itemView.findViewById(R.id.productDescription)
        val difficultyBadge: TextView = itemView.findViewById(R.id.difficultyBadge)
        val btnViewBlueprint: MaterialButton = itemView.findViewById(R.id.btnViewBlueprint)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]

        holder.productName.text = product.name
        holder.productDescription.text = product.description
        holder.difficultyBadge.text = product.difficulty

        // Glide loads the image smoothly into the ImageView
        Glide.with(holder.itemView.context)
            .load(product.imageRes)
            .centerCrop()
            .placeholder(R.drawable.ic_launcher_background)
            .into(holder.productImage)

        // Badge color based on difficulty
        val badgeColor = when (product.difficulty) {
            "Easy"   -> R.color.bamboo_green
            "Medium" -> R.color.bamboo_brown
            "Hard"   -> android.R.color.holo_red_dark
            else     -> R.color.bamboo_green
        }

        // ContextCompat works safely on all Android versions
        holder.difficultyBadge.backgroundTintList =
            ContextCompat.getColorStateList(holder.itemView.context, badgeColor)

        holder.btnViewBlueprint.setOnClickListener {
            onBlueprintClick(product)
        }
    }

    override fun getItemCount() = products.size
}