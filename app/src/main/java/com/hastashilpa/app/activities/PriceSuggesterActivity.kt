package com.hastashilpa.app.activities

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.hastashilpa.app.R

class PriceSuggesterActivity : AppCompatActivity() {

    private lateinit var etMaterialCost: TextInputEditText
    private lateinit var etLaborHours: TextInputEditText
    private lateinit var etLaborCharge: TextInputEditText
    private lateinit var etProfitPercent: TextInputEditText
    private lateinit var resultCard: CardView
    private lateinit var txtFinalPrice: TextView
    private lateinit var txtBreakMaterial: TextView
    private lateinit var txtBreakLabor: TextView
    private lateinit var txtBreakProfit: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_price_suggester)

        // Bind all views
        etMaterialCost   = findViewById(R.id.etMaterialCost)
        etLaborHours     = findViewById(R.id.etLaborHours)
        etLaborCharge    = findViewById(R.id.etLaborCharge)
        etProfitPercent  = findViewById(R.id.etProfitPercent)
        resultCard       = findViewById(R.id.resultCard)
        txtFinalPrice    = findViewById(R.id.txtFinalPrice)
        txtBreakMaterial = findViewById(R.id.txtBreakMaterial)
        txtBreakLabor    = findViewById(R.id.txtBreakLabor)
        txtBreakProfit   = findViewById(R.id.txtBreakProfit)

        findViewById<MaterialButton>(R.id.btnCalculate).setOnClickListener {
            calculatePrice()
        }
    }

    private fun calculatePrice() {
        val materialStr = etMaterialCost.text.toString().trim()
        val hoursStr    = etLaborHours.text.toString().trim()
        val chargeStr   = etLaborCharge.text.toString().trim()
        val profitStr   = etProfitPercent.text.toString().trim()

        // Validate all fields
        if (materialStr.isEmpty()) {
            etMaterialCost.error = "Enter material cost"
            return
        }
        if (hoursStr.isEmpty()) {
            etLaborHours.error = "Enter labor hours"
            return
        }
        if (chargeStr.isEmpty()) {
            etLaborCharge.error = "Enter charge per hour"
            return
        }
        if (profitStr.isEmpty()) {
            etProfitPercent.error = "Enter profit percentage"
            return
        }

        // Parse values
        val materialCost  = materialStr.toDouble()
        val laborHours    = hoursStr.toDouble()
        val laborCharge   = chargeStr.toDouble()
        val profitPercent = profitStr.toDouble()

        // Calculate using formula
        // Step 1: Labor cost
        val laborCost = laborHours * laborCharge

        // Step 2: Subtotal before profit
        val subtotal = materialCost + laborCost

        // Step 3: Profit amount
        val profitAmount = subtotal * (profitPercent / 100)

        // Step 4: Final price
        val finalPrice = subtotal + profitAmount

        // Show result card
        resultCard.visibility = View.VISIBLE

        // Display results
        txtFinalPrice.text    = "₹ %.2f".format(finalPrice)
        txtBreakMaterial.text = "₹ %.2f".format(materialCost)
        txtBreakLabor.text    = "₹ %.2f".format(laborCost)
        txtBreakProfit.text   = "₹ %.2f".format(profitAmount)

        Toast.makeText(
            this,
            "✅ Suggested price: ₹${"%.2f".format(finalPrice)}",
            Toast.LENGTH_SHORT
        ).show()
    }
}