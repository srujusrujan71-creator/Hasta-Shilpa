package com.hastashilpa.app.activities

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.hastashilpa.app.R

class BlueprintActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_blueprint)

        // Get data passed from DesignTrendsActivity
        val name = intent.getStringExtra("PRODUCT_NAME") ?: "Product"
        val desc = intent.getStringExtra("PRODUCT_DESC") ?: ""
        val width = intent.getStringExtra("PRODUCT_WIDTH") ?: "-"
        val height = intent.getStringExtra("PRODUCT_HEIGHT") ?: "-"
        val poles = intent.getStringExtra("BAMBOO_POLES") ?: "-"
        val cane = intent.getStringExtra("CANE_QUANTITY") ?: "-"
        val difficulty = intent.getStringExtra("DIFFICULTY") ?: "-"
        val materials = intent.getStringExtra("MATERIALS") ?: "-"
        val imageRes = intent.getIntExtra("IMAGE_RES", R.drawable.ic_launcher_background)

        // Bind views
        findViewById<ImageView>(R.id.blueprintImage).setImageResource(imageRes)
        findViewById<TextView>(R.id.blueprintTitle).text = name
        findViewById<TextView>(R.id.blueprintDesc).text = desc
        findViewById<TextView>(R.id.txtWidth).text = "Width: $width"
        findViewById<TextView>(R.id.txtHeight).text = "Height: $height"
        findViewById<TextView>(R.id.txtPoles).text = "Bamboo Poles: $poles"
        findViewById<TextView>(R.id.txtCane).text = "Cane Quantity: $cane"
        findViewById<TextView>(R.id.txtDifficulty).text = "Difficulty: $difficulty"
        findViewById<TextView>(R.id.txtMaterials).text = "Materials: $materials"

        // Download button simulates PDF download
        findViewById<MaterialButton>(R.id.btnDownload).setOnClickListener {
            Toast.makeText(
                this,
                "📄 Blueprint downloaded successfully!",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}