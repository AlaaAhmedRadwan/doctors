package com.codesroots.doctors.ui.appointmentsfragment

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

import com.codesroots.data.models.ui.categories.CategoryItemUI
import com.codesroots.doctors.R

import com.codesroots.doctors.databinding.ItemDoctorCategoryBinding
class CategoryAdapter(
    private val onItemClick: (String) -> Unit // Pass category ID as String
) : ListAdapter<CategoryItemUI, CategoryAdapter.CategoryViewHolder>(Companion) {

    companion object : DiffUtil.ItemCallback<CategoryItemUI>() {
        override fun areItemsTheSame(oldItem: CategoryItemUI, newItem: CategoryItemUI): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: CategoryItemUI, newItem: CategoryItemUI): Boolean {
            return oldItem == newItem
        }
    }

    private var selectedPosition = RecyclerView.NO_POSITION

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemDoctorCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoryViewHolder(binding) { position ->
            val previousPosition = selectedPosition
            selectedPosition = position
            notifyItemChanged(previousPosition)
            notifyItemChanged(selectedPosition)

            val category = currentList[position]
            onItemClick(category.id!!) // Pass category ID
        }
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item, position == selectedPosition)
    }

    inner class CategoryViewHolder(
        private val itemBinding: ItemDoctorCategoryBinding,
        private val onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(itemBinding.root) {

        init {
            itemBinding.root.setOnClickListener {
                onItemClick(adapterPosition)
            }
        }

        fun bind(item: CategoryItemUI, isSelected: Boolean) {
            itemBinding.category = item
            itemBinding.categoryTextView.text = item.name
            itemBinding.root.isSelected = isSelected
            itemBinding.categoryTextView.setTextColor(
                if (isSelected) ContextCompat.getColor(itemView.context, R.color.selected_category_text_color)
                else ContextCompat.getColor(itemView.context, R.color.unselected_category_text_color)
            )
        }
    }
}
