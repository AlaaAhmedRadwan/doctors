package com.codesroots.doctors.ui.reportsfragment.adapters
import android.view.LayoutInflater
import androidx.recyclerview.widget.ListAdapter

import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.vitalsign.alltabels.Oxygen
import com.codesroots.data.models.response.vitalsign.alltabels.Pressure
import com.codesroots.doctors.databinding.ItemVitalSignsHeaderBinding
import com.codesroots.doctors.databinding.ItemVitalSignsOxygenBinding
import com.codesroots.doctors.databinding.ItemVitalSignsPressureBinding

class OxygenAdapter(
    private val onItemClick: (Oxygen) -> Unit
) : ListAdapter<Oxygen, OxygenAdapter.PressuresViewHolder>(Companion) {

    companion object : DiffUtil.ItemCallback<Oxygen>() {
        override fun areItemsTheSame(oldItem: Oxygen, newItem: Oxygen): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Oxygen, newItem: Oxygen): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PressuresViewHolder {
        val binding = ItemVitalSignsOxygenBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PressuresViewHolder(binding) {
            onItemClick(currentList[it])
        }
    }

    override fun onBindViewHolder(holder: PressuresViewHolder, position: Int) {
        val item = currentList[position]
        holder.bind(item)
    }

    inner class PressuresViewHolder(
        private val itemBinding: ItemVitalSignsOxygenBinding,
        onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(itemBinding.root) {

        init {
            itemBinding.root.setOnClickListener {
                onItemClick(adapterPosition)
            }
        }
        fun bind(item: Oxygen) {
            itemBinding.data = item
        }
    }
}
