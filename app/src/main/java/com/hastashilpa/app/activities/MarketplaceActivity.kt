package com.hastashilpa.app.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hastashilpa.app.R
import com.hastashilpa.app.adapters.MarketplaceAdapter
import com.hastashilpa.app.utils.SampleData

class MarketplaceActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_marketplace)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewMarketplace)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val products = SampleData.getMarketplaceProducts()
        recyclerView.adapter = MarketplaceAdapter(products)
    }
}