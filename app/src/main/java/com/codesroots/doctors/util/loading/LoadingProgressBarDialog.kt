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
import com.codesroots.doctors.databinding.ProgressBarBinding


class LoadingProgressBarDialog private constructor(context: Context, themeResId: Int) :
    Dialog(context, themeResId) {

    private var _binding: ProgressBarBinding? = null
    val binding get() = _binding!!

    companion object {
        private lateinit var loadingProgressBarDialog: LoadingProgressBarDialog

        //        @SuppressLint("ResourceAsColor")
        fun getInstance(context: Context): LoadingProgressBarDialog {
            loadingProgressBarDialog =
                LoadingProgressBarDialog(context, R.style.Base_Theme_Doctor)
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
        val view = layoutInflater.inflate(R.layout.progress_bar, null)
        _binding = ProgressBarBinding.bind(view)
        setContentView(view)
    }

    override fun show() {
        super.show()
        _binding?.progress?.visibility = View.VISIBLE
    }

    override fun dismiss() {
        super.dismiss()
        _binding?.progress?.visibility = View.GONE
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        _binding = null
    }
}