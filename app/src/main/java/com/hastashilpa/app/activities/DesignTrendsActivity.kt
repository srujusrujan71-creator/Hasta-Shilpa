package com.hastashilpa.app.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hastashilpa.app.R
import com.hastashilpa.app.adapters.ProductAdapter
import com.hastashilpa.app.models.Product
import com.hastashilpa.app.utils.SampleData

class DesignTrendsActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_design_trends)

        recyclerView = findViewById(R.id.recyclerViewProducts)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val products = SampleData.getProducts()
        adapter = ProductAdapter(products) { product ->
            openBlueprint(product)
        }
        recyclerView.adapter = adapter
    }

    private fun openBlueprint(product: Product) {
        val intent = Intent(this, BlueprintActivity::class.java).apply {
            putExtra("PRODUCT_NAME", product.name)
            putExtra("PRODUCT_DESC", product.description)
            putExtra("PRODUCT_WIDTH", product.width)
            putExtra("PRODUCT_HEIGHT", product.height)
            putExtra("BAMBOO_POLES", product.bambooPoles)
            putExtra("CANE_QUANTITY", product.caneQuantity)
            putExtra("DIFFICULTY", product.difficulty)
            putExtra("MATERIALS", product.materialsRequired)
            putExtra("IMAGE_RES", product.imageRes)
        }
        startActivity(intent)
    }
}