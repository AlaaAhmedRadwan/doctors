package com.codesroots.doctors.ui.myaccount.contactusfragment

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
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

        binding.call.setOnClickListener {
            makePhoneCall("+20 11 11101712")
        }
        return binding.root

    }


    fun makePhoneCall(number: String) : Boolean {
        try {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.setData(Uri.parse("tel:$number"))
            startActivity(intent)
            return true
        } catch (e: Exception) {
            Log.i("call",e.message.toString())
            e.printStackTrace()
            return false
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