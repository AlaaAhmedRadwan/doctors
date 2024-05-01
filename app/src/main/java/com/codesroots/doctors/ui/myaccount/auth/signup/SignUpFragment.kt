package com.codesroots.doctors.ui.myaccount.auth.signup

import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.codesroots.core.local.SharedPrefEncryptionUtil.Companion.PREF_TRANSLATION
import com.codesroots.core.models.SignupValidationError
import com.codesroots.core.utils.Constants.TAG
import com.codesroots.data.models.get_translation.GetTranslationResponse
import com.codesroots.data.models.response.auth.signup.SignupResponse
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.SignUpFragmentBinding
import kotlinx.coroutines.launch

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */

class SignUpFragment : BaseFragment(false) {
    private var _binding: SignUpFragmentBinding? = null
    private val viewModel: SignUpViewModel by viewModels()
    private lateinit var signupFieldsObservable: SignUpFieldsObservable

    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = SignUpFragmentBinding.inflate(inflater, container, false)


        binding.apply {
            signupFieldsObservable = SignUpFieldsObservable()
        }
        observeUiState()
        val textViewTerms = binding.textViewTerms
        val spannableString = SpannableString("terms of use")
        spannableString.setSpan(UnderlineSpan(), 0, spannableString.length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        textViewTerms.text = spannableString
        textViewTerms.setOnClickListener {
            // Handle click event for terms of use
        }
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        binding.nextBtn.setOnClickListener {
            signUp()
           findNavController().navigate(R.id.action_SignUpFragmentToNextFragment)
        }
    }
    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState
                    .collect {
                        onLoading(it.isLoading)
                        onFullScreenLoading(it.isLoadingFullScreen)
                        onMessageError(it.userMessage?.message)
                        handleError(it.userMessage?.errorEntity)?.let {
                            lifecycleScope.launch {
                                viewModel.intentChannel.send(SignUpIntent.UserMessageShown)
                            }
                        }
                        observeSignUpResult(it.signupResult)
                        observeSignupResponseError(it.userMessage?.errorEntity?.errorResponse?.validationError)
                        Log.i(TAG, "observeUiState: ${it.userMessage}")
                    }
            }
        }
    }
    private fun observeSignupResponseError(response: SignupValidationError?) {
        response?.let {
            signupFieldsObservable.setUserNameError(null)
            signupFieldsObservable.setEmailError(null)

            signupFieldsObservable.setUserNameError(response.username?.firstOrNull()?.message)
            signupFieldsObservable.setEmailError(response.email?.firstOrNull()?.message)
        }
    }
    private fun observeSignUpResult(signupResult: SignupResponse?) {
        signupResult?.let {
            if (it.data!=null) {
                findNavController().popBackStack()
                Toast.makeText(
                    requireContext(),
                    prefUtil.getModelData(PREF_TRANSLATION, GetTranslationResponse::class.java)?.header?.auth_modal_sign_up_success_message,
                    Toast.LENGTH_SHORT
                ).show()
            } else
                onMessageError(prefUtil.getModelData(PREF_TRANSLATION, GetTranslationResponse::class.java)?.header?.auth_modal_sign_up_failed_message)
        }
    }
    private fun signUp() {
        binding.signupFieldsObservable?.apply {
            lifecycleScope.launch {
            //   viewModel.intentChannel.send(
                SignUpIntent.SignUp(
                    first_name = getFirstName()?.trim() ?: "",
                    last_name = getLastName()?.trim() ?: "",
                    username = getLastName()?.trim() ?: "",
                    mobile =   getMobileNumber()?.trim()?:"",
                    email = getEmail()?.trim() ?: "",
                    userGroup = "653279ad4d239a1c71f88baf",
                    nationalId = getNationalID()?.trim() ?: "",
                    password = getPassword()?.trim() ?: "",
                )
          //     )
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}