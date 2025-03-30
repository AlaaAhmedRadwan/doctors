package com.codesroots.doctors.ui.labsfragment

import android.graphics.Color
import android.view.LayoutInflater
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.doctors.databinding.MedicineTimeItemBinding
import android.view.ViewGroup
import com.codesroots.data.models.response.labs.Labcat
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.FilterLabsItemBinding

class LabsCatsAdapter(
    private val onItemClick: (String) -> Unit // Pass the selected item ID as a string
) : ListAdapter<Labcat, RecyclerView.ViewHolder>(DiffCallback) {

    companion object DiffCallback : DiffUtil.ItemCallback<Labcat>() {
        override fun areItemsTheSame(oldItem: Labcat, newItem: Labcat): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Labcat, newItem: Labcat): Boolean {
            return oldItem == newItem
        }

        private const val TYPE_STATIC = 0
        private const val TYPE_DYNAMIC = 1
    }

    private val allItem = Labcat(id = "", name = "All", count = "") // Static item "All"
    private var originalList = listOf<Labcat>()
    private var selectedItem: Labcat = allItem // Default to "All"

    override fun getItemViewType(position: Int): Int {
        return if (position == 0) TYPE_STATIC else TYPE_DYNAMIC
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = FilterLabsItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return when (viewType) {
            TYPE_STATIC -> StaticViewHolder(binding)
            else -> DynamicViewHolder(binding)
        }
    }
    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = if (position == 0) allItem else getItem(position - 1)

        when (holder) {
            is StaticViewHolder -> holder.bind(item)
            is DynamicViewHolder -> holder.bind(item)
        }
    }



    inner class StaticViewHolder(private val binding: FilterLabsItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Labcat) {
            binding.data = item
            updateBackground(binding, item)

            binding.root.setOnClickListener {
                selectedItem = item
                onItemClick(item.id?:"") // Send "All" ID
                notifyDataSetChanged() // Refresh the UI
            }
        }
    }

    inner class DynamicViewHolder(private val binding: FilterLabsItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Labcat) {
            binding.data = item
            updateBackground(binding, item)

            binding.root.setOnClickListener {
                selectedItem = item
                item.id?.let { it1 -> onItemClick(it1) } // Send selected item ID
                notifyDataSetChanged() // Refresh the UI
            }


        }
    }

    private fun updateBackground(binding: FilterLabsItemBinding, item: Labcat) {
        if (item == selectedItem) {
            binding.root.setBackgroundResource(R.drawable.selected_time_background) // Selected background
        } else {
            binding.root.setBackgroundResource(R.drawable.un_selected_time_background) // Unselected background
        }
    }

    fun setData(data: List<Labcat>) {
        originalList = data
        submitList(listOf(allItem) + data) // Add "All" at the top
    }
}
