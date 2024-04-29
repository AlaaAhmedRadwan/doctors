package com.codesroots.doctors.ui.myaccount.auth.otp

import android.os.Bundle
import android.os.CountDownTimer
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.OtpFragmentBinding
import com.codesroots.doctors.ui.myaccount.auth.signup.SignUpFieldsObservable


/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class OTPFragment : Fragment() {

    private var _binding: OtpFragmentBinding? = null

    private var countDownTimer: CountDownTimer? = null

    private val binding get() = _binding!!
    private lateinit var navController: NavController

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = OtpFragmentBinding.inflate(inflater, container, false)
        val countdownDurationInMillis: Long = 60000 // Change this according to your requirement

        binding.apply {
            //     loginFieldsObservable = LoginFieldsObservable()
        }

        // Create and start the countdown timer
        countDownTimer = object : CountDownTimer(countdownDurationInMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                // Update the countdown textview with the remaining time
                val secondsRemaining = (millisUntilFinished / 1000).toInt()
                binding.timerCounter.text = secondsRemaining.toString()
            }

            override fun onFinish() {
                // Countdown timer finished, perform any action needed
                binding.timerCounter.text = "Countdown Finished"
                // You can add any further action here, such as triggering an event or showing a message
            }
        }.start() // Start the countdown timer


        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.apply {
            signupFieldsObservable = SignUpFieldsObservable()
        }
        binding.verificationBtn.setOnClickListener {
            val popupFragment = PopupFragment()
            popupFragment.show(requireFragmentManager(), "PopupFragment")

        }
        binding.resendOtp.setOnClickListener {

            findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)

        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        countDownTimer?.cancel()

        _binding = null
    }
}