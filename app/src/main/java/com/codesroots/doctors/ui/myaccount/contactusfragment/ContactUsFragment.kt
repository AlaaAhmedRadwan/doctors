package com.codesroots.doctors.ui.myaccount.contactusfragment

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

class ContactUsFragment :Fragment(){
    private var _binding: ContactUsFragmentBinding? = null


    private val binding get() = _binding!!

    private lateinit var navController: NavController

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = ContactUsFragmentBinding.inflate(inflater, container, false)

        binding.apply {
            //     loginFieldsObservable = LoginFieldsObservable()
        }


        binding.backButton.setOnClickListener {
            findNavController().navigateUp()
        }

        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

    }


    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }

}