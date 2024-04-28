package com.codesroots.doctors.base

import androidx.fragment.app.FragmentActivity
import androidx.navigation.NavController
import androidx.navigation.NavDirections
import com.codesroots.core.error.ErrorEntity
import com.codesroots.doctors.util.loading.LoadingType


interface IBaseFragment {

    fun onLoading(show: Boolean)
    fun changeLocale(locale: String)
    fun changeColors(primary: String, secondary: String)

    fun onFullScreenLoading(show: Boolean)

    fun onFullScreenLoading(show: Boolean, type: LoadingType = LoadingType.PRODUCT)

    fun onMessageError(messageError: String?)

    fun onAccessDenied()

    fun handleError(
        error: ErrorEntity?,
        onAccessDenied: () -> Unit = {},
        onError: (String) -> Unit = {}
    ): String? {
        if (error is ErrorEntity.ApiError.AccessDenied) {
            onAccessDenied()
            return null
        }
        val messageError = error?.let {
            return@let error.errorResponse?.message ?: error.errorResponse?.error
            ?: error.errorMessage
        }
        messageError?.let {
            this.onError(it)
            onError(messageError)
        }
        return messageError
    }

    private fun onError(messageError: String?) {
        onLoading(false)
        onMessageError(messageError)
    }

    fun FragmentActivity.hideSoftKeyboard()

    fun showNavBarAndHeader(show: Boolean)

    fun verifyUserRegistration(
        navController: NavController,
        directions: NavDirections,
        onExecuteAction: () -> Unit
    )

    fun setupFacebook(id: String, token: String)

    fun setupNavigationTitles(titles:List<String>)
}