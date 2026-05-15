package com.hastashilpa.app.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.firebase.auth.FirebaseAuth
import com.hastashilpa.app.R

class HomeActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_home)

        auth = FirebaseAuth.getInstance()

        // Find each card by ID
        val cardDesignTrends = findViewById<CardView>(R.id.cardDesignTrends)
        val cardMaterialTracker = findViewById<CardView>(R.id.cardMaterialTracker)
        val cardBlueprintLibrary = findViewById<CardView>(R.id.cardBlueprintLibrary)
        val cardPriceSuggester = findViewById<CardView>(R.id.cardPriceSuggester)
        val cardMarketplace = findViewById<CardView>(R.id.cardMarketplace)

        // Design Trends — shows product list
        cardDesignTrends.setOnClickListener {
            startActivity(Intent(this, DesignTrendsActivity::class.java))
        }

        // Material Tracker — save and view material records
        cardMaterialTracker.setOnClickListener {
            startActivity(Intent(this, MaterialTrackerActivity::class.java))
        }

        // Blueprint Library — opens same product list (blueprints are inside each product)
        cardBlueprintLibrary.setOnClickListener {
            startActivity(Intent(this, DesignTrendsActivity::class.java))
        }

        // Price Suggester — price calculator
        cardPriceSuggester.setOnClickListener {
            startActivity(Intent(this, PriceSuggesterActivity::class.java))
        }

        // Marketplace — list products for sale
        cardMarketplace.setOnClickListener {
            startActivity(Intent(this, MarketplaceActivity::class.java))
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                auth.signOut()
                startActivity(Intent(this@HomeActivity, LoginActivity::class.java))
                finish()
            }
        })
    }
}
