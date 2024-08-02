package com.codesroots.doctors.ui.reportsfragment.adapters
import android.view.LayoutInflater
import androidx.recyclerview.widget.ListAdapter

import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.vitalsign.alltabels.Pressure
import com.codesroots.doctors.databinding.ItemVitalSignsHeaderBinding
import com.codesroots.doctors.databinding.ItemVitalSignsPressureBinding

class PressuresAdapter(
    private val onItemClick: (Pressure) -> Unit
) : ListAdapter<Pressure, PressuresAdapter.PressuresViewHolder>(Companion) {

    companion object : DiffUtil.ItemCallback<Pressure>() {
        override fun areItemsTheSame(oldItem: Pressure, newItem: Pressure): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Pressure, newItem: Pressure): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PressuresViewHolder {
        val binding = ItemVitalSignsPressureBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PressuresViewHolder(binding) {
            onItemClick(currentList[it])
        }
    }

    override fun onBindViewHolder(holder: PressuresViewHolder, position: Int) {
        val item = currentList[position]
        holder.bind(item)
    }

    inner class PressuresViewHolder(
        private val itemBinding: ItemVitalSignsPressureBinding,
        onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(itemBinding.root) {

        init {
            itemBinding.root.setOnClickListener {
                onItemClick(adapterPosition)
            }
        }
        fun bind(item: Pressure) {
            itemBinding.data = item
        }
    }
}
