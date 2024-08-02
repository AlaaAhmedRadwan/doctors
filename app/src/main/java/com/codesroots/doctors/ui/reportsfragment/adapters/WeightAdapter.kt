package com.codesroots.doctors.ui.reportsfragment.adapters
import android.view.LayoutInflater
import androidx.recyclerview.widget.ListAdapter

import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.vitalsign.alltabels.Rb
import com.codesroots.data.models.response.vitalsign.alltabels.Pressure
import com.codesroots.data.models.response.vitalsign.alltabels.Weight
import com.codesroots.doctors.databinding.ItemVitalSignsHeaderBinding

import com.codesroots.doctors.databinding.ItemVitalSignsPressureBinding
import com.codesroots.doctors.databinding.ItemVitalSignsRbsBinding
import com.codesroots.doctors.databinding.ItemVitalSignsWeightBinding

class WeightAdapter(
    private val onItemClick: (Weight) -> Unit
) : ListAdapter<Weight, WeightAdapter.PressuresViewHolder>(Companion) {

    companion object : DiffUtil.ItemCallback<Weight>() {
        override fun areItemsTheSame(oldItem: Weight, newItem: Weight): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Weight, newItem: Weight): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PressuresViewHolder {
        val binding = ItemVitalSignsWeightBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PressuresViewHolder(binding) {
            onItemClick(currentList[it])
        }
    }

    override fun onBindViewHolder(holder: PressuresViewHolder, position: Int) {
        val item = currentList[position]
        holder.bind(item)
    }

    inner class PressuresViewHolder(
        private val itemBinding: ItemVitalSignsWeightBinding,
        onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(itemBinding.root) {

        init {
            itemBinding.root.setOnClickListener {
                onItemClick(adapterPosition)
            }
        }
        fun bind(item: Weight) {
            itemBinding.data = item
        }
    }
}
