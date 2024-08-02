package com.codesroots.doctors.ui.reportsfragment.adapters
import android.view.LayoutInflater
import androidx.recyclerview.widget.ListAdapter

import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.vitalsign.alltabels.Beat
import com.codesroots.data.models.response.vitalsign.alltabels.Pressure
import com.codesroots.doctors.databinding.ItemVitalSignsBeatsBinding
import com.codesroots.doctors.databinding.ItemVitalSignsHeaderBinding
import com.codesroots.doctors.databinding.ItemVitalSignsPressureBinding

class BeatsAdapter(
    private val onItemClick: (Beat) -> Unit
) : ListAdapter<Beat, BeatsAdapter.PressuresViewHolder>(Companion) {

    companion object : DiffUtil.ItemCallback<Beat>() {
        override fun areItemsTheSame(oldItem: Beat, newItem: Beat): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Beat, newItem: Beat): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PressuresViewHolder {
        val binding = ItemVitalSignsBeatsBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PressuresViewHolder(binding) {
            onItemClick(currentList[it])
        }
    }

    override fun onBindViewHolder(holder: PressuresViewHolder, position: Int) {
        val item = currentList[position]
        holder.bind(item)
    }

    inner class PressuresViewHolder(
        private val itemBinding: ItemVitalSignsBeatsBinding,
        onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(itemBinding.root) {

        init {
            itemBinding.root.setOnClickListener {
                onItemClick(adapterPosition)
            }
        }
        fun bind(item: Beat) {
            itemBinding.data = item
        }
    }
}
