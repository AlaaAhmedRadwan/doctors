package com.codesroots.doctors.ui.appointmentsfragment

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.ui.doctors.filter.FilterDataUI
import com.codesroots.doctors.databinding.ItemAppointmentDoctorBinding

class DoctorsAppointmentAdapter(
    private val onItemClick: (FilterDataUI) -> Unit
) : ListAdapter<FilterDataUI, DoctorsAppointmentAdapter.DoctorViewHolder>(Companion) {

    companion object : DiffUtil.ItemCallback<FilterDataUI>() {
        override fun areItemsTheSame(oldItem: FilterDataUI, newItem: FilterDataUI): Boolean {
            return oldItem._id == newItem._id
        }

        override fun areContentsTheSame(oldItem: FilterDataUI, newItem: FilterDataUI): Boolean {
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

        fun bind(item: FilterDataUI) {
            itemBinding.doctorNameTextView.text = item.first_name.plus(" ").plus(item.last_name)
            itemBinding.doctorSpecializationTextView.text = item.biography
            itemBinding.doctorPriceTextView.text = item.price.toString()

            // Bind other views as necessary, such as specialization, time, price, etc.
        }
    }
}
