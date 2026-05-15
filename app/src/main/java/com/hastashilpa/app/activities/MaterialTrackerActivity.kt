package com.hastashilpa.app.activities

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.hastashilpa.app.R
import com.hastashilpa.app.adapters.MaterialRecordAdapter
import com.hastashilpa.app.database.AppDatabase
import com.hastashilpa.app.database.MaterialRecord
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MaterialTrackerActivity : AppCompatActivity() {

    private lateinit var database: AppDatabase
    private lateinit var adapter: MaterialRecordAdapter

    private lateinit var etProductName: TextInputEditText
    private lateinit var etBambooPoles: TextInputEditText
    private lateinit var etCaneQuantity: TextInputEditText
    private lateinit var etHoursWorked: TextInputEditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_material_tracker)

        // Initialize database
        database = AppDatabase.getDatabase(this)

        // Bind input fields
        etProductName = findViewById(R.id.etProductName)
        etBambooPoles = findViewById(R.id.etBambooPoles)
        etCaneQuantity = findViewById(R.id.etCaneQuantity)
        etHoursWorked = findViewById(R.id.etHoursWorked)

        // Setup RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewRecords)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = MaterialRecordAdapter(emptyList())
        recyclerView.adapter = adapter

        // Observe database and update list automatically
        database.materialDao().getAllRecords().observe(this) { records ->
            adapter.updateRecords(records)
        }

        // Save button click
        findViewById<MaterialButton>(R.id.btnSaveRecord).setOnClickListener {
            saveRecord()
        }
    }

    private fun saveRecord() {
        val name = etProductName.text.toString().trim()
        val polesStr = etBambooPoles.text.toString().trim()
        val caneStr = etCaneQuantity.text.toString().trim()
        val hoursStr = etHoursWorked.text.toString().trim()

        // Validate fields
        if (name.isEmpty()) {
            etProductName.error = "Please enter product name"
            return
        }
        if (polesStr.isEmpty()) {
            etBambooPoles.error = "Please enter bamboo poles"
            return
        }
        if (caneStr.isEmpty()) {
            etCaneQuantity.error = "Please enter cane quantity"
            return
        }
        if (hoursStr.isEmpty()) {
            etHoursWorked.error = "Please enter hours worked"
            return
        }

        // Get today's date
        val date = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())

        // Build record
        val record = MaterialRecord(
            productName = name,
            bambooPoles = polesStr.toInt(),
            caneQuantity = caneStr.toDouble(),
            hoursWorked = hoursStr.toDouble(),
            dateAdded = date
        )

        // Save to Room database
        lifecycleScope.launch {
            database.materialDao().insertRecord(record)
        }

        // Clear all fields
        etProductName.text?.clear()
        etBambooPoles.text?.clear()
        etCaneQuantity.text?.clear()
        etHoursWorked.text?.clear()

        Toast.makeText(this, "✅ Record saved successfully!", Toast.LENGTH_SHORT).show()
    }
}