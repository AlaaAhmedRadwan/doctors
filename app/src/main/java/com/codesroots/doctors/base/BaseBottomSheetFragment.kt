package com.codesroots.doctors.base

import android.app.AlertDialog
import android.app.Dialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.provider.Settings
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.fragment.app.FragmentActivity
import androidx.navigation.NavController
import androidx.navigation.NavDirections
import androidx.navigation.NavOptions
import androidx.navigation.findNavController
import com.codesroots.core.local.SharedPrefEncryptionUtil
import com.codesroots.doctor.util.Constants.PERMISSIONS_REQUEST_ENABLE_GPS
import com.codesroots.doctors.MainActivity
import com.codesroots.doctors.R
import com.codesroots.doctors.util.loading.LoadingProgressBarDialog
import com.codesroots.doctors.util.loading.LoadingProgressDialog
import com.codesroots.doctors.util.loading.LoadingType

import com.google.android.gms.common.GoogleApiAvailability
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

import dagger.hilt.android.AndroidEntryPoint
import pub.devrel.easypermissions.EasyPermissions
import javax.inject.Inject

const val LOG_TAG_BOTTOM = "imake_app_mall_bottom"

@AndroidEntryPoint
open class BaseBottomSheetFragment constructor(val showMenu: Boolean) : BottomSheetDialogFragment(),
    IBaseFragment {

    private var loadingProgressDialog: LoadingProgressDialog? = null


    private var loadingProgressBarDialog: LoadingProgressBarDialog? = null


    @Inject
    lateinit var prefUtil: SharedPrefEncryptionUtil

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        loadingProgressDialog = LoadingProgressDialog.getInstance(requireContext())
        loadingProgressBarDialog = LoadingProgressBarDialog.getInstance(requireContext())
    }

    override fun onStart() {
        super.onStart()
        (requireActivity() as MainActivity).displayMenu(showMenu)
    }

    override fun onPause() {
        super.onPause()
//        onLoading(false)
//        onFullScreenLoading(false)
    }

    override fun verifyUserRegistration(
        navController: NavController,
        directions: NavDirections,
        onExecuteAction: () -> Unit
    ) {
        if (prefUtil.isLogged())
            onExecuteAction()
        else
            navController.tryNavigate(directions)
    }

    private fun displayLoading(show: Boolean) {
        try {
            (requireActivity() as? MainActivity)?.displayLoading(show)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    override fun setupFacebook(id: String, token: String) {
//        (requireActivity() as MainActivity).setupFacebook(id,token)
    }
    private fun displayFullScreenLoading(show: Boolean) {
        if (show)
            loadingProgressBarDialog?.show()
        else
            loadingProgressBarDialog?.dismiss()
    }


    private fun displayFullScreenLoading(show: Boolean, type: LoadingType) {
        if (show)
            loadingProgressDialog?.show()
        else
            loadingProgressDialog?.dismiss()
    }

    override fun onLoading(show: Boolean) {
        displayLoading(show)
    }

    override fun changeLocale(locale: String) {
        try {
            (requireActivity() as? MainActivity)?.changeLocale(locale)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onFullScreenLoading(show: Boolean) {
        displayFullScreenLoading(show)
    }

    override fun onFullScreenLoading(show: Boolean, type: LoadingType) {
        displayFullScreenLoading(show, type)
    }

    override fun onMessageError(messageError: String?) {
        messageError?.let {
            Toast.makeText(requireContext(), messageError, Toast.LENGTH_LONG).show()
        }
    }



    override fun FragmentActivity.hideSoftKeyboard() {
        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(currentFocus?.windowToken, 0)
        currentFocus?.clearFocus()
    }

    override fun showNavBarAndHeader(show: Boolean) {
        try {
            (requireActivity() as? MainActivity)?.displayMenu(show)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


    fun NavController.tryNavigate(directions: NavDirections){
        try {
            navigate(directions)
        }catch (e: Exception){}
    }

    fun NavController.tryNavigate(resId: Int, args: Bundle? = null, navOptions: NavOptions? = null){
        try {
            navigate(resId, args, navOptions)
        }catch (e: Exception){}
    }
    override fun setupNavigationTitles(titles:List<String>) {
        try {
            (requireActivity() as? MainActivity)?.setupNavigationTitles(titles)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

}