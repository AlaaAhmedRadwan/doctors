package com.codesroots.doctors.ui.myaccount.auth.signup

import android.annotation.SuppressLint
import android.content.res.ColorStateList
import android.graphics.Color
import android.text.TextUtils
import android.util.Patterns
import android.view.View
import android.widget.TextView
import androidx.databinding.BindingAdapter
import com.codesroots.doctor.util.Constants.MIN_PASSWORD_LENGTH
import com.codesroots.doctors.R

import com.google.android.material.textfield.TextInputLayout
import java.util.regex.Pattern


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
            inputLayout.error =
                userNameError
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
            }
            else if (!Pattern.matches("^1[0125][0-9]{8}\$", mobileNumber)) {
                inputLayout.isErrorEnabled = true
                inputLayout.error = inputLayout.context.getString(R.string.error_phone_invalid)
            }
            else {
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
            inputLayout.error =
                emailError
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
                    R.string.error_password_length,
                    MIN_PASSWORD_LENGTH
                )
            } else {
                inputLayout.isErrorEnabled = false
                inputLayout.error = null
            }
        }
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    @JvmStatic
    @BindingAdapter(
        "firstName",
        "lastName",
        "mobileNumber",
        "email",
        "userName",
        "password",
        "active_color",
        "inactive_color"
    )
    fun buttonViewEnabled(
        view: TextView,
        firstName: String?,
        lastName: String?,
        mobileNumber: String?,
        email: String?,
        userName: String?,
        password: String?,
        activeColor: String,
        inActiveColor: String
    ) {
        if (firstName == null || lastName == null || mobileNumber == null || email == null || password == null || userName == null) {
            view.isEnabled = false
            return
        }
        val context = view.context

        if (
            TextUtils.isEmpty(firstName)
            || TextUtils.isEmpty(lastName)
            || TextUtils.isEmpty(mobileNumber)
            || TextUtils.isEmpty(email)
            || TextUtils.isEmpty(password)
            || TextUtils.isEmpty(userName)
        ) {
            view.disable(inActiveColor)
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            view.disable(inActiveColor)
        } else if (password.length < MIN_PASSWORD_LENGTH) {
            view.disable(inActiveColor)
        } else {

            view.isEnabled = true
            try {
                view.backgroundTintList =
                    ColorStateList.valueOf(Color.parseColor(activeColor))
            } catch (e: Exception) {
                view.background = context.getDrawable(R.drawable.bg_view_blue)
            }
        }
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    private fun View.disable(inActiveColor: String?) {
        isEnabled = false
        backgroundTintList = ColorStateList.valueOf(Color.parseColor(inActiveColor))
    }
}