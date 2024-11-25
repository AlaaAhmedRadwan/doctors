package com.codesroots.doctors.ui.medicationfragments

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.ui.MedicineModel
import com.codesroots.doctors.databinding.ItemMedicineReminderBinding

class MedicineAdapter(
    private val onItemClick: (MedicineModel) -> Unit,
    private val onItemRemove: (MedicineModel) -> Unit,
    private val onItemEdit: (MedicineModel) -> Unit,
) : ListAdapter<MedicineModel, MedicineAdapter.VitalsSignsViewHolder>(DiffCallback) {

    companion object DiffCallback : DiffUtil.ItemCallback<MedicineModel>() {
        override fun areItemsTheSame(oldItem: MedicineModel, newItem: MedicineModel): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: MedicineModel, newItem: MedicineModel): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VitalsSignsViewHolder {
        val binding = ItemMedicineReminderBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return VitalsSignsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: VitalsSignsViewHolder, position: Int) {
        val item = getItem(position) // Use getItem() instead of currentList[position]
        holder.bind(item)

        holder.itemBinding.deleteButton.setOnClickListener {
            onItemRemove(item)
            removeItem(position)
        }
        holder.itemBinding.editButton.setOnClickListener {
            onItemEdit(item)

        }
    }

    fun removeItem(position: Int) {
        if (position != RecyclerView.NO_POSITION) {
            val updatedList = currentList.toMutableList()
            updatedList.removeAt(position)
            submitList(updatedList) // Submit the updated list
        }
    }

    inner class VitalsSignsViewHolder(
        var itemBinding: ItemMedicineReminderBinding
    ) : RecyclerView.ViewHolder(itemBinding.root) {

        init {
            itemBinding.reorderButton.setOnClickListener {
                onItemClick(getItem(adapterPosition))
            }

            itemBinding.editButton.setOnClickListener {
                onItemClick(getItem(adapterPosition))
            }
        }

        fun bind(item: MedicineModel) {
            itemBinding.reminder = item
        }
    }
}
