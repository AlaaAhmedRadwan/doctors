package com.codesroots.doctors.ui.myaccount.auth.otp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.DialogFragment
import androidx.navigation.fragment.findNavController
import com.codesroots.doctors.R

class PopupFragment : DialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.popup_add_patient, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup views and handle button clicks here
        val addPatientButton: Button = view.findViewById(R.id.add_patient)
        addPatientButton.setOnClickListener {
            dismiss() // Close the popup fragment
            findNavController().navigate(R.id.action_popup_to_AddPatient)
        }
    }
}

