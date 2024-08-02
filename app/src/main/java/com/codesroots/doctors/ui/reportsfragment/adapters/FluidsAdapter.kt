package com.codesroots.doctors.ui.reportsfragment.adapters
import android.view.LayoutInflater
import androidx.recyclerview.widget.ListAdapter

import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.vitalsign.alltabels.Fluid
import com.codesroots.data.models.response.vitalsign.alltabels.Pressure
import com.codesroots.doctors.databinding.ItemVitalSignsFluidBinding
import com.codesroots.doctors.databinding.ItemVitalSignsHeaderBinding
import com.codesroots.doctors.databinding.ItemVitalSignsPressureBinding

class FluidsAdapter(
    private val onItemClick: (Fluid) -> Unit
) : ListAdapter<Fluid, FluidsAdapter.PressuresViewHolder>(Companion) {

    companion object : DiffUtil.ItemCallback<Fluid>() {
        override fun areItemsTheSame(oldItem: Fluid, newItem: Fluid): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Fluid, newItem: Fluid): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PressuresViewHolder {
        val binding = ItemVitalSignsFluidBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PressuresViewHolder(binding) {
            onItemClick(currentList[it])
        }
    }

    override fun onBindViewHolder(holder: PressuresViewHolder, position: Int) {
        val item = currentList[position]
        holder.bind(item)
    }

    inner class PressuresViewHolder(
        private val itemBinding: ItemVitalSignsFluidBinding,
        onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(itemBinding.root) {

        init {
            itemBinding.root.setOnClickListener {
                onItemClick(adapterPosition)
            }
        }
        fun bind(item: Fluid) {
            itemBinding.data = item
        }
    }
}
