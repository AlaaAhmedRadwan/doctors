package com.codesroots.doctors.ui.medicationfragments

import android.annotation.SuppressLint
import android.graphics.Color
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SeekBar
import android.widget.SeekBar.OnSeekBarChangeListener
import androidx.core.view.isVisible
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.medicine_list.MedicineListData
import com.codesroots.doctors.base.LOG_TAG
import com.codesroots.doctors.databinding.ItemMedicineReminderBinding


class MedicineAdapter(
    private val onItemClick: (MedicineListData) -> Unit,
    private val onItemClickTakeMedicine: (MedicineListData) -> Unit

) : ListAdapter<MedicineListData, MedicineAdapter.VitalsSignsViewHolder>(DiffCallback) {

    companion object DiffCallback : DiffUtil.ItemCallback<MedicineListData>() {
        override fun areItemsTheSame(
            oldItem: MedicineListData,
            newItem: MedicineListData
        ): Boolean {
            return oldItem._id == newItem._id
        }

        override fun areContentsTheSame(
            oldItem: MedicineListData,
            newItem: MedicineListData
        ): Boolean {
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

    @SuppressLint("NewApi")
    override fun onBindViewHolder(holder: VitalsSignsViewHolder, position: Int) {
        val item = getItem(position) // Use getItem() instead of currentList[position]
        holder.bind(item)
        val remainingDoses = (item.totalDoses ?: 0) - (item.dosesTaken ?: 0)
        val doseList = ArrayList<String>()

        if (!item.medicationtimes.isNullOrEmpty())
            if (item.matchingDoseTime.isNotEmpty()) {
                for (i in item.dosetimes.indices) {
                    for (j in item.medicationtimes.indices) {
                        if (item.dosetimes[i].time != item.matchingDoseTime[j].time) {
                            doseList.add(item.dosetimes[i].time)
                        }
                    }
                }
                holder.itemBinding.medicineTime2.text = doseList.joinToString(" | ")

                if (item.dosetimes.size == 1) holder.itemBinding.line.isVisible = false


                holder.itemBinding.medicineTime.text =
                  item.matchingDoseTime.joinToString(" | ") { it.time }
                holder.itemBinding.medicineTime.setTextColor(Color.parseColor("#386DD8"))

            } else {
                holder.itemBinding.medicineTime.text = "Doses taken" // Handle empty case
                holder.itemBinding.medicineTime.setTextColor(Color.parseColor("#18A86B"))
            }


        holder.itemBinding.tvRemainingCapsules.text = "$remainingDoses Capsules left"
        holder.itemBinding.progressBar.setOnSeekBarChangeListener(object :
            OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar, progress: Int, fromUser: Boolean) {
                if (progress == 100) holder.itemBinding.tvRemainingCapsules.isVisible = false
                else holder.itemBinding.tvRemainingCapsules.isVisible = true
            }

            override fun onStartTrackingTouch(seekBar: SeekBar) {
            }

            override fun onStopTrackingTouch(seekBar: SeekBar) {

            }
        })

        if (item != null) {
            if (!item.matchingDoseTime.isEmpty()) {
                holder.itemBinding.doneView.isVisible = false
                holder.itemBinding.checkDonBtn.isVisible = true
            } else {
                holder.itemBinding.doneView.isVisible = true
                holder.itemBinding.checkDonBtn.isVisible = false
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
