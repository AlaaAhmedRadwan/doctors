package com.codesroots.doctors.ui.addpatient

import android.annotation.SuppressLint
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Build
import android.text.TextUtils
import android.util.Patterns
import android.view.View
import android.widget.TextView
import androidx.annotation.RequiresApi
import androidx.databinding.BindingAdapter
import com.codesroots.doctor.util.Constants.MIN_PASSWORD_LENGTH
import com.codesroots.doctors.R
import com.codesroots.doctors.ui.myaccount.auth.login.LoginDataBindingValidation


import com.google.android.material.textfield.TextInputLayout
import java.time.LocalDate
import java.time.Period
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.util.regex.Pattern


object AddPatientDataBindingValidation {
    @RequiresApi(Build.VERSION_CODES.O)
    @JvmStatic
    @BindingAdapter("birthDateValidator", "birthDateValidatorError")
    fun birthDateValidator(inputLayout: TextInputLayout, birthDate: String?, birthDateError: String?) {
        if (birthDateError == null) {
            birthDate?.let {
                if (TextUtils.isEmpty(birthDate)) {
                    inputLayout.isErrorEnabled = true
                    inputLayout.error = inputLayout.context.getString(R.string.error_field_required)
                } else {
                    try {
                        val formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd")
                        val parsedDate = LocalDate.parse(birthDate, formatter)
                        val currentDate = LocalDate.now()

                        if (parsedDate.isAfter(currentDate)) {
                            inputLayout.isErrorEnabled = true
                            inputLayout.error = inputLayout.context.getString(R.string.error_future_date)
                        } else {
                            val age = Period.between(parsedDate, currentDate).years
                            if (age < 0 || age > 120) {
                                inputLayout.isErrorEnabled = true
                                inputLayout.error = inputLayout.context.getString(R.string.error_invalid_age)
                            } else {
                                inputLayout.isErrorEnabled = false
                                inputLayout.error = null
                            }
                        }
                    } catch (e: DateTimeParseException) {
                        inputLayout.isErrorEnabled = true
                        inputLayout.error = inputLayout.context.getString(R.string.error_invalid_date_format)
                    }
                }
            }
        } else {
            inputLayout.isErrorEnabled = true
            inputLayout.error = birthDateError
        }
    }

    @JvmStatic
    @BindingAdapter("heightValidator", "heightValidatorError")
    fun heightValidator(inputLayout: TextInputLayout, height: String?, heightError: String?) {
        if (heightError == null) {
            height?.let {
                if (TextUtils.isEmpty(height)) {
                    inputLayout.isErrorEnabled = true
                    inputLayout.error = inputLayout.context.getString(R.string.invalid)
                } else {
                    try {
                        val heightValue = height.toFloat()
                        if (heightValue <= 0 || heightValue > 300) {
                            inputLayout.isErrorEnabled = true
                            inputLayout.error = inputLayout.context.getString(R.string.invalid)
                        } else {
                            inputLayout.isErrorEnabled = false
                            inputLayout.error = null
                        }
                    } catch (e: NumberFormatException) {
                        inputLayout.isErrorEnabled = true
                        inputLayout.error = inputLayout.context.getString(R.string.invalid)
                    }
                }
            }
        } else {
            inputLayout.isErrorEnabled = true
            inputLayout.error = heightError
        }
    }
    @JvmStatic
    @BindingAdapter("weightValidator", "weightValidatorError", requireAll = false)
    fun weightValidator(inputLayout: TextInputLayout, weight: String?, weightError: String?) {
        if (weightError == null) {
            weight?.let {
                if (TextUtils.isEmpty(weight)) {
                    inputLayout.isErrorEnabled = true
                    inputLayout.error = inputLayout.context.getString(R.string.invalid)
                } else {
                    try {
                        val heightValue = weight.toFloat()
                        if (heightValue <= 0 || heightValue > 200) {
                            inputLayout.isErrorEnabled = true
                            inputLayout.error = inputLayout.context.getString(R.string.invalid)
                        } else {
                            inputLayout.isErrorEnabled = false
                            inputLayout.error = null
                        }
                    } catch (e: NumberFormatException) {
                        inputLayout.isErrorEnabled = true
                        inputLayout.error = inputLayout.context.getString(R.string.invalid)
                    }
                }
            }
        } else {
            inputLayout.isErrorEnabled = true
            inputLayout.error = weightError
        }
    }
   @JvmStatic
    @BindingAdapter("addressValidator", "addressValidatorError")
    fun addressValidator(inputLayout: TextInputLayout, address: String?, addressError: String?) {
        if (addressError == null) {
            address?.let {
                if (TextUtils.isEmpty(address)) {
                    inputLayout.isErrorEnabled = true
                    inputLayout.error = inputLayout.context.getString(R.string.error_field_required)
                } else {
                    inputLayout.isErrorEnabled = false
                    inputLayout.error = null
                }
            }
        } else {
            inputLayout.isErrorEnabled = true
            inputLayout.error = addressError
        }
    }
}