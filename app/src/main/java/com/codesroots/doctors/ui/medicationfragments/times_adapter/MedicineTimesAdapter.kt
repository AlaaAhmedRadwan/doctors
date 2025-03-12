package com.codesroots.doctors.ui.medicationfragments.times_adapter

import android.graphics.Color
import android.view.LayoutInflater
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.medications_time.Medicationtime
import com.codesroots.doctors.databinding.MedicineTimeItemBinding
import android.view.ViewGroup
import com.codesroots.doctors.R
class MedicineTimesAdapter(
    private val onItemClick: (String) -> Unit // Pass the selected item ID as a string
) : ListAdapter<Medicationtime, RecyclerView.ViewHolder>(DiffCallback) {

    companion object DiffCallback : DiffUtil.ItemCallback<Medicationtime>() {
        override fun areItemsTheSame(oldItem: Medicationtime, newItem: Medicationtime): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Medicationtime, newItem: Medicationtime): Boolean {
            return oldItem == newItem
        }

        private const val TYPE_STATIC = 0
        private const val TYPE_DYNAMIC = 1
    }

    private val allItem = Medicationtime(id = "", name = "All") // Static item "All"
    private var originalList = listOf<Medicationtime>()
    private var selectedItem: Medicationtime = allItem // Default to "All"

    override fun getItemViewType(position: Int): Int {
        return if (position == 0) TYPE_STATIC else TYPE_DYNAMIC
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = MedicineTimeItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return when (viewType) {
            TYPE_STATIC -> StaticViewHolder(binding)
            else -> DynamicViewHolder(binding)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = if (position == 0) allItem else getItem(position) // Adjust for "All" at position 0
        when (holder) {
            is StaticViewHolder -> holder.bind(item)
            is DynamicViewHolder -> holder.bind(item)
        }
    }

    inner class StaticViewHolder(private val binding: MedicineTimeItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Medicationtime) {
            binding.data = item
            updateBackground(binding, item)

            binding.root.setOnClickListener {
                selectedItem = item
                onItemClick(item.id?:"") // Send "All" ID
                notifyDataSetChanged() // Refresh the UI
            }
        }
    }

    inner class DynamicViewHolder(private val binding: MedicineTimeItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Medicationtime) {
            binding.data = item
            updateBackground(binding, item)

            binding.root.setOnClickListener {
                selectedItem = item
                item.id?.let { it1 -> onItemClick(it1) } // Send selected item ID
                notifyDataSetChanged() // Refresh the UI

            }
        }
    }

    private fun updateBackground(binding: MedicineTimeItemBinding, item: Medicationtime) {
        if (item == selectedItem) {
            binding.root.setBackgroundResource(R.drawable.selected_time_background) // Selected background
        } else {
            binding.root.setBackgroundResource(R.drawable.un_selected_time_background) // Unselected background
        }
    }

    fun setData(data: List<Medicationtime>) {
        originalList = data
        submitList(listOf(allItem) + data) // Add "All" at the top
    }
}
