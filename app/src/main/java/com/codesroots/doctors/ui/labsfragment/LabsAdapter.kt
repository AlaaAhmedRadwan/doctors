package com.codesroots.doctors.ui.labsfragment

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.ui.images.LabsItem
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.ItemFileBinding

class LabsAdapter(
    private val context: Context,
    private val onItemClick: (LabsItem) -> Unit,
    private val onShowPopup: (View, LabsItem, Int) -> Unit,
) : ListAdapter<LabsItem, LabsAdapter.XrayViewHolder>(Companion) {

    companion object : DiffUtil.ItemCallback<LabsItem>() {
        override fun areItemsTheSame(oldItem: LabsItem, newItem: LabsItem): Boolean {
            return oldItem is LabsItem.XrayItem && newItem is LabsItem.XrayItem &&
                    oldItem.labs._id == newItem.labs._id
        }

        override fun areContentsTheSame(oldItem: LabsItem, newItem: LabsItem): Boolean {
            return oldItem == newItem
        }
    }

    fun removeItem(position: Int) {
        val updatedList = currentList.toMutableList()
        if (position in updatedList.indices) {
            updatedList.removeAt(position)
            submitList(updatedList)
        }
    }

    override fun getItemViewType(position: Int): Int = R.layout.item_file

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): XrayViewHolder {
        val binding = ItemFileBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return XrayViewHolder(binding)
    }

    override fun onBindViewHolder(holder: XrayViewHolder, position: Int) {
        if (position in 0 until itemCount) {  // Ensure valid index
            val item = getItem(position)
            if (item is LabsItem.XrayItem) {
                holder.bind(item)
            }
        }
    }


    inner class XrayViewHolder(
        private val binding: ItemFileBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.imageViewFileIcon.setOnClickListener {
                val pos = adapterPosition
                if (pos != RecyclerView.NO_POSITION) {
                    onItemClick(getItem(pos))
                }
            }
            binding.moreLayout.setOnClickListener {
                val pos = adapterPosition
                if (pos != RecyclerView.NO_POSITION) {
                    onShowPopup(binding.root, getItem(pos), pos)
                }
            }
        }

        fun bind(item: LabsItem.XrayItem) {
            if (item.labs != null) {
                binding.xray = item.labs
                binding.executePendingBindings()
            }
        }
    }
}
