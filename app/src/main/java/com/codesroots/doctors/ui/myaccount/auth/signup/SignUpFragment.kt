package com.codesroots.doctors.ui.myaccount.auth.signup

import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.SignUpFragmentBinding

class SignUpFragment : BaseFragment(false) {
    private var _binding: SignUpFragmentBinding? = null
    private val binding get() = _binding!!

    // Get a reference to the ViewModel scoped to this fragment
    private val viewModel: SignUpViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = SignUpFragmentBinding.inflate(inflater, container, false)
        binding.apply {
            signupFieldsObservable = viewModel.signUpFields
            activeColor = "#00909A"
            inactiveColor = "#DEF5F4"
        }

        val textViewTerms = binding.textViewTerms
        val spannableString = SpannableString(requireContext().getString(R.string.terms))
        spannableString.setSpan(
            UnderlineSpan(),
            0,
            spannableString.length,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        textViewTerms.text = spannableString

        // Initialize CountryCodePicker
        val ccp = binding.countryCodePicker
        ccp.setOnCountryChangeListener {
            val countryCode = ccp.selectedCountryCodeWithPlus
            // You can update your observable or handle the selected country code here
            binding.signupFieldsObservable?.countryCode = countryCode
        }

        binding.textViewTerms.setOnClickListener {

            val action = SignUpFragmentDirections.actionLoginToWebViewFragment(
                url = ""
            )
            findNavController().navigate(action)
        }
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
            if (binding.checkBoxAgree.isChecked) {
                signUp()
            } else {
                Toast.makeText(
                    requireContext(),
                    requireContext().getText(R.string.check),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }



    private fun signUp() {
        if (SignUpValidator.validateAndNavigate(binding, { findNavController() })) {
            // Navigation handled within the validator if validation passes
        } else {
            // Handle validation failure if needed
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
