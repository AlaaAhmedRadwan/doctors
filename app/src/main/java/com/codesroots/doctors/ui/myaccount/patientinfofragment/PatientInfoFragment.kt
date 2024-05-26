package com.codesroots.doctors.ui.myaccount.patientinfofragment

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.ContactUsFragmentBinding
import com.codesroots.doctors.databinding.FragmentAboutAppBinding
import com.codesroots.doctors.databinding.HomeFragmentBinding
import com.codesroots.doctors.databinding.PatientInfoFragmentBinding

class PatientInfoFragment :Fragment(){
    private var _binding: PatientInfoFragmentBinding? = null


    private val binding get() = _binding!!
    private val PICK_IMAGE_REQUEST = 1


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = PatientInfoFragmentBinding.inflate(inflater, container, false)

        binding.apply {
            //     loginFieldsObservable = LoginFieldsObservable()
        }

        binding.editProfileImageButton.setOnClickListener {
            openImagePicker()
        }


        return binding.root

    }

    private fun openImagePicker() {
        val intent = Intent()
        intent.type = "image/*"
        intent.action = Intent.ACTION_GET_CONTENT
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE_REQUEST)
    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK && data != null && data.data != null) {
            val uri = data.data
            // Update the profile image with the selected image
          binding.  profileImageView.setImageURI(uri)
        }
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

    }


    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }

}