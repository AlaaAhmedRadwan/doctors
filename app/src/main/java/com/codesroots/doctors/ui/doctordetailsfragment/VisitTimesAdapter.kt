package com.codesroots.doctors.ui.doctordetailsfragment
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.doctors.databinding.ItemVisitTimeBinding

class VisitTimesAdapter : RecyclerView.Adapter<VisitTimesAdapter.VisitTimeViewHolder>() {

    private val visitTimes = listOf(
        VisitTime("Monday", "26, August 2023", "09:00 AM"),
        VisitTime("Tuesday", "27, August 2023", "10:00 AM"),
        // Add more visit times as needed
    )

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VisitTimeViewHolder {
        val binding = ItemVisitTimeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VisitTimeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: VisitTimeViewHolder, position: Int) {
        holder.bind(visitTimes[position])
    }

    override fun getItemCount(): Int = visitTimes.size

    class VisitTimeViewHolder(private val binding: ItemVisitTimeBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(visitTime: VisitTime) {
            binding.dayTextView.text = visitTime.day
            binding.dateTextView.text = visitTime.date
            binding.timeTextView.text = visitTime.time
            // You can also set the icon if needed
        }
    }

    data class VisitTime(val day: String, val date: String, val time: String)
}
