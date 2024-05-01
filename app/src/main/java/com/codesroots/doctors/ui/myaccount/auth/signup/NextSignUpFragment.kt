package com.codesroots.doctors.ui.myaccount.auth.signup

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import com.codesroots.doctors.databinding.NextSignUpFragmentBinding
import kotlinx.coroutines.launch

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class NextSignUpFragment : Fragment() {

    private var _binding: NextSignUpFragmentBinding? = null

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
     //       findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
            completeSignUp()
        }
    }
    private fun completeSignUp() {
        binding.signupFieldsObservable?.apply {
            lifecycleScope.launch {
//                viewModel.intentChannel.send(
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
               // )
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}