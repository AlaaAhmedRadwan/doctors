package com.codesroots.doctors.ui.vitalsignsfragment

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.content.ContentValues
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import androidx.annotation.RequiresApi
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.codesroots.data.models.response.chartdata.ChartData
import com.codesroots.data.models.response.chartdata.ChartDataResponse
import com.codesroots.data.models.response.vitalsign.alltabels.VitalTablesResponse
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
import com.google.android.material.datepicker.MaterialDatePicker
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.util.Calendar
import java.util.Date
import java.util.Locale


class VitalSignsFragment : BaseFragment(true) {

    private lateinit var binding: VitalSignsFragmentBinding

    private val viewModel: ReportsViewModel by viewModels()
    private var startDate:String=""
    private val  endDate: String =""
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
        getAllData("","")
        binding.filterIcon.setOnClickListener {
            showDateRangePicker()
        }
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

                    it.chartData?.let { it1 -> setupSpinner(it1) }
                    it.chartData?.let { it1 -> updateChartData(it1, "pressures") }
                }
            }
        }
    }




    @SuppressLint("HardwareIds")
    private fun getAllData(startDate: String, endDate: String) {
        lifecycleScope.launch {
            viewModel.intentChannel.send(
                ReportsIntent.GetChartData(prefUtil.getUserID()!!, startDate, endDate)
            )
        }
    }
    private fun showDateRangePicker() {
        val builder = MaterialDatePicker.Builder.dateRangePicker()
        builder.setTitleText("Select Date Range")

        val dateRangePicker = builder.build()

        dateRangePicker.addOnPositiveButtonClickListener { selection ->
            val startDateMillis = selection.first
            val endDateMillis = selection.second

            val startDate = formatDate(startDateMillis)
            val endDate = formatDate(endDateMillis)

            // Update UI
            binding.textSelectDate.text = "$startDate to $endDate"

            // Send data to fragment to update chart
            getAllData(startDate, endDate)
        }

        dateRangePicker.show(parentFragmentManager, "DATE_PICKER")
    }

    private fun setupSpinner(data: ChartDataResponse) {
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
    private fun updateChartData(chartDataResponse: ChartDataResponse, category: String) {
        val chartData = chartDataResponse.data.chartData ?: ChartData()

        val (readings, dates) = when (category) {
            "pressures" -> {
                binding.name.text = "Blood Pressure"
                val values = chartDataResponse.data.pressures?.mapNotNull { it.sys?.toDouble() } ?: emptyList()
                val createdAtDates = chartData.latestPressure.mapNotNull { it.createdAt?.let { formatDate(it) } }
                values to createdAtDates
            }

            "beats" -> {
                binding.name.text = "Heart Rate"
                val values = chartDataResponse.data.beats?.mapNotNull { it.value?.toDouble() } ?: emptyList()
                val createdAtDates = chartData.latestBeats.mapNotNull { it.createdAt?.let { formatDate(it) } }
                values to createdAtDates
            }

            "fluids" -> {
                binding.name.text = "Fluids Balance"
                val values = chartDataResponse.data.fluids?.mapNotNull { it.balance?.toDouble() } ?: emptyList()
                val createdAtDates = chartData.latestFluids.mapNotNull { it.createdAt?.let { formatDate(it) } }
                values to createdAtDates
            }

            "oxygen" -> {
                binding.name.text = "Oxygen Level"
                val values = chartDataResponse.data.oxygen?.mapNotNull { it.value?.toDouble() } ?: emptyList()
                val createdAtDates = chartData.latestOxygen.mapNotNull { it.createdAt?.let { formatDate(it) } }
                values to createdAtDates
            }

            "rbs" -> {
                binding.name.text = "Blood Sugar Level"
                val values = chartDataResponse.data.rbs?.mapNotNull { it.value?.toDouble() } ?: emptyList()
                val createdAtDates = chartData.latestRBS.mapNotNull { it.createdAt?.let { formatDate(it) } }
                values to createdAtDates
            }

            "weight" -> {
                binding.name.text = "Weight"
                val values = chartDataResponse.data.weight?.mapNotNull { it.value?.toDouble() } ?: emptyList()
                val createdAtDates = chartData.latestWeight.mapNotNull { it.createdAt?.let { formatDate(it) } }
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
                uiState.chartData?.let {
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
    private fun formatDate(timeInMillis: Long): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return sdf.format(Date(timeInMillis))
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
            color = Color.parseColor("#065180")
            valueTextColor = Color.TRANSPARENT
            lineWidth = 5f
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

