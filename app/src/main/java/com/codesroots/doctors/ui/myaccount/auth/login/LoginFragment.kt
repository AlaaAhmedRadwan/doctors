package com.codesroots.doctors.ui.myaccount.auth.login

import android.content.ContentValues
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.doctor.util.Constants.RC_SIGN_IN
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.LoginFragmentBinding
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.auth.api.signin.GoogleSignInStatusCodes
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.tasks.Task
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class LoginFragment : BaseFragment(false) {

    private var _binding: LoginFragmentBinding? = null
    private val viewModel: LoginViewModel by viewModels()
    private lateinit var googleSignInClient: GoogleSignInClient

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

            loginWithGoogleLinearLayout.setOnClickListener {
                signInWithGoogle()
            }
        }

        configureGoogleSignIn()
        observeUiState()

        return binding.root
    }

    private fun configureGoogleSignIn() {
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestEmail()
            .requestIdToken(getString(R.string.server_client_id))
            .build()

        googleSignInClient = GoogleSignIn.getClient(requireActivity(), gso)
    }

    private fun signInWithGoogle() {
        val signInIntent = googleSignInClient.signInIntent
        startActivityForResult(signInIntent, RC_SIGN_IN)
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { uiState ->
                    onLoading(uiState.isLoading)
                    onFullScreenLoading(uiState.isLoadingFullScreen)
                    onMessageError(uiState.user?.message)
                    handleError(uiState.userMessage?.errorEntity)?.let {
                        lifecycleScope.launch {
                            viewModel.intentChannel.send(LoginIntent.UserMessageShown)
                        }
                    }
                    Log.i(
                        ContentValues.TAG,
                        "observeUiState: ${uiState.user?.message}"
                    )
                    observeLoginResponse(uiState.user)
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

                it.message?.let { message ->
                    view?.let { view ->
                        Snackbar.make(view, message.toString(), Snackbar.LENGTH_LONG).show()
                    }
                }

                findNavController().navigate(R.id.action_Login_to_Home)
            } else {
                it.message?.let { message ->
                    Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.loginBtn.setOnClickListener {
            login()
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

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == RC_SIGN_IN) {
            val task = GoogleSignIn.getSignedInAccountFromIntent(data)
            handleSignInResult(task)
        }
    }

    private fun handleSignInResult(completedTask: Task<GoogleSignInAccount>) {
        try {
            val account = completedTask.getResult(ApiException::class.java)
            account?.let {
                val firstName = it.givenName ?: ""
                val lastName = it.familyName ?: ""
                val email = it.email ?: ""
                val googleId = it.id ?: ""
                val idToken = it.idToken
                Log.i(
                    ContentValues.TAG,
                    "observeUiStateaccount: ${account}"
                )
                // You can use the idToken to verify the user's identity on your backend server
                // For demonstration purposes, we'll directly send data to the backend
                lifecycleScope.launch {
                    signUpWithGoogle(firstName, lastName, googleId, email)
                }
            }
        } catch (e: ApiException) {
            val errorMessage = when (e.statusCode) {
                GoogleSignInStatusCodes.SIGN_IN_CANCELLED -> "Sign-in was cancelled."
                GoogleSignInStatusCodes.SIGN_IN_FAILED -> "Sign-in failed. Try again."
                GoogleSignInStatusCodes.NETWORK_ERROR -> "Network error. Check your connection."
                else -> "An error occurred: ${e.statusCode}"
            }
            Toast.makeText(requireContext(), errorMessage, Toast.LENGTH_SHORT).show()
        }
    }

    private suspend fun signUpWithGoogle(
        firstName: String,
        lastName: String,
        googleId: String,
        email: String
    ) {
        // Implement your backend logic for Google sign-up here
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
