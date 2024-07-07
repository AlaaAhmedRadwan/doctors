package com.codesroots.doctors.base

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.ImageView
import android.widget.Toast
import androidx.databinding.BindingAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.navigation.NavController
import androidx.navigation.NavDirections
import androidx.navigation.NavOptions
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.request.RequestOptions
import com.codesroots.core.local.SharedPrefEncryptionUtil
import com.codesroots.core.local.SharedPrefEncryptionUtil.Companion.PREF_TRANSLATION
import com.codesroots.data.models.get_translation.GetTranslationResponse
import com.codesroots.doctor.util.Constants.PERMISSIONS_REQUEST_ENABLE_GPS

import com.codesroots.doctors.MainActivity
import com.codesroots.doctors.R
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
        (requireActivity() as MainActivity).displayMenu(showMenu)

    }

    override fun onPause() {
        super.onPause()
        onLoading(false)
        onFullScreenLoading(false)
    }

    override fun verifyUserRegistration(
        navController: NavController,
        directions: NavDirections,
        onExecuteAction: () -> Unit
    ) {
        Log.d("TAG", "onClick: verifyUserRegistration")
        if (prefUtil.isLogged())
            onExecuteAction()
        else
            navController.tryNavigate(directions)
    }

    override fun setupFacebook(id: String, token: String) {
//        (requireActivity() as MainActivity).setupFacebook(id,token)
    }

    override fun setupNavigationTitles(titles: List<String>) {
        try {
            (requireActivity() as? MainActivity)?.setupNavigationTitles(titles)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


    private fun displayLoading(show: Boolean) {
        try {
            (requireActivity() as? MainActivity)?.displayLoading(show)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun changeLocale(locale: String) {
        try {
            (requireActivity() as? MainActivity)?.changeLocale(locale)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


    private fun displayFullScreenLoading(show: Boolean) {
        if (show) {
            loadingProgressBarDialog?.show()
        } else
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

    override fun onFullScreenLoading(show: Boolean) {
        displayFullScreenLoading(show)
    }

    override fun onFullScreenLoading(show: Boolean, type: LoadingType) {
        displayFullScreenLoading(show, type)
    }

    override fun onMessageError(messageError: String?) {
        try {
        messageError?.let {
            when (messageError) {
                "ProductInCartNotInStore" -> Toast.makeText(
                    requireContext(),
                    prefUtil.getModelData(
                        PREF_TRANSLATION,
                        GetTranslationResponse::class.java
                    )?.backend?.ProductInCartNotInStore,
                    Toast.LENGTH_LONG
                ).show()

                "User does not exist!" -> Toast.makeText(
                    requireContext(),
                    prefUtil.getModelData(
                        PREF_TRANSLATION,
                        GetTranslationResponse::class.java
                    )?.backend?.ProductInCartNotInStore,
                    Toast.LENGTH_LONG
                ).show()

                "Password Incorrect!" -> Toast.makeText(
                    requireContext(),
                    prefUtil.getModelData(
                        PREF_TRANSLATION,
                        GetTranslationResponse::class.java
                    )?.backend?.ProductInCartNotInStore,
                    Toast.LENGTH_LONG
                ).show()

                else ->
                    if (messageError != null) {
                        Toast.makeText(requireContext(), messageError, Toast.LENGTH_LONG).show()
                    } else {
                        Toast.makeText(requireContext(), "error", Toast.LENGTH_LONG).show()
                    }


            }
        }
        }catch (e:Exception){
            Toast.makeText(requireContext(), "error", Toast.LENGTH_LONG).show()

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

    fun requestLocationPermissions() {
    }

//    fun showSnackBar(message: String) {
//        snackbar.view(requireView())
//            .message(message)
//            .messageColor(ContextCompat.getColor(requireContext(), R.color.white))
//            .duration(SnackbarUtils.LENGTH_LONG)
//            .backgroundColor(ContextCompat.getColor(requireContext(), R.color.purple_500))
//            .notAction()
//            .show()
//    }
//
//    fun showSnackBarWithRetry(message: String, retryAction: () -> Unit) {
//        snackbar.view(requireView())
//            .message(message)
//            .messageColor(ContextCompat.getColor(requireContext(), R.color.white))
//            .duration(SnackbarUtils.LENGTH_INDEFINITE)
//            .backgroundColor(ContextCompat.getColor(requireContext(), R.color.black))
//            .action("RETRY", ContextCompat.getColor(requireContext(), R.color.purple_500)) {
//                retryAction()
//            }
//            .show()
//    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        when (resultCode) {
            PERMISSIONS_REQUEST_ENABLE_GPS -> requestLocationPermissions()
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        EasyPermissions.onRequestPermissionsResult(requestCode, permissions, grantResults, this)
    }


    fun NavController.tryNavigate(directions: NavDirections) {
        try {
            navigate(directions)
        } catch (e: Exception) {
        }
    }

    fun NavController.tryNavigate(
        resId: Int,
        args: Bundle? = null,
        navOptions: NavOptions? = null
    ) {
        try {
            navigate(resId, args, navOptions)
        } catch (e: Exception) {
        }
    }





}
object BindingAdapters {
    @JvmStatic
    @BindingAdapter("imageUrl")
    fun bindImage(imgView: ImageView, imgUrl: String?) {
        imgUrl?.let {
            if (it.isNotEmpty()) {
                try {
                    imgView.clipToOutline = true
                    Glide.with(imgView.context)
                        .load(imgUrl)
                        .apply(
                            RequestOptions()
                                .placeholder(R.drawable.loading_animation)
                                .error(R.mipmap.ic_launcher_foreground)
                        )
                        .into(imgView)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } else {
                imgView.setImageResource(R.mipmap.ic_launcher)
            }
        }
    }
}
