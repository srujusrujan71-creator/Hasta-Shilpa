package com.hastashilpa.app.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hastashilpa.app.R
import com.hastashilpa.app.database.MaterialRecord

class MaterialRecordAdapter(
    private var records: List<MaterialRecord>
) : RecyclerView.Adapter<MaterialRecordAdapter.RecordViewHolder>() {

    inner class RecordViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val productName: TextView = itemView.findViewById(R.id.recordProductName)
        val bambooPoles: TextView = itemView.findViewById(R.id.recordBambooPoles)
        val cane: TextView = itemView.findViewById(R.id.recordCane)
        val hours: TextView = itemView.findViewById(R.id.recordHours)
        val date: TextView = itemView.findViewById(R.id.recordDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecordViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_material_record, parent, false)
        return RecordViewHolder(view)
    }

    override fun onBindViewHolder(holder: RecordViewHolder, position: Int) {
        val record = records[position]
        holder.productName.text = record.productName
        holder.bambooPoles.text = "🎋 Poles: ${record.bambooPoles}"
        holder.cane.text = "🪢 Cane: ${record.caneQuantity}m"
        holder.hours.text = "⏱ Hours: ${record.hoursWorked}"
        holder.date.text = "📅 ${record.dateAdded}"
    }

    override fun getItemCount() = records.size

    // Update list when database changes
    fun updateRecords(newRecords: List<MaterialRecord>) {
        records = newRecords
        notifyDataSetChanged()
    }
}