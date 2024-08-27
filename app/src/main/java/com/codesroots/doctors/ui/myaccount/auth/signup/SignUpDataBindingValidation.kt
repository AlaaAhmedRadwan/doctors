package com.codesroots.doctors.ui.myaccount.auth.signup

import android.annotation.SuppressLint
import android.content.res.ColorStateList
import android.graphics.Color
import android.text.TextUtils
import android.util.Log
import android.util.Patterns
import android.view.View
import android.widget.TextView
import androidx.databinding.BindingAdapter
import androidx.navigation.NavController
import com.codesroots.doctor.util.Constants.MIN_PASSWORD_LENGTH
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.SignUpFragmentBinding
import com.codesroots.doctors.ui.myaccount.auth.login.LoginDataBindingValidation


import com.google.android.material.textfield.TextInputLayout
import java.util.regex.Pattern

data class PasswordValidation(var password: String?, var rePassword: String?)

object SignUpDataBindingValidation {
    @JvmStatic
    @BindingAdapter("userNameValidator", "usernameValidatorError")
    fun userNameValidator(inputLayout: TextInputLayout, userName: String?, userNameError: String?) {
        if (userNameError == null) {
            userName?.let {
                if (TextUtils.isEmpty(userName)) {
                    inputLayout.isErrorEnabled = true
                    inputLayout.error = inputLayout.context.getString(R.string.error_field_required)
                } else {
                    inputLayout.isErrorEnabled = false
                    inputLayout.error = null
                }
            }
        } else {
            inputLayout.isErrorEnabled = true
            inputLayout.error = userNameError
        }
    }

    @JvmStatic
    @BindingAdapter("firstNameValidator")
    fun firstNameValidator(inputLayout: TextInputLayout, firstName: String?) {
        firstName?.let {
            if (TextUtils.isEmpty(firstName)) {
                inputLayout.isErrorEnabled = true
                inputLayout.error = inputLayout.context.getString(R.string.error_field_required)
            } else {
                inputLayout.isErrorEnabled = false
                inputLayout.error = null
            }
        }
    }

    @JvmStatic
    @BindingAdapter("nationalIDValidator")
    fun nationalIDValidator(inputLayout: TextInputLayout, nationalID: String?) {
        nationalID?.let {
            if (TextUtils.isEmpty(nationalID)) {
                inputLayout.isErrorEnabled = true
                inputLayout.error = inputLayout.context.getString(R.string.error_field_required)
            } else {
                inputLayout.isErrorEnabled = false
                inputLayout.error = null
            }
        }
    }

    @JvmStatic
    @BindingAdapter("passwordValidator")
    fun passwordValidator(inputLayout: TextInputLayout, password: String?) {
        password?.let {
            if (TextUtils.isEmpty(password)) {
                inputLayout.isErrorEnabled = true
                inputLayout.error = inputLayout.context.getString(R.string.error_field_required)
            } else if (password.length < MIN_PASSWORD_LENGTH) {
                inputLayout.isErrorEnabled = true
                inputLayout.error = inputLayout.context.getString(
                    R.string.error_password_length, MIN_PASSWORD_LENGTH
                )
            } else {
                inputLayout.isErrorEnabled = false
                inputLayout.error = null
            }
        }
    }

    @JvmStatic
    @BindingAdapter("password", "rePassword")
    fun rePasswordValidator(inputLayout: TextInputLayout, password: String?, rePassword: String?) {
        Log.d("Validator", "Password: $password, RePassword: $rePassword")

        rePassword?.let {
            if (TextUtils.isEmpty(rePassword)) {
                inputLayout.isErrorEnabled = true
                inputLayout.error = inputLayout.context.getString(R.string.error_field_required)
            } else if (rePassword != password) {
                inputLayout.isErrorEnabled = true
                inputLayout.error = inputLayout.context.getString(R.string.error_password_mismatch)
            } else {
                inputLayout.isErrorEnabled = false
                inputLayout.error = null
            }
        }
    }

    @JvmStatic
    @BindingAdapter("lastNameValidator")
    fun lastNameValidator(inputLayout: TextInputLayout, lastName: String?) {
        lastName?.let {
            if (TextUtils.isEmpty(lastName)) {
                inputLayout.isErrorEnabled = true
                inputLayout.error = inputLayout.context.getString(R.string.error_field_required)
            } else {
                inputLayout.isErrorEnabled = false
                inputLayout.error = null
            }
        }
    }

    @JvmStatic
    @BindingAdapter("mobileNumberValidator")
    fun mobileNumberValidator(inputLayout: TextInputLayout, mobileNumber: String?) {
        mobileNumber?.let {
            if (TextUtils.isEmpty(mobileNumber)) {
                inputLayout.isErrorEnabled = true
                inputLayout.error = inputLayout.context.getString(R.string.error_field_required)
            } else if (!Pattern.matches("^1[0125][0-9]{8}\$", mobileNumber)) {
                inputLayout.isErrorEnabled = true
                inputLayout.error = inputLayout.context.getString(R.string.error_phone_invalid)
            } else {
                inputLayout.isErrorEnabled = false
                inputLayout.error = null
            }
        }
    }

    @JvmStatic
    @BindingAdapter("emailValidator", "emailValidatorError")
    fun emailValidator(inputLayout: TextInputLayout, email: String?, emailError: String?) {
        if (emailError == null) {
            email?.let {
                if (TextUtils.isEmpty(email)) {
                    inputLayout.isErrorEnabled = true
                    inputLayout.error = inputLayout.context.getString(R.string.error_field_required)
                } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    inputLayout.isErrorEnabled = true
                    inputLayout.error =
                        inputLayout.context.getString(R.string.error_email_not_matched)
                } else {
                    inputLayout.isErrorEnabled = false
                    inputLayout.error = null
                }
            }
        } else {
            inputLayout.isErrorEnabled = true
            inputLayout.error = emailError
        }
    }


    @SuppressLint("UseCompatLoadingForDrawables")
    @JvmStatic
    @BindingAdapter(
        "firstName", "lastName", "mobileNumber", "email","userName", "active_color", "inactive_color"
    )
    fun signupEnabled(
        view: TextView,
        firstName: String?,
        lastName: String?,
        mobileNumber: String?,
        email: String?,
        userName: String?,
        activeColor: String?,
        inactiveColor: String?
    ) {
        if (TextUtils.isEmpty(firstName)
            || TextUtils.isEmpty(lastName)
            || TextUtils.isEmpty(mobileNumber)
            || TextUtils.isEmpty(email)
            || TextUtils.isEmpty(userName)
            || !Patterns.EMAIL_ADDRESS.matcher(email).matches()
        ) {
            view.isEnabled = false
            view.background = view.context.getDrawable(R.drawable.login_button_background)
            view.setTextColor(Color.parseColor(inactiveColor))
        } else {
            view.isEnabled = true
            view.background = view.context.getDrawable(R.drawable.login_button_background)
            view.setTextColor(Color.parseColor(activeColor))
        }
    }



    @SuppressLint("UseCompatLoadingForDrawables")
    @JvmStatic
    @BindingAdapter("nationalID", "password", "rePassword")
    fun completeSignupEnabled(
        view: TextView,
        nationalID: String?,
        password: String?,
        rePassword: String?,
    ) {
        if (nationalID == null || password == null || rePassword == null) {
            view.isEnabled = false
            return
        }
        val context = view.context

        if (TextUtils.isEmpty(nationalID) || TextUtils.isEmpty(password) || password != rePassword) {
            view.isEnabled = false

        } else if (password.length < MIN_PASSWORD_LENGTH) {
            view.isEnabled = false
        } else {
            view.isEnabled = true
            view.background = context.getDrawable(R.drawable.login_button_background)
        }
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    private fun View.disable() {
        isEnabled = false
    }
}
// SignUpValidator.kt

object SignUpValidator {
    fun validateAndNavigate(
        binding: SignUpFragmentBinding?,
        findNavController: () -> NavController
    ): Boolean {
        binding?.signupFieldsObservable?.apply {
            val firstName = getFirstName()?.trim()
            val lastName = getLastName()?.trim()
            val username = getUserName()?.trim()
            val mobile = getMobileNumber()?.trim()
            val email = getEmail()?.trim()

            if (firstName.isNullOrBlank()) {
                binding.textInputLayoutFirstName.error = "First Name is required"
                binding.textInputLayoutFirstName.requestFocus()
                return false
            } else if (firstName.length < 3) {
                binding.textInputLayoutFirstName.error = "The first name cannot be less than two letters"
                binding.textInputLayoutFirstName.requestFocus()
            } else  {
                binding.textInputLayoutFirstName.error = null
            }

            if (lastName.isNullOrBlank()) {
                binding.inputLayoutLastName.error = "Last Name is required"
                binding.inputLayoutLastName.requestFocus()
                return false
            }    else if (lastName.length < 3) {
            binding.inputLayoutLastName.error = "The last name cannot be less than two letters"
            binding.inputLayoutLastName.requestFocus()}
            else {
                binding.inputLayoutLastName.error = null
            }

            if (username.isNullOrBlank()) {
                binding.inputUserName.error = "Username is required"
                binding.inputUserName.requestFocus()
                return false
            }
           else if (username.length < 5) {
            binding.inputUserName.error = "The username cannot be less than five letters"
            binding.inputUserName.requestFocus()
        }
            else {
                binding.inputUserName.error = null
            }

            if (mobile.isNullOrBlank()) {
                binding.inputLayoutMobile.error = "Mobile Number is required"
                binding.inputLayoutMobile.requestFocus()
                return false
            } else {
                binding.inputLayoutMobile.error = null
            }

            if (email.isNullOrBlank()) {
                binding.inputLayoutEmail.error = "Email is required"
                binding.inputLayoutEmail.requestFocus()
                return false
            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                binding.inputLayoutEmail.error = "Invalid email format"
                binding.inputLayoutEmail.requestFocus()
                return false
            } else {
                binding.inputLayoutEmail.error = null
            }

            // If all fields are valid, proceed with navigation
            val action = SignUpFragmentDirections.actionSignUpFragmentToNextFragment(
                firstName = firstName,
                lastName = lastName,
                username = username,
                mobile = mobile,
                userGroup = "653279ad4d239a1c71f88baf",
                email = email
            )
            findNavController().navigate(action)
            return true
        }

        return false
    }
}
