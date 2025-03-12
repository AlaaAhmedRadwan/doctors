package com.codesroots.doctors.ui.reportsfragment

import android.annotation.SuppressLint
import android.content.ContentValues
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.fragment.app.setFragmentResultListener
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.ReportsFragmentBinding
import com.codesroots.doctors.ui.addvitalsignsfragment.AddVitalSignsFragment
import com.codesroots.doctors.ui.reportsfragment.adapters.BeatsAdapter
import com.codesroots.doctors.ui.reportsfragment.adapters.FluidsAdapter
import com.codesroots.doctors.ui.reportsfragment.adapters.OxygenAdapter
import com.codesroots.doctors.ui.reportsfragment.adapters.PressuresAdapter
import com.codesroots.doctors.ui.reportsfragment.adapters.RBSAdapter
import com.codesroots.doctors.ui.reportsfragment.adapters.WeightAdapter
import com.codesroots.doctors.ui.reportsfragment.uistate.ReportsUiState
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch

class ReportsFragment : BaseFragment(true) {

    private lateinit var binding: ReportsFragmentBinding

    private val viewModel: ReportsViewModel by viewModels()

    private lateinit var pressuresAdapter: PressuresAdapter
    private lateinit var beatsAdapter: BeatsAdapter
    private lateinit var oxygenAdapter: OxygenAdapter
    private lateinit var fluidsAdapter: FluidsAdapter
    private lateinit var rbsAdapter: RBSAdapter
    private lateinit var weightAdapter: WeightAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = ReportsFragmentBinding.inflate(inflater, container, false)

        setupRecyclerViews()
        observeUiState()
        getAllData()
        binding.addButton.setOnClickListener {
            showUpAddVitalSignsFragment()
        }

        // Set up the result listener

        binding.backIcon.setOnClickListener {
            findNavController().navigateUp()

        }
        return binding.root
    }
    private fun setupExpandableSection(
        expandIcon: ImageView,
        linearLayout: LinearLayout,
        expandIconResId: Int,
        collapseIconResId: Int
    ) {
        expandIcon.setOnClickListener {
            if (linearLayout.visibility == View.VISIBLE) {
                linearLayout.visibility = View.GONE
                expandIcon.setImageResource(collapseIconResId)
            } else {
                linearLayout.visibility = View.VISIBLE
                expandIcon.setImageResource(expandIconResId)
            }
        }
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        Log.d("ReportsFragment", "Setting fragment result listener")
        setFragmentResultListener("request_key") { requestKey, bundle ->
            val result = bundle.getString("key_result")
            getAllData()
            Toast.makeText(context, "Result received: $result", Toast.LENGTH_SHORT).show()
        }
        setupExpandableSection(
            view.findViewById(R.id.expandPressureIcon),
            view.findViewById(R.id.pressureLayout),
            R.drawable. arrow_up, // Expand icon
            R.drawable.ic_dropdown // Collapse icon
        )

        setupExpandableSection(
            view.findViewById(R.id.expandBeatsIcon),
            view.findViewById(R.id.beatsLayout),
            R.drawable. arrow_up, // Expand icon
            R.drawable.ic_dropdown // Collapse icon
        )
        setupExpandableSection(
            view.findViewById(R.id.expandOxygenIcon),
            view.findViewById(R.id.oxygenLayout),
            R.drawable. arrow_up, // Expand icon
            R.drawable.ic_dropdown // Collapse icon
        )

              setupExpandableSection(
            view.findViewById(R.id.expandFluidIcon),
            view.findViewById(R.id.fluidsLayout),
            R.drawable. arrow_up, // Expand icon
            R.drawable.ic_dropdown // Collapse icon
        )

              setupExpandableSection(
            view.findViewById(R.id.expandWeightIcon),
            view.findViewById(R.id.weightLayout),
            R.drawable. arrow_up, // Expand icon
            R.drawable.ic_dropdown // Collapse icon
        )

          setupExpandableSection(
            view.findViewById(R.id.expandRbsIcon),
            view.findViewById(R.id.rbsLayout),
            R.drawable.arrow_up, // Expand icon
            R.drawable.ic_dropdown // Collapse icon
        )


    }
    private fun showUpAddVitalSignsFragment() {
        val addVitalSignsFragment = AddVitalSignsFragment()
        addVitalSignsFragment.show(childFragmentManager, "AddVitalSignsFragment")
    }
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
                    observeVitalResponse(it)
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

    private fun observeVitalResponse(uiState: ReportsUiState) {
        uiState.vitalTablesData?.let { vitalTablesData ->
            pressuresAdapter.submitList(vitalTablesData.data.pressures)
            beatsAdapter.submitList(vitalTablesData.data.beats)
            oxygenAdapter.submitList(vitalTablesData.data.oxygen)
            weightAdapter.submitList(vitalTablesData.data.weight)
            fluidsAdapter.submitList(vitalTablesData.data.fluids)
            rbsAdapter.submitList(vitalTablesData.data.rbs)

            Snackbar.make(binding.root, "Data loaded successfully", Snackbar.LENGTH_LONG).show()
        } ?: run {
        }
    }

    private fun setupRecyclerViews() {
        pressuresAdapter = PressuresAdapter { /* Handle item click */ }
        beatsAdapter = BeatsAdapter { /* Handle item click */ }
        oxygenAdapter = OxygenAdapter { /* Handle item click */ }
        weightAdapter = WeightAdapter { /* Handle item click */ }
        fluidsAdapter = FluidsAdapter { /* Handle item click */ }
        rbsAdapter = RBSAdapter { /* Handle item click */ }

        binding.pressureRecyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = pressuresAdapter
        }
        binding.beatsRecyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = beatsAdapter
        }
        binding.oxygenRecyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = oxygenAdapter
        }
        binding.weightRecyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = weightAdapter
        }
        binding.fluidsRecyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = fluidsAdapter
        }
        binding.rbsRecyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = rbsAdapter
        }
    }
}
