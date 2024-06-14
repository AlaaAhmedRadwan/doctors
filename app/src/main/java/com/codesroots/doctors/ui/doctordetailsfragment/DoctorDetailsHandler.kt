package com.codesroots.doctors.ui.doctordetailsfragment

import android.view.View
import android.widget.TextView
import androidx.databinding.BindingAdapter
import com.codesroots.doctors.R

class DoctorDetailsHandler {
    fun onBiographyClick(viewModel: DoctorsDetailsViewModel) {
        viewModel.toggleBiographyVisibility()
    }

    fun onCertificationClick(viewModel: DoctorsDetailsViewModel) {
        viewModel.toggleCertificationVisibility()
    }

    fun onContactClick(viewModel: DoctorsDetailsViewModel) {
        viewModel.toggleContactVisibility()
    }

}
@BindingAdapter("toggleIcon")
fun setToggleIcon(view: TextView, isVisible: Boolean) {
    val icon = if (isVisible) {
        R.drawable.ic_expand_more
    } else {
        R.drawable.ic_expand_less
    }
    view.setCompoundDrawablesWithIntrinsicBounds(0, 0, icon, 0)
}