package com.codesroots.doctors.ui.labsfragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.FragmentAboutAppBinding
import com.codesroots.doctors.databinding.HomeFragmentBinding
import com.codesroots.doctors.databinding.LabsFragmentBinding
import com.codesroots.doctors.databinding.NotificationsFragmentBinding
import com.codesroots.doctors.util.autoCleared

class LabsFragment : BaseFragment(true) {
    private var binding: LabsFragmentBinding by autoCleared()
    private lateinit var labsAdapter: LabsAdapter
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment
        binding = LabsFragmentBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAdapter()
       // observeUiState()

        binding.backIcon.setOnClickListener { findNavController().popBackStack() }
    }

    private fun setupAdapter() {
        labsAdapter = LabsAdapter { }
        binding.recyclerViewFiles.adapter = labsAdapter
    }


}