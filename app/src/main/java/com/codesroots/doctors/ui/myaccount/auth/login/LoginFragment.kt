package com.codesroots.doctors.ui.myaccount.auth.login

import android.content.ContentValues.TAG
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
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.LoginFragmentBinding
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint

import kotlinx.coroutines.launch

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */


class LoginFragment : BaseFragment(false) {

    private var _binding: LoginFragmentBinding? = null
    private val viewModel: LoginViewModel by viewModels()

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = LoginFragmentBinding.inflate(inflater, container, false)

        binding.apply {
            loginFieldsObservable = LoginFieldsObservable()
            activeColor = "#FFFFFF"
            inactiveColor = "#FFFFFF"

            tvForgotPW.setOnClickListener {
                findNavController().navigate(R.id.action_LoginToOTPFragment)
            }
        }

        observeUiState()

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
                            TAG,
                            "observeUiState: ${it.user?.message}"
                        )
                        observeLoginResponse(it.user)
                    }
            }
        }
    }

    private fun observeLoginResponse(user: LoginResponse?) {
        user?.let {
            if (!it.data?.token.isNullOrEmpty()) {
                if (binding.checkBox.isChecked) {
                    prefUtil.setToken(it.data?.token!!)
                } else {
                    prefUtil.setToken("")
                }

                if (it.message != null)
                    view?.let { it1 ->
                        Snackbar.make(it1, it.message.toString(), Snackbar.LENGTH_LONG)
                            .show()
                    }
                findNavController().navigate(R.id.action_Login_to_Home)

//                setFragmentResult(
//                    REGISTER_TOKEN_REQUEST, bundleOf(
//                        REGISTER_TOKEN_SELECTED to 0
//                    )
//                )
//                navController.popBackStack()
            } else {
                if (it.message != null)
                    Toast.makeText(requireContext(), it.message, Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.loginBtn.setOnClickListener {
            login()
            //  observeUiState()
        }

        binding.signUp.setOnClickListener {
            findNavController().navigate(R.id.action_Login_to_SignUp)
        }
    }

    private fun login() {
        binding.loginFieldsObservable?.apply {
            lifecycleScope.launch {
                viewModel.intentChannel.send(
                    LoginIntent.Login(
                        getUsername()?.trim() ?: "",
                        getPassword()?.trim() ?: ""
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