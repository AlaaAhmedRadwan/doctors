package com.codesroots.doctors.ui.myaccount.auth.signup

import android.os.Bundle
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
import com.codesroots.core.local.SharedPrefEncryptionUtil
import com.codesroots.core.models.SignupValidationError
import com.codesroots.core.utils.Constants
import com.codesroots.data.models.get_translation.GetTranslationResponse
import com.codesroots.data.models.response.auth.signup.SignupResponse
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.NextSignUpFragmentBinding
import com.codesroots.doctors.ui.myaccount.auth.otp.PopupFragment
import kotlinx.coroutines.launch

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class NextSignUpFragment : BaseFragment(false) , PopupFragment.PopupListener{
    private var _binding: NextSignUpFragmentBinding? = null
    private val viewModel: SignUpViewModel by viewModels()
    private lateinit var signupFieldsObservable: SignUpFieldsObservable
    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    var firstName: String? = null
    var lastName: String? = null
    var username: String? = null
    var mobile: String? = null
    var email: String? = null

    val signUpFields = SignUpFieldsObservable()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = NextSignUpFragmentBinding.inflate(inflater, container, false)
        firstName = arguments?.getString("firstName")
        lastName = arguments?.getString("lastName")
        username = arguments?.getString("username")
        mobile = arguments?.getString("mobile")
        email = arguments?.getString("email")



        binding.apply {
            signupFieldsObservable = SignUpFieldsObservable()
        }
        binding.ivBack.setOnClickListener {
            findNavController().navigateUp()
        }
        observeUiState()

        binding.signUpFragment = this
        return binding.root

    }
    override fun onAddPatientClicked() {
        findNavController().navigate(R.id.action_NextSignUpFragment_to_AddPatientFragment)
    }
    fun onCompleteClick() {
        if (signUpFields.validateFields()) {
            // Proceed with signup
            Log.d("SignUp", "Signup successful!")
            completeSignUp()
        } else {
            Log.d("SignUp", "Please fix errors")
        }
    }
    override fun onUserIdReceived(userId: String) {
        TODO("Not yet implemented")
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
                        Log.i(Constants.TAG, "observeUiState: ${it.userMessage}")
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


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.apply {
            signupFieldsObservable = SignUpFieldsObservable()
        }

        binding.completeBtn.setOnClickListener {
            onCompleteClick()        }


    }

    private fun observeSignUpResult(signupResult: SignupResponse?) {
        signupResult?.let {
            try {
                if (it.status == 200) {
                    val popupFragment = PopupFragment.newInstance(it.data.user.id)
                    popupFragment.show(childFragmentManager, "PopupFragment")
                    Log.i(Constants.TAG, "observeUiStateId: ${it.data.user.id}")
                   prefUtil.setUserID(it.data.user.id)
                    Toast.makeText(
                        requireContext(),
                        it.message,
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    onMessageError(it.message)
                }
            } catch (e: Exception) {
                // Handle exceptions if necessary
            }
        }
    }


    private fun completeSignUp() {
            lifecycleScope.launch {
                viewModel.intentChannel.send(
                    SignUpIntent.SignUp(
                        first_name = firstName?.trim() ?: "",
                        last_name = lastName?.trim() ?: "",
                        username = username?.trim() ?: "",
                        mobile = mobile?.trim() ?: "",
                        email = email?.trim() ?: "",
                        userGroup = "653279ad4d239a1c71f88baf",
                        nationalId = binding.nationalIdET.text.toString()?.trim() ?: "",
                        password = binding.passwordEditText.text.toString()?.trim() ?: "",

                    )
                )

        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}