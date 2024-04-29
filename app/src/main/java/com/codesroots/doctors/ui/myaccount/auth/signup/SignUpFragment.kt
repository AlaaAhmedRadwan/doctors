package com.codesroots.doctors.ui.myaccount.auth.signup

import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.UnderlineSpan
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.codesroots.doctor.ui.myaccount.auth.signup.SignUpIntent
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.LoginFragmentBinding
import com.codesroots.doctors.databinding.SignUpFragmentBinding
import com.codesroots.doctors.ui.myaccount.auth.signup.SignUpFieldsObservable
import kotlinx.coroutines.launch

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class SignUpFragment : Fragment() {

    private var _binding: SignUpFragmentBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = SignUpFragmentBinding.inflate(inflater, container, false)

        binding.apply {
       //     loginFieldsObservable = LoginFieldsObservable()
        }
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
        binding.apply {
            signupFieldsObservable = SignUpFieldsObservable()
        }

        binding.loginBtn.setOnClickListener {
            findNavController().navigate(R.id.action_SignUpFragmentToOTPFragment)
     //       signUp()
        }
    }
    private fun signUp() {
        binding.signupFieldsObservable?.apply {
            lifecycleScope.launch {
//                viewModel.intentChannel.send(
                    SignUpIntent.SignUp(
                        firstName = getFirstName()?.trim() ?: "",
                        lastName = getLastName()?.trim() ?: "",
                        mobileNumber =   getMobileNumber()?.trim()?:"",
                        email = getEmail()?.trim() ?: "",
                        password = getPassword()?.trim() ?: "",
                        username = getUserName()?.trim() ?: "",
                        id = getID()?.trim() ?: "",
                        invitationCode = getInvitationCode()?.trim() ?: "",
                    )
               // )
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}