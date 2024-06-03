package com.codesroots.doctors.ui.categoryfragment

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.appointments.CategoryItem

import com.codesroots.doctors.databinding.ItemDoctorCategoryBinding

class CategoryAdapter(
    private val onItemClick: (CategoryItem) -> Unit
) : ListAdapter<CategoryItem, CategoryAdapter.CategoryViewHolder>(Companion) {

    companion object : DiffUtil.ItemCallback<CategoryItem>() {
        override fun areItemsTheSame(oldItem: CategoryItem, newItem: CategoryItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: CategoryItem, newItem: CategoryItem): Boolean {
            return oldItem == newItem
        }
    }

    private var selectedPosition = RecyclerView.NO_POSITION

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemDoctorCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoryViewHolder(binding) {
            onItemClick(currentList[it])
            val previousPosition = selectedPosition
            selectedPosition = it
            notifyItemChanged(previousPosition)
            notifyItemChanged(selectedPosition)
        }
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val item = currentList[position]
        item?.let {
            holder.bind(it, position == selectedPosition)
        }
    }

    inner class CategoryViewHolder(
        private val itemBinding: ItemDoctorCategoryBinding,
        onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(itemBinding.root) {

        init {
            itemBinding.root.setOnClickListener {
                onItemClick(adapterPosition)
            }

        }

        fun bind(item: CategoryItem, isSelected: Boolean) {
            itemBinding.category = item
            itemBinding.categoryTextView.text = item.name
            itemBinding.root.isSelected = isSelected
        }
    }
}
