package com.codesroots.doctors.ui.appointmentsfragment.filterfragment

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.appointments.CategoryItem
import com.codesroots.data.models.ui.categories.CategoryItemUI
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.FilterItemAdapterBinding

class CategoriesFilterAdapter(
    private val onItemClick: (CategoryItem) -> Unit
) : ListAdapter<CategoryItem, CategoriesFilterAdapter.CategoriesViewHolder>(Companion) {

    companion object : DiffUtil.ItemCallback<CategoryItem>() {
        override fun areItemsTheSame(oldItem: CategoryItem, newItem: CategoryItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: CategoryItem, newItem: CategoryItem): Boolean {
            return oldItem == newItem
        }
    }

    private var selectedPosition = RecyclerView.NO_POSITION
    private var selectedCategoryId: String? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoriesViewHolder {
        val binding =
            FilterItemAdapterBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoriesViewHolder(binding) {
            val previousPosition = selectedPosition
            selectedPosition = it
            selectedCategoryId = currentList[it].id // Store the selected category ID
            notifyItemChanged(previousPosition)
            notifyItemChanged(selectedPosition)
            onItemClick(currentList[it])
        }
    }

    override fun onBindViewHolder(holder: CategoriesViewHolder, position: Int) {
        val item = currentList[position]
        item?.let {
            holder.bind(it, position == selectedPosition)
        }
    }

    inner class CategoriesViewHolder(
        private val itemBinding: FilterItemAdapterBinding,
        onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(itemBinding.root) {

        init {
            itemBinding.root.setOnClickListener {
                onItemClick(adapterPosition)
            }
        }


        fun bind(item: CategoryItem, isSelected: Boolean) {
            itemBinding.data = item
            itemBinding.root.isSelected = isSelected
            itemBinding.categoryName.setTextColor(
                if (isSelected) ContextCompat.getColor(
                    itemView.context,
                    R.color.selected_category_text_color
                )
                else ContextCompat.getColor(
                    itemView.context,
                    R.color.unselected_category_text_color
                )
            )
        }
    }

    fun getSelectedCategoryId(): String? {
        return selectedCategoryId
    }
}
