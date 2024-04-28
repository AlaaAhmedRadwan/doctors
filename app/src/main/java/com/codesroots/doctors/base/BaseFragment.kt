package com.codesroots.doctors.base

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.app.Dialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.navigation.NavController
import androidx.navigation.NavDirections
import androidx.navigation.NavOptions
import androidx.navigation.findNavController
import com.codesroots.core.local.SharedPrefEncryptionUtil
import com.codesroots.doctors.MainActivity
import com.codesroots.doctors.R
import com.codesroots.doctors.util.PermissionsUtility
import com.codesroots.doctors.util.loading.LoadingProgressBarDialog
import com.codesroots.doctors.util.loading.LoadingProgressDialog
import com.codesroots.doctors.util.loading.LoadingType

import dagger.hilt.android.AndroidEntryPoint
import pub.devrel.easypermissions.EasyPermissions
import javax.inject.Inject

const val LOG_TAG = "imake_app_mall"

@SuppressLint("MissingPermission")
@AndroidEntryPoint
open class BaseFragment constructor(val showMenu: Boolean) : Fragment(), IBaseFragment {

    private var loadingProgressDialog: LoadingProgressDialog? = null
    private var loadingProgressBarDialog: LoadingProgressBarDialog? = null

    @Inject
    protected lateinit var permissionsUtility: PermissionsUtility

    @Inject
    lateinit var prefUtil: SharedPrefEncryptionUtil
//    private val firebaseAnalytics: FirebaseAnalytics by lazy {
//        FirebaseAnalytics.getInstance(requireContext())
//    }

    private lateinit var dialogForceLogout: AlertDialog

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadingProgressDialog = LoadingProgressDialog.getInstance(requireContext())

        loadingProgressBarDialog = LoadingProgressBarDialog.getInstance(requireContext())
    }

    override fun onStart() {
        super.onStart()


    }

    override fun onPause() {
        super.onPause()
        onLoading(false)
        onFullScreenLoading(false)
    }

    override fun onLoading(show: Boolean) {
        TODO("Not yet implemented")
    }

    override fun changeLocale(locale: String) {
        TODO("Not yet implemented")
    }

    override fun changeColors(primary: String, secondary: String) {
        TODO("Not yet implemented")
    }

    override fun onFullScreenLoading(show: Boolean) {
        TODO("Not yet implemented")
    }

    override fun onFullScreenLoading(show: Boolean, type: LoadingType) {
        TODO("Not yet implemented")
    }

    override fun onMessageError(messageError: String?) {
        TODO("Not yet implemented")
    }

    override fun onAccessDenied() {
        TODO("Not yet implemented")
    }

    override fun FragmentActivity.hideSoftKeyboard() {
        TODO("Not yet implemented")
    }

    override fun showNavBarAndHeader(show: Boolean) {
        TODO("Not yet implemented")
    }

    override fun verifyUserRegistration(
        navController: NavController,
        directions: NavDirections,
        onExecuteAction: () -> Unit
    ) {
        Log.d("TAG", "onClick: verifyUserRegistration")
        if (prefUtil.isLogged())
            onExecuteAction()

    }

    override fun setupFacebook(id: String, token: String) {
//        (requireActivity() as MainActivity).setupFacebook(id,token)
    }

    override fun setupNavigationTitles(titles: List<String>) {
        TODO("Not yet implemented")
    }


}