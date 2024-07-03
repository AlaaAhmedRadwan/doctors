package com.codesroots.doctors.ui.reportsfragment

import android.annotation.SuppressLint
import android.content.ContentValues
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.ReportsFragmentBinding
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch

class ReportsFragment : BaseFragment(true) {

    private lateinit var binding: ReportsFragmentBinding

    private lateinit var adapter: ReportsAdapter
    private val viewModel: ReportsViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = ReportsFragmentBinding.inflate(inflater, container, false)

        setupRecyclerView()

        observeUiState()
        getAllData()
        return binding.root
    }
    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState
                    .collect {
                        onLoading(it.isLoading)
                        onFullScreenLoading(it.isLoadingFullScreen)
                        onMessageError(it.message)
                        handleError(it.userMessage?.errorEntity)?.let {
                            lifecycleScope.launch {
                                viewModel.intentChannel.send(ReportsIntent.UserMessageShown)
                            }
                        }
                        Log.i(
                            ContentValues.TAG,
                            "observeUiState: ${it.message}"
                        )
                        observeVitalResponse(it.data)
                    }
            }
        }
    }
    @SuppressLint("HardwareIds")
    private fun getAllData() {
        lifecycleScope.launch {
            viewModel.intentChannel.send(ReportsIntent.Vital("10/01/2023","12/15/2023"))

        }
    }
    private fun observeVitalResponse(data: VitalSignsData?) {
        data?.let {
            if (!it.data?.Vitals.isNullOrEmpty()) {
                adapter.submitList(data.data?.Vitals)

                    view?.let { it1 ->
                        Snackbar.make(it1, "data success", Snackbar.LENGTH_LONG)
                            .show()
                    }
//                setFragmentResult(
//                    REGISTER_TOKEN_REQUEST, bundleOf(
//                        REGISTER_TOKEN_SELECTED to 0
//                    )
//                )
//                navController.popBackStack()
            } else {

                    Toast.makeText(requireContext(),"failed", Toast.LENGTH_SHORT).show()
            }
        }
    }
    private fun setupRecyclerView() {
        adapter = ReportsAdapter {
            // Handle item click
        }
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = this@ReportsFragment.adapter
        }
    }
}
