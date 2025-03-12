package com.codesroots.doctors.ui.myaccount.auth.login

import android.annotation.SuppressLint
import android.content.res.ColorStateList
import android.graphics.Color
import android.text.TextUtils
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.core.widget.doAfterTextChanged
import androidx.databinding.BindingAdapter
import com.codesroots.doctor.util.Constants.MIN_PASSWORD_LENGTH
import com.codesroots.doctors.R

import com.google.android.material.textfield.TextInputLayout

object LoginDataBindingValidation {

    @JvmStatic
    @BindingAdapter("usernameValidator")
    fun usernameValidator(inputLayout: TextInputLayout, username: String?) {
        username?.let {
            if (TextUtils.isEmpty(username)) {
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
                    R.string.error_password_length,
                    MIN_PASSWORD_LENGTH
                )
            } else {
                inputLayout.isErrorEnabled = false
                inputLayout.error = null
            }
        }
    }
    @JvmStatic
    @BindingAdapter("app:rePasswordValidator", "app:passwordReference")
    fun rePasswordValidator(inputLayout: TextInputLayout, rePassword: String?, password: String?) {
        val editText = inputLayout.editText

        // Show error only if the field has been focused at least once
        if (editText?.isFocused == true || !TextUtils.isEmpty(rePassword)) {
            if (TextUtils.isEmpty(rePassword)) {
                inputLayout.isErrorEnabled = true
                inputLayout.error = inputLayout.context.getString(R.string.error_field_required)
            } else if (password != null && rePassword != password) {
                inputLayout.isErrorEnabled = true
                inputLayout.error = inputLayout.context.getString(R.string.error_password_mismatch)
            } else {
                inputLayout.isErrorEnabled = false
                inputLayout.error = null
            }
        }
    }



    @SuppressLint("UseCompatLoadingForDrawables")
    @JvmStatic
    @BindingAdapter("username", "password", "active_color", "inactive_color")
    fun loginEnabled(
        view: TextView,
        username: String?,
        password: String?,
        activeColor: String,
        inActiveColor: String?
    ) {
        if (username == null || password == null) {
            view.isEnabled = false
            return
        }
        val context = view.context

        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
            view.disable(inActiveColor)

        } else if (password.length < MIN_PASSWORD_LENGTH) {
            view.disable(inActiveColor)
        } else {
            view.isEnabled = true
            view.background = context.getDrawable(R.drawable.login_corner_radius_background)

            try {
                view.backgroundTintList =
                    ColorStateList.valueOf(Color.parseColor(activeColor))
            } catch (e: Exception) {
                view.background = context.getDrawable(R.drawable.login_corner_radius_background)
            }

        }
    }
    @JvmStatic
    fun loginClicked(loginFieldsObservable: LoginFieldsObservable, view: View) {
        val username = loginFieldsObservable.getUsername()
        val password = loginFieldsObservable.getPassword()

        if (username.isNullOrBlank()) {
            // Show error for username
            Toast.makeText(view.context, "Username is required", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.isNullOrBlank()) {
            // Show error for password
            Toast.makeText(view.context, "Password is required", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.length < MIN_PASSWORD_LENGTH) {
            // Show error for password length
            Toast.makeText(view.context, "Password must be at least $MIN_PASSWORD_LENGTH characters", Toast.LENGTH_SHORT).show()
            return
        }

        // Proceed with login logic
        // Example: viewModel.login(username, password)
    }
    @SuppressLint("UseCompatLoadingForDrawables")
    private fun View.disable(inActiveColor: String?) {
        isEnabled = false
        backgroundTintList = ColorStateList.valueOf(Color.parseColor(inActiveColor))

    }
}