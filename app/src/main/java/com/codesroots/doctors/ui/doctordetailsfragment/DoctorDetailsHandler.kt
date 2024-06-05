package com.codesroots.doctors.ui.doctordetailsfragment


import android.view.View
import android.widget.TextView
import androidx.databinding.BindingAdapter
import com.codesroots.doctors.R

class DoctorDetailsHandler {

    fun onBiographyClick(view: View) {
        toggleVisibility(view, view.findViewById(R.id.biographyDescription))
    }

    fun onCertificationClick(view: View) {
        toggleVisibility(view, view.findViewById(R.id.certificationDescription))
    }

    fun onContactClick(view: View) {
        toggleVisibility(view, view.findViewById(R.id.contactDescription))
    }

    private fun toggleVisibility(titleView: View, descriptionView: TextView) {
        if (descriptionView.visibility == View.GONE) {
            descriptionView.visibility = View.VISIBLE
            (titleView as TextView).setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_expand_less, 0)
        } else {
            descriptionView.visibility = View.GONE
            (titleView as TextView).setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_expand_more, 0)
        }
    }
}
