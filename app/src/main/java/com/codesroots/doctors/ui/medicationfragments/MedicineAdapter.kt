package com.codesroots.doctors.ui.medicationfragments

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.medicine_list.MedicineListData
import com.codesroots.doctors.databinding.ItemMedicineReminderBinding

class MedicineAdapter(
    private val onItemClick: (MedicineListData) -> Unit,
     private val onItemClickTakeMedicine: (MedicineListData) -> Unit

) : ListAdapter<MedicineListData, MedicineAdapter.VitalsSignsViewHolder>(DiffCallback) {

    companion object DiffCallback : DiffUtil.ItemCallback<MedicineListData>() {
        override fun areItemsTheSame(oldItem: MedicineListData, newItem: MedicineListData): Boolean {
            return oldItem._id == newItem._id
        }

        override fun areContentsTheSame(oldItem: MedicineListData, newItem: MedicineListData): Boolean {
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
        val remainingDoses = (item.totalDoses ?: 0) - (item.dosesTaken ?: 0)

        if (!item.medicationtimes.isNullOrEmpty())

            holder.itemBinding.medicineTime.text = if (item.matchingDoseTime.isNotEmpty()) {
                item.matchingDoseTime.joinToString(" | ") { it.time }
            } else {
                "doses times" // Handle empty case
            }
        holder.itemBinding.tvRemainingCapsules.text = "$remainingDoses Capsules left"
        if (item!=null){
            if (!item.matchingDoseTime.isEmpty()){
                holder.itemBinding.doneView.isVisible=false
                holder. itemBinding.checkDonBtn.isVisible=true
            }else{
                holder. itemBinding.doneView.isVisible=true
                holder.   itemBinding.checkDonBtn.isVisible=false
            }
        }
    }



    inner class VitalsSignsViewHolder(
        var itemBinding: ItemMedicineReminderBinding
    ) : RecyclerView.ViewHolder(itemBinding.root) {

        init {

            itemBinding.medicineImage.setOnClickListener {
                onItemClick(getItem(adapterPosition))
            }

            itemBinding.checkDonBtn.setOnClickListener {
                onItemClickTakeMedicine(getItem(adapterPosition))
            }

        }

        fun bind(item: MedicineListData) {
            itemBinding.data = item
        }
    }
}
