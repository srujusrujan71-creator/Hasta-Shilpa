package com.hastashilpa.app.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.android.material.button.MaterialButton
import com.hastashilpa.app.R
import com.hastashilpa.app.models.MarketplaceProduct

class MarketplaceAdapter(
    private val products: List<MarketplaceProduct>
) : RecyclerView.Adapter<MarketplaceAdapter.MarketplaceViewHolder>() {

    class MarketplaceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.marketplaceImage)
        val name: TextView = itemView.findViewById(R.id.marketplaceName)
        val price: TextView = itemView.findViewById(R.id.marketplacePrice)
        val category: TextView = itemView.findViewById(R.id.marketplaceCategory)
        val btnList: MaterialButton = itemView.findViewById(R.id.btnListForSale)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MarketplaceViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_marketplace, parent, false)
        return MarketplaceViewHolder(view)
    }

    override fun onBindViewHolder(holder: MarketplaceViewHolder, position: Int) {
        val product = products[position]

        // Glide loads image smoothly
        Glide.with(holder.itemView.context)
            .load(product.imageRes)
            .centerCrop()
            .placeholder(R.drawable.ic_launcher_background)
            .into(holder.image)

        holder.name.text = product.name
        holder.price.text = product.price
        holder.category.text = product.category

        // Track whether this item is listed
        var isListed = false

        holder.btnList.setOnClickListener {
            if (!isListed) {
                isListed = true
                holder.btnList.text = "✅ Listed"
                holder.btnList.backgroundTintList =
                    ContextCompat.getColorStateList(
                        holder.itemView.context,
                        R.color.bamboo_green
                    )
                Toast.makeText(
                    holder.itemView.context,
                    "🎉 ${product.name} listed successfully!",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    holder.itemView.context,
                    "Already listed!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    override fun getItemCount() = products.size
}