package com.codesroots.doctors.ui.appointmentsfragment.filterfragment

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.appointments.CategoryItem
import com.codesroots.doctors.databinding.FilterItemAdapterBinding
import com.codesroots.doctors.databinding.ItemDoctorCategoryBinding
import com.codesroots.doctors.ui.categoryfragment.CategoryAdapter
import com.codesroots.doctors.ui.notificationsfragment.NotificationAdapter

class CategoriesFilterAdapter(private val onItemClick: (CategoryItem) -> Unit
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

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoriesViewHolder {
        val binding = FilterItemAdapterBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoriesViewHolder(binding) {
            onItemClick(currentList[it])
            val previousPosition = selectedPosition
            selectedPosition = it
            notifyItemChanged(previousPosition)
            notifyItemChanged(selectedPosition)
        }
    }



    override fun onBindViewHolder(holder: CategoriesFilterAdapter.CategoriesViewHolder, position: Int) {
        val item = currentList[position]
        item?.let {
            holder.bind(it,position == selectedPosition)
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
            itemBinding.data  = item
            itemBinding.root.isSelected = isSelected
        }
    }
}
