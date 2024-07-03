package com.codesroots.doctors.ui.myaccount.auth.addpatient

import android.os.Bundle
import android.os.CountDownTimer
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.AddPatientFragmentBinding
import com.codesroots.doctors.databinding.OtpFragmentBinding
import com.codesroots.doctors.ui.myaccount.auth.signup.SignUpFieldsObservable
import com.codesroots.doctors.ui.myaccount.auth.signup.SignUpFragmentDirections


/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class AddPatientFragment : Fragment() {

    private var _binding: AddPatientFragmentBinding? = null

    private var countDownTimer: CountDownTimer? = null

    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = AddPatientFragmentBinding.inflate(inflater, container, false)
        val countdownDurationInMillis: Long = 60000 // Change this according to your requirement

        binding.apply {
            patientFieldsObservable = AddPatientFieldsObservable()
        }



        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        binding.save.setOnClickListener {
        }
    }
    private fun addPatient() {
        // Get all the required data
        binding.patientFieldsObservable?.apply {

        }
        // Navigate to the next fragment and pass the data
    }

    override fun onDestroyView() {
        super.onDestroyView()
        countDownTimer?.cancel()

        _binding = null
    }
}