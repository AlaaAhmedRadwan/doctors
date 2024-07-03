package com.codesroots.doctors.ui.myaccount.auth.otp

import android.content.ContentValues
import android.os.Bundle
import android.os.CountDownTimer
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
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.response.forgotpassword.ForgotPasswordResponse
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.OtpFragmentBinding
import com.codesroots.doctors.ui.myaccount.auth.login.LoginIntent
import com.codesroots.doctors.ui.myaccount.auth.login.LoginViewModel
import com.codesroots.doctors.ui.myaccount.auth.signup.SignUpFieldsObservable
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch


/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class OTPFragment : BaseFragment(false) {

    private var _binding: OtpFragmentBinding? = null
    private val viewModel: LoginViewModel by viewModels()
    var code: String? = null
    private var countDownTimer: CountDownTimer? = null

    private val binding get() = _binding!!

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

        observeUiState()

        binding.verificationBtn.setOnClickListener {
            if (code != null) {
                if (code == binding.pinview.text.toString()) {

                    findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
                }else
                {
                    Toast.makeText(requireContext(), "otp is incorrect", Toast.LENGTH_SHORT)
                        .show()
                }
            } else {
                Toast.makeText(requireContext(), "please send your email", Toast.LENGTH_SHORT)
                    .show()

            }

        }
        binding.sendCode.setOnClickListener {
            if (!binding.editTextEmail.text.isNullOrEmpty()) {
                forgotPassword()

            } else {
                Toast.makeText(requireContext(), "please send your email", Toast.LENGTH_SHORT)
                    .show()

            }
        }
        binding.resendOtp.setOnClickListener {
            forgotPassword()
        }
        return binding.root

    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState
                    .collect {
                        onLoading(it.isLoading)
                        onFullScreenLoading(it.isLoadingFullScreen)
                        onMessageError(it.user?.message)
                        handleError(it.userMessage?.errorEntity)?.let {
                            lifecycleScope.launch {
                                viewModel.intentChannel.send(LoginIntent.UserMessageShown)
                            }
                        }
                        Log.i(
                            ContentValues.TAG,
                            "observeUiState: ${it.user?.message}"
                        )
                        observeResponse(it.forgotPasswordResponse)
                    }
            }
        }
    }

    private fun observeResponse(data: ForgotPasswordResponse?) {
        data?.let {
            if (it != null) {
                Toast.makeText(requireContext(), it.message, Toast.LENGTH_SHORT).show()
                code = it.message
            } else {
                if (it.message != null)
                    Toast.makeText(requireContext(), it.message, Toast.LENGTH_SHORT).show()
            }

        }
    }

    private fun forgotPassword() {
        lifecycleScope.launch {
            viewModel.intentChannel.send(
                LoginIntent.ForgotPassword(
                    binding.editTextEmail.text.toString(),
                )
            )

        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.apply {
            signupFieldsObservable = SignUpFieldsObservable()
        }


    }


    override fun onDestroyView() {
        super.onDestroyView()
        countDownTimer?.cancel()

        _binding = null
    }
}