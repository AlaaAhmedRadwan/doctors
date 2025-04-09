package com.codesroots.doctors.ui.myaccount.auth.login

import android.Manifest
import android.accounts.Account
import android.accounts.AccountManager
import android.content.ContentValues
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.codesroots.data.models.response.auth.google_login.GoogleLoginResponse
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.doctor.util.Constants.MIN_PASSWORD_LENGTH
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.LoginFragmentBinding
import com.codesroots.doctors.ui.myaccount.auth.login.uistate.LoginUiState
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.auth.api.signin.GoogleSignInStatusCodes
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.tasks.Task
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.messaging.FirebaseMessaging
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.util.concurrent.Executor

@AndroidEntryPoint
class LoginFragment : BaseFragment(false) {


    private var _binding: LoginFragmentBinding? = null
    private val viewModel: LoginViewModel by viewModels()

    private lateinit var googleSignInClient: GoogleSignInClient

    private lateinit var executor: Executor
    private lateinit var biometricPrompt: BiometricPrompt
    private lateinit var promptInfo: BiometricPrompt.PromptInfo
    private var FCM_ID: String? = ""
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = LoginFragmentBinding.inflate(inflater, container, false)
        executor = ContextCompat.getMainExecutor(requireContext())

        setupViews()
        configureGoogleSignIn()
        observeUiState()
        getFcmToken()
        return binding.root
    }

    private fun setupViews() {
        binding.apply {
            loginFieldsObservable = LoginFieldsObservable()
            activeColor = "#FFFFFF"
            inactiveColor = "#FFFFFF"

            tvForgotPW.setOnClickListener {
                findNavController().navigate(R.id.action_LoginToOTPFragment)
            }
            ivBack.setOnClickListener {
                requireActivity().finishAffinity()
            }

            googleBtn.setOnClickListener {
                signInWithGoogle()
            }

            faceIdBtn.setOnClickListener {
                //    setupBiometricPrompt()
            }

            loginBtn.setOnClickListener {
                login()
            }

            signUp.setOnClickListener {
                findNavController().navigate(R.id.action_Login_to_SignUp)
            }
        }
    }

    fun getFcmToken() {
        FirebaseMessaging.getInstance().token
            .addOnCompleteListener { task ->
                if (!task.isSuccessful) {
                    Log.w("FCM", "Fetching FCM token failed", task.exception)
                    return@addOnCompleteListener
                }

                // Get the FCM registration token
                val token = task.result
                Log.d("FCM Token", "Your FCM Token: $token")
                FCM_ID = token
            }
    }

    private fun configureGoogleSignIn() {
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestEmail()
            .requestIdToken(getString(R.string.default_web_client_id))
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
                    handleUiState(uiState)
                }
            }
        }
    }

    private fun handleUiState(uiState: LoginUiState) {
        when {
            uiState.isLoadingFullScreen -> {
                onLoading(true)
                onFullScreenLoading(true)
            }

            uiState.user != null -> {
                onFullScreenLoading(false)
                observeLoginResponse(uiState.user)
            }

            uiState.userMessage?.errorEntity != null -> {
                onFullScreenLoading(false)
                uiState.userMessage.errorEntity.errorResponse?.message?.let { error ->
                    showErrorToast(error)
                }
            }

            uiState.googleLoginData != null -> {
                onFullScreenLoading(false)
                observeGoogleLoginResponse(uiState.googleLoginData)
            }
        }
    }

    private fun observeLoginResponse(user: LoginResponse?) {
        user?.let {
            if (!it.data?.token.isNullOrEmpty()) {
                saveToken(it.data?.token!!)
                prefUtil.setUserID(it.data!!.user!!.id!!)
                navigateToHome()
                showSnackbar(it.message.toString())
            } else {
                showErrorToast(it.message)
            }
        }
    }

    private fun observeGoogleLoginResponse(user: GoogleLoginResponse?) {
        user?.let {
            if (!it.data.token.isNullOrEmpty()) {
                saveToken(it.data.token)
                navigateToHome()
            } else {

                showErrorToast("Error")
            }
        }
    }

    private fun saveToken(token: String) {
        if (binding.checkBox.isChecked) {
            prefUtil.setToken(token)
        } else {
            prefUtil.setToken("")
        }
    }

    private fun navigateToHome() {
        findNavController().navigate(R.id.action_Login_to_Home)
    }

    private fun showErrorToast(message: String?) {
        message?.let {
            Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
        }
    }

    private fun login() {
        binding.loginFieldsObservable?.apply {
            val username = getEmail()?.trim()
            val password = getPassword()?.trim()

            if (username.isNullOrBlank()) {
                binding.textInputLayoutEmail.error = "Username is required"
                binding.textInputLayoutEmail.requestFocus()
                return
            } else {
                binding.textInputLayoutEmail.error = null
            }

            if (password.isNullOrBlank()) {
                binding.inputLayoutPassword.error = "Password is required"
                binding.inputLayoutPassword.requestFocus()
                return
            } else if (password.length < MIN_PASSWORD_LENGTH) {
                binding.inputLayoutPassword.error =
                    "Password must be at least $MIN_PASSWORD_LENGTH characters"
                binding.inputLayoutPassword.requestFocus()
                return
            } else {
                binding.inputLayoutPassword.error = null
            }

            lifecycleScope.launch {
                viewModel.intentChannel.send(
                    LoginIntent.Login(username, password, FCM_ID!!)
                )
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == ENROLL_FACE_REQUEST_CODE) {
            if (checkBiometricSupport()) {
                biometricPrompt.authenticate(promptInfo)
            } else {
                showErrorToast("Face enrollment failed or was not completed.")
            }
        }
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
                val mobile = "" // Replace with actual logic to retrieve mobile
                val nationalId = "" // Replace with actual logic to retrieve national ID
                val password = "123456" // Replace with actual password logic
                val userGroup = "653279ad4d239a1c71f88baf" // Replace with actual user group
                val username = it.displayName ?: ""
                val googleId = it.id ?: ""
                val idToken = it.idToken
                Log.i(ContentValues.TAG, "observeUiStateaccount: ${account.email}")

                lifecycleScope.launch {
                    signUpWithGoogle(
                        email,
                        firstName,
                        googleId,
                        lastName,
                        mobile,
                        nationalId,
                        password,
                        userGroup,
                        username
                    )
                }
            }
        } catch (e: ApiException) {
            handleGoogleSignInError(e)
        }
    }

    private fun handleGoogleSignInError(e: ApiException) {
        val errorMessage = when (e.statusCode) {
            GoogleSignInStatusCodes.SIGN_IN_CANCELLED -> "Sign-in was cancelled."
            GoogleSignInStatusCodes.SIGN_IN_FAILED -> "Sign-in failed. Try again."
            GoogleSignInStatusCodes.NETWORK_ERROR -> "Network error. Check your connection."
            else -> "An error occurred: ${e.statusCode}"
        }
        showErrorToast(errorMessage)
    }

    private suspend fun signUpWithGoogle(
        email: String,
        first_name: String,
        google_id: String,
        last_name: String,
        mobile: String,
        nationalId: String,
        password: String,
        userGroup: String,
        username: String
    ) {
        viewModel.intentChannel.send(
            LoginIntent.GoogleLogin(
                email,
                first_name,
                google_id,
                last_name,
                mobile,
                nationalId,
                password,
                userGroup,
                username
            )
        )
    }

    private fun logOut() {
        googleSignInClient.signOut().addOnCompleteListener(requireActivity()) {
            prefUtil.setToken("")
            Toast.makeText(requireContext(), "Logged out successfully", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupBiometricPrompt() {
        biometricPrompt = BiometricPrompt(
            requireActivity(),
            executor,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    super.onAuthenticationError(errorCode, errString)
                    showErrorToast("Authentication error: $errString")
                }

                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    super.onAuthenticationSucceeded(result)
                    Toast.makeText(
                        requireContext(),
                        "Authentication succeeded!",
                        Toast.LENGTH_SHORT
                    ).show()
                    retrieveUserInfo()
                }

                override fun onAuthenticationFailed() {
                    super.onAuthenticationFailed()
                    showErrorToast("Authentication failed")
                }
            })

        promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle("Biometric Sign-Up")
            .setSubtitle("Sign up using your biometric credential")
            .setNegativeButtonText("Cancel")
            .build()

        biometricPrompt.authenticate(promptInfo)
    }

    private fun checkBiometricSupport(): Boolean {
        val biometricManager = BiometricManager.from(requireContext())
        return when (biometricManager.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG or BiometricManager.Authenticators.BIOMETRIC_WEAK)) {
            BiometricManager.BIOMETRIC_SUCCESS -> true
            BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE -> {
                showErrorToast("No biometric features available on this device.")
                false
            }

            BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE -> {
                showErrorToast("Biometric features are currently unavailable.")
                false
            }

            BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED -> {
                promptUserToEnrollFace()
                false
            }

            else -> false
        }
    }

    private fun promptUserToEnrollFace() {
        val enrollIntent = Intent(Settings.ACTION_BIOMETRIC_ENROLL).apply {
            putExtra(
                Settings.EXTRA_BIOMETRIC_AUTHENTICATORS_ALLOWED,
                BiometricManager.Authenticators.BIOMETRIC_STRONG or BiometricManager.Authenticators.BIOMETRIC_WEAK
            )
        }
        startActivityForResult(enrollIntent, ENROLL_FACE_REQUEST_CODE)
    }

    private fun retrieveUserInfo() {
        // Example method stub, replace with actual implementation
        val email = "user@example.com"
        val username = "Username"

        Toast.makeText(requireContext(), "Email: $email, Username: $username", Toast.LENGTH_SHORT)
            .show()
    }

    private val PERMISSIONS_REQUEST_CODE = 1001
    private fun retrieveEmailFromDevice() {
        if (ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.GET_ACCOUNTS
            ) != PackageManager.PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.READ_CONTACTS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                requireActivity(),
                arrayOf(Manifest.permission.GET_ACCOUNTS, Manifest.permission.READ_CONTACTS),
                PERMISSIONS_REQUEST_CODE
            )
        } else {
            val accountManager = AccountManager.get(requireContext())
            val accounts: Array<Account> = accountManager.getAccountsByType("com.google")
            if (accounts.isNotEmpty()) {
                val email = accounts[0].name
                Log.i("LoginFragment", "Email: $email")
                // Use this email to send in the request

            } else {
                showErrorToast("No Google account found")
            }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSIONS_REQUEST_CODE) {
            if ((grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) && (grantResults[1] == PackageManager.PERMISSION_GRANTED)) {
                retrieveEmailFromDevice()
            } else {
                showErrorToast("Permissions not granted")
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val ENROLL_FACE_REQUEST_CODE = 1001
        private const val RC_SIGN_IN = 9001
    }
}
