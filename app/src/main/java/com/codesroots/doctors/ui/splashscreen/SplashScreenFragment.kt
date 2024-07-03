package com.codesroots.doctors.ui.splashscreen

import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.SplashFragmentBinding

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.codesroots.core.local.SharedPrefEncryptionUtil
import com.codesroots.doctors.base.BaseFragment
import javax.inject.Inject


class SplashScreenFragment : BaseFragment(false) {

    private var _binding: SplashFragmentBinding? = null
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = SplashFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if (prefUtil.getToken().isNullOrEmpty()) {
            Handler(Looper.getMainLooper()).postDelayed({
                if (prefUtil.isFirstTime()) {
                    prefUtil.isFirstTime(false)
                    findNavController().navigate(R.id.action_splashScreenFragment_to_onBoardingFragment)
                } else
                    findNavController().navigate(R.id.action_splashScreenFragment_to_nextFragment)
            }, 3000) // 3000 milliseconds delay
        } else {
            Handler(Looper.getMainLooper()).postDelayed({
                findNavController().navigate(R.id.action_splashScreenFragment_to_homeFragment)
            }, 3000)
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
