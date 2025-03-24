package com.codesroots.doctors.ui.imagesfragment

import android.graphics.Color
import android.view.LayoutInflater
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.doctors.databinding.MedicineTimeItemBinding
import android.view.ViewGroup
import com.codesroots.data.models.response.images.category.Raycat
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.FilterImageItemBinding

class XrayCatsAdapter(
    private val onItemClick: (String) -> Unit // Pass the selected item ID as a string
) : ListAdapter<Raycat, RecyclerView.ViewHolder>(DiffCallback) {

    companion object DiffCallback : DiffUtil.ItemCallback<Raycat>() {
        override fun areItemsTheSame(oldItem: Raycat, newItem: Raycat): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Raycat, newItem: Raycat): Boolean {
            return oldItem == newItem
        }

        private const val TYPE_STATIC = 0
        private const val TYPE_DYNAMIC = 1
    }

    private val allItem = Raycat(id = "", name = "All", count = "5") // Static item "All"
    private var originalList = listOf<Raycat>()
    private var selectedItem: Raycat = allItem // Default to "All"

    override fun getItemViewType(position: Int): Int {
        return if (position == 0) TYPE_STATIC else TYPE_DYNAMIC
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = FilterImageItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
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

    inner class StaticViewHolder(private val binding: FilterImageItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Raycat) {
            binding.data = item
            updateBackground(binding, item)

            binding.root.setOnClickListener {
                selectedItem = item
                onItemClick(item.id?:"") // Send "All" ID
                notifyDataSetChanged() // Refresh the UI
            }
        }
    }

    inner class DynamicViewHolder(private val binding: FilterImageItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Raycat) {
            binding.data = item
            updateBackground(binding, item)

            binding.root.setOnClickListener {
                selectedItem = item
                item.id?.let { it1 -> onItemClick(it1) } // Send selected item ID
                notifyDataSetChanged() // Refresh the UI

            }
        }
    }

    private fun updateBackground(binding: FilterImageItemBinding, item: Raycat) {
        if (item == selectedItem) {
            binding.root.setBackgroundResource(R.drawable.selected_time_background) // Selected background
        } else {
            binding.root.setBackgroundResource(R.drawable.un_selected_time_background) // Unselected background
        }
    }

    fun setData(data: List<Raycat>) {
        originalList = data
        submitList(listOf(allItem) + data) // Add "All" at the top
    }
}
