package com.codesroots.doctors.ui.vitalsignsfragment

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.vitalsign.VitalSign
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.ItemVitalSignBinding
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter


class VitalSignsAdapter  (  private val onItemClick: (VitalSign) -> Unit
) : ListAdapter<VitalSign, VitalSignsAdapter.VitalSignViewHolder>(Companion) {

    companion object : DiffUtil.ItemCallback<VitalSign>() {
        override fun areItemsTheSame(oldItem: VitalSign, newItem: VitalSign): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: VitalSign, newItem: VitalSign): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VitalSignViewHolder {
        val binding = ItemVitalSignBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VitalSignViewHolder(binding) {
            onItemClick(currentList[it])
        }
    }

    override fun onBindViewHolder(holder: VitalSignViewHolder, position: Int) {
        val item = currentList[position]
        item?.let {
            holder.bind(it)
        }
    }

  inner  class VitalSignViewHolder(private val binding: ItemVitalSignBinding,  onItemClick: (Int) -> Unit) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(vitalSign: VitalSign) {
            binding.vitalSign = vitalSign
            setupChart(binding.lineChart, vitalSign)
            binding.executePendingBindings()
        }
    }
    private fun setupChart(chart: LineChart, vitalSign: VitalSign) {
        val entries = vitalSign.readings.mapIndexed { index, value ->
            Entry(index.toFloat(), value.toFloat())
        }

        val dataSet = LineDataSet(entries, vitalSign.name).apply {
            color = Color.parseColor("#ab9afe")  // Set line color to #ab9afe
            valueTextColor = Color.TRANSPARENT  // Make the value text transparent
            lineWidth = 4f
            setDrawCircles(false)
            setDrawValues(false)  // Disable value drawing
            mode = LineDataSet.Mode.CUBIC_BEZIER
        }

        chart.apply {
            data = LineData(dataSet)
            description.isEnabled = false
            legend.isEnabled = false

            // Configure Y-axis
            axisLeft.apply {
                setDrawLabels(true)  // Enable labels
                setDrawGridLines(false)
                setDrawAxisLine(false)
                axisMinimum = 0f  // Minimum value
                axisMaximum = 500f  // Maximum value
                granularity = 100f  // Interval between values
            }

            axisRight.isEnabled = false

            // Configure X-axis
            xAxis.apply {
                position = XAxis.XAxisPosition.BOTTOM
                setDrawGridLines(false)
                granularity = 1f
                valueFormatter = IndexAxisValueFormatter(vitalSign.days)
            }

            setTouchEnabled(false)
            setPinchZoom(false)
            setScaleEnabled(false)
            invalidate()
        }
    }
}




