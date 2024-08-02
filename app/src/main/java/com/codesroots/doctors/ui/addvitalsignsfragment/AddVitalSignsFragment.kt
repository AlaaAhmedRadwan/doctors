package com.codesroots.doctors.ui.addvitalsignsfragment

import android.annotation.SuppressLint
import android.os.Bundle
import android.text.InputType
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.setFragmentResult
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseBottomSheetFragment
import com.codesroots.doctors.databinding.AddVitalSignsRecordBinding

import com.codesroots.doctors.ui.reportsfragment.ReportsIntent
import com.codesroots.doctors.ui.reportsfragment.ReportsViewModel
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.textfield.TextInputEditText
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
@AndroidEntryPoint

class AddVitalSignsFragment: BaseBottomSheetFragment(true) {

    private var _binding: AddVitalSignsRecordBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ReportsViewModel by viewModels()
    private var currentCategory: String? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = AddVitalSignsRecordBinding.inflate(inflater, container, false)
        binding.viewModel = viewModel
        setupUI()
        observeUiState()

        binding.addRecordButton.setOnClickListener {
            sendIntentBasedOnCategory()
        }
        return binding.root
    }

    private fun setupUI() {
        binding.dropdownMenu.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                val selectedCategory = parent.getItemAtPosition(position).toString()
                onCategorySelected(selectedCategory)
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                // Do nothing
            }
        }
    }


    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {

                viewModel.uiState.collect { uiState ->
                    onLoading(uiState.isLoading)
                    onFullScreenLoading(uiState.isLoadingFullScreen)
                    onMessageError(uiState.message)

                    uiState.userMessage?.errorEntity?.let {
                        handleError(it)
                        lifecycleScope.launch {
                            viewModel.intentChannel.send(ReportsIntent.UserMessageShown)
                        }
                    }

                    when (currentCategory) {
                        "pressures" -> observeVitalResponse(uiState.addPressureData)
                        "beats" -> observeVitalResponse(uiState.addBeatsData)
                        "oxygen" -> observeVitalResponse(uiState.addOxygenData)
                        "weight" -> observeVitalResponse(uiState.addWeightData)
                        "fluids" -> observeVitalResponse(uiState.addFluidsData)
                        "rbs" -> observeVitalResponse(uiState.addRBSData)
                    }
                }
            }
        }
    }
    private fun getAllData() {
        lifecycleScope.launch {
            try {
                Toast.makeText(context, "Refreshing data...", Toast.LENGTH_SHORT).show()
                viewModel.intentChannel.send(ReportsIntent.VitalTables(prefUtil.getUserID()!!))
            } catch (e: Exception) {
                Log.e("AddVitalSignsFragment", "Error refreshing data", e)
                Toast.makeText(context, "Error refreshing data", Toast.LENGTH_SHORT).show()
            }
        }
    }
    private fun  <T> observeVitalResponse(data:  List<T>?) {
        if (!data.isNullOrEmpty()) {
            view?.let {
                Toast.makeText(requireContext(), requireContext().getString(R.string.successAdded), Toast.LENGTH_SHORT).show()
                // Prepare the result data
                val result = Bundle().apply {
                    putString("key_result", "some data")
                }

                // Set the result
                Log.d("AddVitalSignsFragment", "Setting result with key: request_key")
                setFragmentResult("request_key", result)
                dismiss()
                onFullScreenLoading(false)
            }
        } else {
            // Handle empty data case
        }
    }


    private val editTextsMap = mutableMapOf<String, TextInputEditText>()
    private fun onCategorySelected(category: String) {
        currentCategory = category
        updateInputFields(category)
    }
    private fun updateInputFields(category: String) {
        binding.inputContainer.removeAllViews()
        editTextsMap.clear()

        val fields = when (category) {
            "pressures" -> listOf("Systolic (sys)", "Diastolic (dys)", "Mean (mean)")
            "beats" -> listOf("Value", "Average (avg)")
            "oxygen" -> listOf("Oxygen Saturation (o2Sat)")
            "weight" -> listOf("Weight")
            "fluids" -> listOf("In","Out","Balance")
            "rbs" -> listOf("Value", "Average (avg)")
            else -> emptyList()
        }

        val rows = fields.chunked(3) // Divide the fields into rows of three items each

        for (row in rows) {
            val rowLayout = LinearLayout(requireContext()).apply {
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    setMargins(0, 16, 0, 0) // Adjust margin as needed
                }
                orientation = LinearLayout.HORIZONTAL
            }

            for (field in row) {
                val itemLayout = LinearLayout(requireContext()).apply {
                    layoutParams = LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        1f
                    ).apply {
                        setMargins(8, 8, 8, 8)
                    }
                    orientation = LinearLayout.VERTICAL
                }

                val textView = TextView(requireContext()).apply {
                    text = field
                    setPadding(0, 16, 0, 8)
                }

                val editText = TextInputEditText(requireContext()).apply {
                    hint = field
                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                    )

                        inputType =(InputType.TYPE_CLASS_NUMBER)

                    background = ContextCompat.getDrawable(requireContext(), R.drawable.vital_items_background)
                    setPadding(16, 16, 16, 16)
                }

                // Store the EditText reference
                editTextsMap[field] = editText

                itemLayout.addView(textView)
                itemLayout.addView(editText)
                rowLayout.addView(itemLayout)
            }

            binding.inputContainer.addView(rowLayout)
        }
    }
    private fun sendIntentBasedOnCategory() {
        currentCategory?.let { category ->
            when (category) {
                "pressures" -> {
                    val sys = editTextsMap["Systolic (sys)"]?.text.toString()
                    val dys = editTextsMap["Diastolic (dys)"]?.text.toString()
                    val mean = editTextsMap["Mean (mean)"]?.text.toString()
                    val patientId = prefUtil.getUserID()!! // Replace with actual patient ID
                    addPressureRecord(sys, mean, dys, patientId)
                }
                "beats" -> {
                    val value = editTextsMap["Value"]?.text.toString()
                    val avg = editTextsMap["Average (avg)"]?.text.toString()
                    val patientId = prefUtil.getUserID()!! // Replace with actual patient ID
                    addBeatsRecord(value, avg, patientId)
                }
                "oxygen" -> {
                    val o2Sat = editTextsMap["Oxygen Saturation (o2Sat)"]?.text.toString()
                    val patientId = prefUtil.getUserID()!! // Replace with actual patient ID
                    addOxygenRecord(o2Sat, patientId)
                }
                "weight" -> {
                    val weight = editTextsMap["Weight"]?.text.toString()
                    val patientId = prefUtil.getUserID()!! // Replace with actual patient ID
                    addWeightRecord(weight, patientId)
                }
                "fluids" -> {

                    val inValue = editTextsMap["In"]?.text.toString()
                    val outValue = editTextsMap["Out"]?.text.toString()
                    val balance = editTextsMap["Balance"]?.text.toString()
                    val patientId =prefUtil.getUserID()!! // Replace with actual patient ID
                    addFluidsRecord(inValue,outValue,balance, patientId)
                }
                "rbs" -> {
                    val value = editTextsMap["Value"]?.text.toString()
                    val avg = editTextsMap["Average (avg)"]?.text.toString()
                    val patientId = prefUtil.getUserID()!!// Replace with actual patient ID
                    addRbsRecord(value,avg, patientId)
                }
            }
        }
    }

    @SuppressLint("HardwareIds")
    private fun addPressureRecord(sys: String, mean: String, dys: String, patientId: String) {
        lifecycleScope.launch {
            viewModel.intentChannel.send(ReportsIntent.AddPressure(sys, mean, dys, patientId))
        }
    }

    private fun addBeatsRecord(value: String, avg: String, patientId: String) {
        lifecycleScope.launch {
        viewModel.intentChannel.send(ReportsIntent.AddBeats(value, avg, patientId))
        }
    }

    private fun addOxygenRecord(o2Sat: String, patientId: String) {
        lifecycleScope.launch {
           viewModel.intentChannel.send(ReportsIntent.AddOxygen(o2Sat, patientId))
        }
    }

    private fun addWeightRecord(weight: String, patientId: String) {
        lifecycleScope.launch {
         viewModel.intentChannel.send(ReportsIntent.AddWeight(weight, patientId))
        }
    }

    private fun addFluidsRecord(inValue:String,out:String,balance:String,patientId:String) {
        lifecycleScope.launch {
           viewModel.intentChannel.send(ReportsIntent.AddFluids(inValue,out,balance, patientId))
        }
    }

    private fun addRbsRecord(value: String, avg: String, patientId: String) {
        lifecycleScope.launch {
          viewModel.intentChannel.send(ReportsIntent.AddRbs(value, avg, patientId))
        }
    }




    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
