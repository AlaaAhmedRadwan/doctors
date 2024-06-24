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
import com.codesroots.doctors.ui.myaccount.auth.login.LoginIntent
import com.codesroots.doctors.ui.myaccount.auth.signup.SignUpDataBindingValidation.passwordValidator
import kotlinx.coroutines.launch

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */

class SignUpFragment : BaseFragment(false) {
    private var _binding: SignUpFragmentBinding? = null

    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = SignUpFragmentBinding.inflate(inflater, container, false)
        binding.apply {
            signupFieldsObservable = SignUpFieldsObservable()
            activeColor = "#00909A"
            inactiveColor = "#DEF5F4"
        }

        val textViewTerms = binding.textViewTerms
        val spannableString = SpannableString(requireContext().getString(R.string.terms))
        spannableString.setSpan(UnderlineSpan(), 0, spannableString.length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        textViewTerms.text = spannableString

        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.ivBack.setOnClickListener {
            findNavController().navigateUp()
        }
        binding.notHaveAcc.setOnClickListener {
            findNavController().navigateUp()

        }
        binding.nextBtn.setOnClickListener {
            if (binding.checkBoxAgree.isChecked){
                signUp()
            }else{

                Toast.makeText(
                    requireContext(),
                    requireContext().getText(R.string.check),
                    Toast.LENGTH_SHORT
                ).show()
            }


        }
    }


    private fun signUp() {
        // Get all the required data
        binding.signupFieldsObservable?.apply {
            val action = SignUpFragmentDirections.actionSignUpFragmentToNextFragment(
                firstName = getFirstName()?.trim() ?: "",
                lastName = getLastName()?.trim() ?: "",
                username = getUserName()?.trim() ?: "",
                mobile =  getMobileNumber()?.trim() ?: "",
                userGroup = "653279ad4d239a1c71f88baf",
                email = getEmail()?.trim() ?: "",
            )
            findNavController().navigate(action)
        }
        // Navigate to the next fragment and pass the data
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}