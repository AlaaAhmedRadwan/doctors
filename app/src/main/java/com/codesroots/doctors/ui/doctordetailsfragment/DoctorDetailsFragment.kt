package com.codesroots.doctors.ui.doctordetailsfragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.FragmentDoctorDetailsBinding
import com.codesroots.doctors.ui.doctordetails.SpecialitiesAdapter

class DoctorDetailsFragment : BaseFragment(true) {

    private var _binding: FragmentDoctorDetailsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDoctorDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Sample data for specialities
        val specialities = listOf("Cardiology", "Neurology", "Orthopedics", "Pediatrics")

        val adapter = SpecialitiesAdapter(specialities) { speciality ->
            // Handle item click
        }

        binding.specialitiesRecyclerView.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.specialitiesRecyclerView.adapter = adapter

        // Set up other UI elements, data binding, etc.
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
