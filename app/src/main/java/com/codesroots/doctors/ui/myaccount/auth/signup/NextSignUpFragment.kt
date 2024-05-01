package com.codesroots.doctors.ui.myaccount.auth.signup

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.codesroots.core.local.SharedPrefEncryptionUtil
import com.codesroots.data.models.get_translation.GetTranslationResponse
import com.codesroots.data.models.response.auth.signup.SignupResponse
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.NextSignUpFragmentBinding
import kotlinx.coroutines.launch

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class NextSignUpFragment :BaseFragment(false){

    private var _binding: NextSignUpFragmentBinding? = null
    private val viewModel: SignUpViewModel by viewModels()

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = NextSignUpFragmentBinding.inflate(inflater, container, false)

        binding.apply {
            signupFieldsObservable = SignUpFieldsObservable()
        }

        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.apply {
            signupFieldsObservable = SignUpFieldsObservable()
        }

        binding.loginBtn.setOnClickListener {
            findNavController().navigate(R.id.action_SignUpFragmentToOTPFragment)
           completeSignUp()
        }
    }
    private fun completeSignUp() {
        binding.signupFieldsObservable?.apply {
            lifecycleScope.launch {
              viewModel.intentChannel.send(
                    SignUpIntent.SignUp(
                        first_name = getFirstName()?.trim() ?: "",
                        last_name = getLastName()?.trim() ?: "",
                        username = getLastName()?.trim() ?: "",
                        mobile =   getMobileNumber()?.trim()?:"",
                        email = getEmail()?.trim() ?: "",
                        userGroup = getEmail()?.trim() ?: "",
                        nationalId = getEmail()?.trim() ?: "",
                        password = getPassword()?.trim() ?: "",
                    )
             )
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}