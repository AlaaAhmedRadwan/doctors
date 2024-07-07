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
) : ListAdapter<MedicineModel, MedicineAdapter.VitalsSignsViewHolder>(Companion) {

    companion object : DiffUtil.ItemCallback<MedicineModel>() {
        override fun areItemsTheSame(oldItem: MedicineModel, newItem: MedicineModel): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: MedicineModel, newItem: MedicineModel): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VitalsSignsViewHolder {
        val binding =
            ItemMedicineReminderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VitalsSignsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: VitalsSignsViewHolder, position: Int) {
        val item = currentList[position]
        item?.let {
            holder.bind(it)
        }
        holder.itemBinding.deleteButton.setOnClickListener {
            onItemRemove(item)
            removeItem(holder.adapterPosition)
        }
    }

    fun removeItem(position: Int) {
        val currentList = currentList.toMutableList()
        if (position != RecyclerView.NO_POSITION) {
            currentList.removeAt(position)
            submitList(currentList)
            notifyItemRemoved(position)
        }
    }

    inner class VitalsSignsViewHolder(
        var itemBinding: ItemMedicineReminderBinding
    ) : RecyclerView.ViewHolder(itemBinding.root) {

        init {
            itemBinding.root.setOnClickListener {
                onItemClick(currentList[adapterPosition])
            }
        }

        fun bind(item: MedicineModel) {
            itemBinding.reminder = item
        }
    }
}
