package com.codesroots.doctors.ui.categoryfragment

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.appointments.Doctorz
import com.codesroots.doctors.databinding.ItemAppointmentDoctorBinding

class DoctorsAppointmentAdapter(
    private val onItemClick: (Doctorz) -> Unit
) : ListAdapter<Doctorz, DoctorsAppointmentAdapter.DoctorViewHolder>(Companion) {

    companion object : DiffUtil.ItemCallback<Doctorz>() {
        override fun areItemsTheSame(oldItem: Doctorz, newItem: Doctorz): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Doctorz, newItem: Doctorz): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DoctorViewHolder {
        val binding = ItemAppointmentDoctorBinding.inflate(LayoutInflater.from(parent.context), parent, false)

        return DoctorViewHolder(binding) {
            onItemClick(currentList[it])
//            val action = DoctorListFragmentDirections.actionDoctorListFragmentToDoctorDetailsFragment(currentList[it].id)
//            binding.root.findNavController().navigate(action)
        }
    }

    override fun onBindViewHolder(holder: DoctorViewHolder, position: Int) {
        val item = currentList[position]
        item?.let {
            holder.bind(it)
        }
    }

    inner class DoctorViewHolder(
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
            // Bind other views as necessary, such as specialization, time, price, etc.
        }
    }
}
