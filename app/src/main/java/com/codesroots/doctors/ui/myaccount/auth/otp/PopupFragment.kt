package com.codesroots.doctors.ui.myaccount.auth.otp

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.DialogFragment
import androidx.navigation.fragment.findNavController
import com.codesroots.doctors.R

class PopupFragment : DialogFragment() {

    interface PopupListener {
        fun onAddPatientClicked()
        fun onUserIdReceived(userId: String)
    }

    private var listener: PopupListener? = null

    companion object {
        private const val ARG_USER_ID = "user_id"

        fun newInstance(userId: String): PopupFragment {
            val fragment = PopupFragment()
            val args = Bundle()
            args.putString(ARG_USER_ID, userId)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is PopupListener) {
            listener = context
        } else if (parentFragment is PopupListener) {
            listener = parentFragment as PopupListener
        } else {
            throw RuntimeException("$context must implement PopupListener")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.popup_add_patient, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val userId = arguments?.getString(ARG_USER_ID)
        view.findViewById<TextView>(R.id.user_id)?.text = userId

        val addPatientButton: Button = view.findViewById(R.id.add_patient)
        addPatientButton.setOnClickListener {
            listener?.onAddPatientClicked()
            dismiss() // Close the dialog
        }
    }

    override fun onDetach() {
        super.onDetach()
        listener = null
    }
}
