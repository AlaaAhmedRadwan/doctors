package com.codesroots.doctors.ui.doctordetailsfragment

import SpecialitiesAdapter
import android.annotation.SuppressLint
import android.content.ContentValues
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.codesroots.data.models.request.doctordetails.DoctorDetailsRequest
import com.codesroots.data.models.response.doctordetails.DoctorDetailsData
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.FragmentDoctorDetailsBinding
import com.codesroots.doctors.ui.vitalsignfragment.VitalsSignsAdapter
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.MapView
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import kotlinx.coroutines.launch

class DoctorDetailsFragment : BaseFragment(true), OnMapReadyCallback {

    private var _binding: FragmentDoctorDetailsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DoctorsDetailsViewModel by viewModels()
    private lateinit var adapter: SpecialitiesAdapter
    private lateinit var mapView: MapView
    private lateinit var googleMap: GoogleMap


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDoctorDetailsBinding.inflate(inflater, container, false)

        // Retrieve the argument
        binding.viewModel = viewModel
        binding.handler = DoctorDetailsHandler()
        binding.lifecycleOwner = viewLifecycleOwner

        // Initialize MapView
        mapView = binding.mapView
        mapView.onCreate(savedInstanceState)
        mapView.getMapAsync(this)

        // Retrieve the argument
        val args = DoctorDetailsFragmentArgs.fromBundle(requireArguments())
        val doctorDetailsRequestJson = args.doctorDetailsRequestJson
        binding.visitTimesRecyclerView.adapter = VisitTimesAdapter()

        // Deserialize the JSON string
        var doctorDetailsRequest = Gson().fromJson(doctorDetailsRequestJson, DoctorDetailsRequest::class.java)
        lifecycleScope.launch {
            viewModel.intentChannel.send(DoctorDetailsIntent.DoctorDetails(doctorDetailsRequest))

        }

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.handler = DoctorDetailsHandler()

        observeUiState()
        getAllData()
        setupRecyclerView()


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
    @SuppressLint("HardwareIds")
    private fun getAllData() {

    }
    private fun observeDataResponse(data: DoctorDetailsData?) {
        data?.let {
            data.let {
                if (!it.data.isNullOrEmpty()) {
                    binding.data = data.data!![0]
                    adapter.submitList(data.data)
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
     private fun setupRecyclerView(){
         adapter = SpecialitiesAdapter {
             // Handle item click
         }
         binding.specialitiesRecyclerView.layoutManager =
             LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
         binding.specialitiesRecyclerView.adapter = adapter
     }
    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        // Add marker and move camera (example)
        val doctorLocation = LatLng(37.7749, -122.4194) // Replace with actual location
        googleMap.addMarker(MarkerOptions().position(doctorLocation).title("Doctor's Location"))
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(doctorLocation, 15f))
    }

    override fun onResume() {
        super.onResume()
        mapView.onResume()
    }

    override fun onPause() {
        super.onPause()
        mapView.onPause()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
