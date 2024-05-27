package com.codesroots.doctors.ui.vitalsignfragment

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.vitalsigns.VitalSign
import com.codesroots.doctors.databinding.ItemVitalSignsBinding

class VitalsSignsAdapter(
    private val onItemClick: (VitalSign) -> Unit
) : ListAdapter<VitalSign, VitalsSignsAdapter.VitalsSignsViewHolder>(Companion) {

    companion object : DiffUtil.ItemCallback<VitalSign>() {
        override fun areItemsTheSame(oldItem: VitalSign, newItem: VitalSign): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: VitalSign, newItem: VitalSign): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VitalsSignsViewHolder {
        val binding = ItemVitalSignsBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VitalsSignsViewHolder(binding) {
            onItemClick(currentList[it])
        }
    }

    override fun onBindViewHolder(holder: VitalsSignsViewHolder, position: Int) {
        val item = currentList[position]
        item?.let {
            holder.bind(it)
        }
    }

    inner class VitalsSignsViewHolder(
        private val itemBinding: ItemVitalSignsBinding,
        onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(itemBinding.root) {

        init {
            itemBinding.root.setOnClickListener {
                onItemClick(adapterPosition)
            }
        }
        fun bind(item: VitalSign) {
            itemBinding.data = item
        }
    }
}
