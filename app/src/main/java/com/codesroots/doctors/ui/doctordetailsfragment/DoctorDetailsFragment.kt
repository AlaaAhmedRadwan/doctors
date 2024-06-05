package com.codesroots.doctors.ui.doctordetailsfragment

import android.content.ContentValues
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.codesroots.data.models.response.doctordetails.DoctorDetailsData
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.FragmentDoctorDetailsBinding
import com.codesroots.doctors.ui.doctordetails.SpecialitiesAdapter
import com.codesroots.doctors.ui.myaccount.auth.login.LoginIntent
import com.codesroots.doctors.ui.myaccount.auth.login.LoginViewModel
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch

class DoctorDetailsFragment : BaseFragment(true) {

    private var _binding: FragmentDoctorDetailsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DoctorsDetailsViewModel by viewModels()


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDoctorDetailsBinding.inflate(inflater, container, false)
        binding.handler = DoctorDetailsHandler()
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Sample data for specialities
        val specialities = listOf("Cardiology", "Neurology", "Orthopedics", "Pediatrics")

        val adapter = SpecialitiesAdapter(specialities) { speciality ->
            // Handle item click
        }
        binding.handler = DoctorDetailsHandler()

        binding.specialitiesRecyclerView.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.specialitiesRecyclerView.adapter = adapter

        // Set up other UI elements, data binding, etc.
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
                                viewModel.intentChannel.send(DoctorDetailsIntent.UserMessageShown)
                            }
                        }
                        Log.i(
                            ContentValues.TAG,
                            "observeUiState: ${it.message}"
                        )
                        observeDataResponse(it.data)
                    }
            }
        }
    }

    private fun observeDataResponse(data: DoctorDetailsData?) {
        data?.let {
            data.let {
                if (it.data.isNullOrEmpty()) {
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

                    Toast.makeText(requireContext(), "failed", Toast.LENGTH_SHORT).show()
                }
            }
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
