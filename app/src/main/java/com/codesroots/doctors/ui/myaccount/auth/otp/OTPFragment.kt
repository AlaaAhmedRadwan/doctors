package com.codesroots.doctors.ui.myaccount.auth.otp

import android.content.ContentValues
import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.response.auth.resetpassword.ResetPasswordResponse
import com.codesroots.data.models.response.forgotpassword.ForgotPasswordResponse
import com.codesroots.doctor.util.Constants
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.OtpFragmentBinding
import com.codesroots.doctors.ui.myaccount.auth.login.LoginIntent
import com.codesroots.doctors.ui.myaccount.auth.login.LoginViewModel
import com.codesroots.doctors.ui.myaccount.auth.login.uistate.LoginUiState
import com.codesroots.doctors.ui.myaccount.auth.signup.SignUpFieldsObservable
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch


/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class OTPFragment : BaseFragment(false) {

    private var _binding: OtpFragmentBinding? = null
    private val viewModel: LoginViewModel by viewModels()
    private var countDownTimer: CountDownTimer? = null
    private var isTimerStarted = false
    private val countdownDurationInMillis: Long = 60000 // Change this according to your requirement

    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        _binding = OtpFragmentBinding.inflate(inflater, container, false)

        setupUI()
        observeUiState()

        return binding.root
    }

    private fun setupUI() {
        binding.apply {
            verificationBtn.setOnClickListener {
                if (!editTextEmail.text.isNullOrEmpty()) {
                    if (password.text.isNullOrBlank()) {
                        binding.inputLayoutPassword.error = "Password is required"
                        binding.inputLayoutPassword.requestFocus()

                    } else if (password.text!!.length < Constants.MIN_PASSWORD_LENGTH) {
                        binding.inputLayoutPassword.error = "Password must be at least ${Constants.MIN_PASSWORD_LENGTH} characters"
                        binding.inputLayoutPassword.requestFocus()

                    } else {
                        binding.inputLayoutPassword.error = null
                        resetPassword()
                    }

                } else {
                    Toast.makeText(
                        requireContext(), "Please enter your email and password", Toast.LENGTH_SHORT
                    )

                }
            }
            ivBack.setOnClickListener { findNavController().popBackStack() }
            sendCode.setOnClickListener {
                if (!editTextEmail.text.isNullOrEmpty()) {
                    forgotPassword()
                } else {
                    Toast.makeText(requireContext(), "Please enter your email", Toast.LENGTH_SHORT)
                        .show()
                }
            }
            resendOtp.setOnClickListener {
                forgotPassword()
                pinview.text?.clear()
            }
        }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { uiState ->
                    when {
                        uiState.isLoadingFullScreen -> {
                            // Show loading state
                            onLoading(true)
                            onFullScreenLoading(true)
                        }

                        uiState.forgotPasswordResponse != null -> {
                            // Handle forgot password success
                            onFullScreenLoading(false)
                            handleForgotPasswordSuccess(uiState.forgotPasswordResponse)
                            binding.sendCode.isEnabled = false
                        }

                        uiState.resetPasswordResponse != null -> {
                            // Handle reset password success
                            onFullScreenLoading(false)
                            handleResetPasswordSuccess(uiState.resetPasswordResponse)
                            Log.i(
                                ContentValues.TAG,
                                "handleResetPasswordSuccess: ${uiState.resetPasswordResponse}"
                            )
                        }

                        uiState.userMessage != null -> {
                            // Handle error state
                            onFullScreenLoading(false)
                            if (!uiState.userMessage.errorEntity?.errorResponse?.message.isNullOrEmpty()) {
                                Toast.makeText(
                                    requireContext(),
                                    uiState.userMessage.errorEntity?.errorResponse?.message,
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    }
                }
            }
        }
    }

    private fun handleForgotPasswordSuccess(response: ForgotPasswordResponse) {
        binding.timerLayout.isVisible = true
        binding.inputLayoutPassword.isVisible = true
        binding.verificationBtn.isEnabled = true
        binding.resendOtp.isEnabled = false

        if (!isTimerStarted) {
            startCountdownTimer()
            isTimerStarted = true
        }

        Toast.makeText(requireContext(), response.message, Toast.LENGTH_SHORT).show()
    }

    private fun handleResetPasswordSuccess(response: String) {
        // Handle reset password success, navigate to next screen or show a success message
        findNavController().navigate(R.id.action_to_login)
        Log.i(
            ContentValues.TAG, "handleResetPasswordSuccess: ${response}"
        )
        Toast.makeText(requireContext(), response, Toast.LENGTH_SHORT).show()
    }

    private fun startCountdownTimer() {
        countDownTimer = object : CountDownTimer(countdownDurationInMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val secondsRemaining = (millisUntilFinished / 1000).toInt()
                binding.timerCounter.text = secondsRemaining.toString()
            }

            override fun onFinish() {
                binding.timerCounter.text = "Countdown Finished"
                binding.resendOtp.isEnabled = true
                binding.verificationBtn.isEnabled = false
                binding.sendCode.isEnabled = true
                isTimerStarted = false
            }
        }.start()
    }

    private fun forgotPassword() {
        lifecycleScope.launch {
            viewModel.intentChannel.send(LoginIntent.ForgotPassword(binding.editTextEmail.text.toString()))
        }
    }

    private fun resetPassword() {
        if (binding.editTextEmail.text.isNullOrBlank()) {
            binding.textInputLayoutEmail.error = "Username is required"
            binding.textInputLayoutEmail.requestFocus()
            return
        } else {
            binding.textInputLayoutEmail.error = null
        }
        lifecycleScope.launch {
            viewModel.intentChannel.send(
                LoginIntent.ResetPassword(
                    binding.pinview.text.toString(),
                    binding.editTextEmail.text.toString(),
                    binding.password.text.toString()
                )
            )
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.signupFieldsObservable = SignUpFieldsObservable()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        countDownTimer?.cancel()
        _binding = null
    }
}

