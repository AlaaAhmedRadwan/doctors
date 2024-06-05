package com.codesroots.doctors.ui.doctordetails

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.doctors.databinding.ItemDoctorCategoryBinding


class SpecialitiesAdapter(
    private val specialities: List<String>,
    private val onItemClick: (String) -> Unit
) : RecyclerView.Adapter<SpecialitiesAdapter.SpecialityViewHolder>() {

    private var selectedPosition = -1

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SpecialityViewHolder {
        val binding = ItemDoctorCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SpecialityViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SpecialityViewHolder, position: Int) {
        holder.bind(specialities[position], position)
    }

    override fun getItemCount(): Int = specialities.size

    inner class SpecialityViewHolder(
        private val binding: ItemDoctorCategoryBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(speciality: String, position: Int) {
            binding.categoryTextView.text = speciality

        }
    }
}
