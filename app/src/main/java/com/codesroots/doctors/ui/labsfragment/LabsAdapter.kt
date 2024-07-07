package com.codesroots.doctors.ui.labsfragment

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.text.HtmlCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.notifications.Notification
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.NotificationItemBinding

class LabsAdapter(
    private val onItemClick: (Notification) -> Unit
) :
    ListAdapter<Notification, LabsAdapter.LabsViewHolder>(Companion) {


    companion object : DiffUtil.ItemCallback<Notification>() {
        override fun areItemsTheSame(
            oldItem: Notification,
            newItem: Notification
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldOrder: Notification,
            newOrder: Notification
        ): Boolean {
            return oldOrder == newOrder
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): LabsViewHolder {
        val binding =
            NotificationItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)

        return LabsViewHolder(binding) {
            onItemClick(currentList[it])
        }
    }

    override fun onBindViewHolder(holder: LabsViewHolder, position: Int) {
        val item = currentList[position]
        item?.let {
            holder.bind(it)
        }
    }

    inner class LabsViewHolder(
        private val itemBinding: NotificationItemBinding,
        onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(itemBinding.root) {

        init {
//            itemBinding.container.setOnClickListener {
//                onItemClick(adapterPosition)
//            }
        }

        fun bind(item: Notification) {
            itemBinding.data = item
        }
    }
}