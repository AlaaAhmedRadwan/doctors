package com.codesroots.doctors.ui.home

import android.os.Bundle
import android.os.CountDownTimer
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.HomeFragmentBinding
import com.codesroots.doctors.databinding.OtpFragmentBinding
import com.codesroots.doctors.databinding.ProfileFragmentBinding
import com.codesroots.doctors.ui.myaccount.auth.signup.SignUpFieldsObservable


/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class HomeFragment : BaseFragment(true) {

    private var _binding: HomeFragmentBinding? = null


    private val binding get() = _binding!!

    private lateinit var navController: NavController

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = HomeFragmentBinding.inflate(inflater, container, false)

        binding.apply {
            //     loginFieldsObservable = LoginFieldsObservable()
        }

        binding.notifications.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_notifications)
        }
        binding.cardViewVitals.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_vitals)
        }
        binding.cardViewMedications.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_medication)
        }
        binding.cardViewImages.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_images)
        }

        binding.cardViewImages.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_images)
        }

        binding.cardViewAppointments.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_appointments)
        }

        binding.cardViewLabs.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_labs)
        }
        binding.cardViewReports.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_reports)
        }
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

    }


    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }
}