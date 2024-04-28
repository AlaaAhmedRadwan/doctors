package com.codesroots.doctors.util.loading

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.LinearLayout
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.LayoutLoadingBinding


class LoadingProgressDialog private constructor(
    context: Context,
    themeResId: Int
) :
    Dialog(context, themeResId) {

    private var _binding: LayoutLoadingBinding? = null
    private val binding get() = _binding!!

    companion object {
        private lateinit var loadingProgressBarDialog: LoadingProgressDialog

        //        @SuppressLint("ResourceAsColor")
        fun getInstance(context: Context): LoadingProgressDialog {
            loadingProgressBarDialog =
                LoadingProgressDialog(context, R.style.Base_Theme_Doctor)
            loadingProgressBarDialog.setCancelable(false)
            loadingProgressBarDialog.window?.setLayout(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            loadingProgressBarDialog.window?.setGravity(Gravity.CENTER)
            loadingProgressBarDialog.window?.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN)
            loadingProgressBarDialog.setCanceledOnTouchOutside(false)
            loadingProgressBarDialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
            return loadingProgressBarDialog
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val view = layoutInflater.inflate(R.layout.layout_loading, null)
        _binding = LayoutLoadingBinding.bind(view)

        setContentView(view)
    }
//
//    fun show(type: LoadingType) {
//        super.show()
//        _binding?.tool?.progress?.visibility = View.VISIBLE
//    }


    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        _binding = null
    }
}