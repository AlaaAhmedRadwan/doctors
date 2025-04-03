package com.codesroots.doctors.ui.myaccount.morefragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.ProfileFragmentBinding
import com.codesroots.doctors.util.image.bindImage


/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class MoreFragment : BaseFragment(false) {

    private var _binding: ProfileFragmentBinding? = null


    private val binding get() = _binding!!

    private lateinit var navController: NavController

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = ProfileFragmentBinding.inflate(inflater, container, false)

        binding.apply {
            //     loginFieldsObservable = LoginFieldsObservable()
        }


        binding.aboutAppLayout.setOnClickListener {
            findNavController().navigate(R.id.action_more_to_about_app)
        }
        binding.contactUsLayout.setOnClickListener {
            findNavController().navigate(R.id.action_more_to_contact_us)
        }
        binding.patientInfoLayout.setOnClickListener {
            findNavController().navigate(R.id.action_more_to_patient)
        }

        binding.labsLayout.setOnClickListener {
            findNavController().navigate(R.id.action_more_to_labs)
        }

        binding.imagesLayout.setOnClickListener {
            findNavController().navigate(R.id.action_more_to_images)
        }
        binding.reportsLayout.setOnClickListener {
            findNavController().navigate(R.id.action_more_to_reports)
        }
        binding.logOutBtn.setOnClickListener {
            prefUtil.setToken("")
            findNavController().navigate(R.id.action_more_to_login)
        }
      bindImage(binding.profileImageView,prefUtil.getUserPhoto())
        binding.name.text = prefUtil.getUserName()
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