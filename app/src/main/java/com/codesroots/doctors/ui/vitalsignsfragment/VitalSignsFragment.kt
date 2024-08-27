package com.codesroots.doctors.ui.vitalsignsfragment

import android.annotation.SuppressLint
import android.content.ContentValues
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.annotation.RequiresApi
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.codesroots.data.models.response.vitalsign.VitalSign
import com.codesroots.data.models.response.vitalsign.alltabels.Beat
import com.codesroots.data.models.response.vitalsign.alltabels.Fluid
import com.codesroots.data.models.response.vitalsign.alltabels.Oxygen
import com.codesroots.data.models.response.vitalsign.alltabels.Pressure
import com.codesroots.data.models.response.vitalsign.alltabels.Rb
import com.codesroots.data.models.response.vitalsign.alltabels.VitalTabelsResponse
import com.codesroots.data.models.response.vitalsign.alltabels.Weight
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.VitalSignsFragmentBinding
import com.codesroots.doctors.ui.reportsfragment.ReportsIntent
import com.codesroots.doctors.ui.reportsfragment.ReportsViewModel
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import kotlinx.coroutines.launch
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter


class VitalSignsFragment : BaseFragment(true) {

    private lateinit var binding: VitalSignsFragmentBinding

    private val viewModel: ReportsViewModel by viewModels()

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = VitalSignsFragmentBinding.inflate(inflater, container, false)
        binding.backIcon.setOnClickListener {
            findNavController().navigateUp()

        }
        setupInitialChart()
        observeUiState()
        getAllData()
        return binding.root
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect {
                    onLoading(it.isLoading)
                    onFullScreenLoading(it.isLoadingFullScreen)
                    onMessageError(it.message)
                    handleError(it.userMessage?.errorEntity)?.let {
                        lifecycleScope.launch {
                            viewModel.intentChannel.send(ReportsIntent.UserMessageShown)
                        }
                    }
                    Log.i(ContentValues.TAG, "observeUiState: ${it.message}")

                    it.vitalTablesData?.let { it1 -> setupSpinner(it1) }
                    it.vitalTablesData?.let { it1 -> updateChartData(it1, "pressures") }
                }
            }
        }
    }




    @SuppressLint("HardwareIds")
    private fun getAllData() {
        lifecycleScope.launch {
            viewModel.intentChannel.send(ReportsIntent.VitalTables(prefUtil.getUserID()!!))
        }
    }

    private fun setupSpinner(data: VitalTabelsResponse) {
        binding.dropdownMenu.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            @RequiresApi(Build.VERSION_CODES.O)
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: View?,
                position: Int,
                id: Long
            ) {
                val selectedCategory = parent.getItemAtPosition(position).toString()
                updateChartData(data, selectedCategory)
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                // Do nothing
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun updateChartData(vitalData: VitalTabelsResponse, category: String) {
        val (readings, dates) = when (category) {
            "pressures" -> {
                val values = vitalData.pressures?.mapNotNull { it.sys } ?: emptyList()
                val createdAtDates =
                    vitalData.pressures?.mapNotNull { it.createdAt?.let { formatDate(it) } }
                        ?: emptyList()
                values to createdAtDates
            }

            "beats" -> {
                val values = vitalData.beats?.mapNotNull { it.value } ?: emptyList()
                val createdAtDates =
                    vitalData.beats?.mapNotNull { it.createdAt?.let { formatDate(it) } }
                        ?: emptyList()
                values to createdAtDates
            }

            "fluids" -> {
                val values = vitalData.fluids?.mapNotNull { it.balance } ?: emptyList()
                val createdAtDates =
                    vitalData.fluids?.mapNotNull { it.createdAt?.let { formatDate(it) } }
                        ?: emptyList()
                values to createdAtDates
            }

            "oxygen" -> {
                val values = vitalData.oxygen?.mapNotNull { it.value } ?: emptyList()
                val createdAtDates =
                    vitalData.oxygen?.mapNotNull { it.createdAt?.let { formatDate(it) } }
                        ?: emptyList()
                values to createdAtDates
            }


            "rbs" -> {
                val values = vitalData.rbs?.mapNotNull { it.value } ?: emptyList()
                val createdAtDates =
                    vitalData.rbs?.mapNotNull { it.createdAt?.let { formatDate(it) } }
                        ?: emptyList()
                values to createdAtDates
            }

            "weight" -> {
                val values = vitalData.weight?.mapNotNull { it.value } ?: emptyList()
                val createdAtDates =
                    vitalData.weight?.mapNotNull { it.createdAt?.let { formatDate(it) } }
                        ?: emptyList()
                values to createdAtDates
            }

            else -> emptyList<Double>() to emptyList()
        }

        setupChart(binding.lineChart, readings, dates)
    }
    @RequiresApi(Build.VERSION_CODES.O)
    private fun setupInitialChart() {
        // Load pressures data initially when the fragment is opened
        lifecycleScope.launch {
            viewModel.uiState.collect { uiState ->
                uiState.vitalTablesData?.let {
                    updateChartData(it, "pressures")
                }
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun formatDate(dateStr: String): String {
        val zonedDateTime = ZonedDateTime.parse(dateStr)
        val formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy")
        return zonedDateTime.format(formatter)
    }


    private fun setupChart(chart: LineChart, readings: List<Double>, dates: List<String>) {
        val entries = readings.mapIndexed { index, value ->
            Entry(index.toFloat(), value.toFloat())
        }

        if (entries.isEmpty()) {
            chart.clear()
            return
        }

        val dataSet = LineDataSet(entries, "Vital Data").apply {
            color = Color.parseColor("#ab9afe")
            valueTextColor = Color.TRANSPARENT
            lineWidth = 4f
            setDrawCircles(false)
            setDrawValues(false)
            mode = LineDataSet.Mode.CUBIC_BEZIER
        }

        chart.apply {
            data = LineData(dataSet)
            description.isEnabled = false
            legend.isEnabled = false

            axisLeft.apply {
                setDrawLabels(true)
                setDrawGridLines(false)
                setDrawAxisLine(false)
                axisMinimum = 0f
                axisMaximum = readings.maxOrNull()?.toFloat() ?: 100f
                granularity = 10f
            }

            axisRight.isEnabled = false

            xAxis.apply {
                position = XAxis.XAxisPosition.BOTTOM
                setDrawGridLines(false)
                granularity = 1f
                valueFormatter = object : IndexAxisValueFormatter(dates) {
                    override fun getFormattedValue(value: Float): String {
                        return dates.getOrNull(value.toInt())?.let { it.substring(0, 6) } ?: ""
                    }
                }

                // Adjust the number of labels based on the number of dates
                setLabelCount(dates.size.coerceAtMost(6), true)
                labelRotationAngle = -45f // Keep this to avoid overlap
            }


            setTouchEnabled(false)
            setPinchZoom(false)
            setScaleEnabled(false)
            notifyDataSetChanged() // Notify chart of data changes
            invalidate()  // Force a redraw of the chart
        }
    }
}

