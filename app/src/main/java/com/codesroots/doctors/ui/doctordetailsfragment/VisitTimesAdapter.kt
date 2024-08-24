package com.codesroots.doctors.ui.doctordetailsfragment
import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.ItemVisitTimeBinding

class VisitTimesAdapter : RecyclerView.Adapter<VisitTimesAdapter.VisitTimeViewHolder>() {

    private val visitTimes = listOf(
        VisitTime("Monday", "26, August 2023", "09:00 AM"),
        VisitTime("Tuesday", "27, August 2023", "10:00 AM"),
        // Add more visit times as needed
    )

    private var selectedPosition = -1  // Variable to store the selected position

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VisitTimeViewHolder {
        val binding = ItemVisitTimeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VisitTimeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: VisitTimeViewHolder, @SuppressLint("RecyclerView") position: Int) {
        holder.bind(visitTimes[position], position == selectedPosition)

        // Set the click listener to update the selected position and refresh the UI
        holder.itemView.setOnClickListener {
            val previousPosition = selectedPosition
            selectedPosition = position
            notifyItemChanged(previousPosition)  // Refresh previously selected item
            notifyItemChanged(position)  // Refresh newly selected item
        }
    }

    override fun getItemCount(): Int = visitTimes.size

    class VisitTimeViewHolder(private val binding: ItemVisitTimeBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(visitTime: VisitTime, isSelected: Boolean) {
            binding.dayTextView.text = visitTime.day
            binding.dateTextView.text = visitTime.date
            binding.timeTextView.text = visitTime.time

            // Change the background color based on whether the item is selected
            if (isSelected) {
                binding.root.setBackgroundResource(R.drawable.selected_time_item_bg) // Use your selected background

            } else {
                binding.root.setBackgroundResource(R.drawable.defalut_time_item_bg) // Use your default background
            }
        }
    }

    data class VisitTime(val day: String, val date: String, val time: String)
}
