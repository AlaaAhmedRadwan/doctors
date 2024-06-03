package com.codesroots.doctors.ui.categoryfragment

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.appointments.Doctorz
import com.codesroots.doctors.databinding.ItemAppointmentDoctorBinding

import com.codesroots.doctors.databinding.ItemDoctorCategoryBinding

class DoctorsAppointmentAdapter(
    private val onItemClick: (Doctorz) -> Unit
) : ListAdapter<Doctorz, DoctorsAppointmentAdapter.CategoryViewHolder>(Companion) {

    companion object : DiffUtil.ItemCallback<Doctorz>() {
        override fun areItemsTheSame(oldItem: Doctorz, newItem: Doctorz): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Doctorz, newItem: Doctorz): Boolean {
            return oldItem == newItem
        }
    }

    private var selectedPosition = RecyclerView.NO_POSITION

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemAppointmentDoctorBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoryViewHolder(binding) {
            onItemClick(currentList[it])
            val previousPosition = selectedPosition
            selectedPosition = it
            notifyItemChanged(previousPosition)
            notifyItemChanged(selectedPosition)
        }
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val item = currentList[position]
        item?.let {
            holder.bind(it)
        }
    }

    inner class CategoryViewHolder(
        private val itemBinding: ItemAppointmentDoctorBinding,
        onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(itemBinding.root) {

        init {
            itemBinding.root.setOnClickListener {
                onItemClick(adapterPosition)
            }
        }

        fun bind(item: Doctorz) {
            itemBinding.doctorNameTextView.text = item.last_name


        }
    }
}
