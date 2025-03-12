package com.codesroots.doctors.ui.splashscreen

import android.media.MediaPlayer
import android.net.Uri
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.SplashFragmentBinding

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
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
    private lateinit var videoUri: Uri

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = SplashFragmentBinding.inflate(inflater, container, false)
        videoUri = Uri.parse("android.resource://${requireContext().packageName}/${R.raw.intro}")

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupVideoView()

        navigateAfterDelay()
    }

    private fun setupVideoView() {
        binding.videoView.apply {
            setVideoURI(videoUri)
            setOnPreparedListener { mediaPlayer: MediaPlayer ->
                mediaPlayer.isLooping = false // Ensure the video loops
            }
            setOnCompletionListener {
                val navController = findNavController()

                // Ensure we are navigating from the correct fragment
                if (navController.currentDestination?.id == R.id.splashScreenFragment) {
                    val action = when {
                        prefUtil.getToken().isNullOrEmpty() -> {
                            if (prefUtil.isFirstTime()) {
                                prefUtil.isFirstTime(false)
                                R.id.action_splashScreenFragment_to_onBoardingFragment
                            } else {
                                R.id.action_splashScreenFragment_to_nextFragment
                            }
                        }
                        else -> R.id.action_splashScreenFragment_to_homeFragment
                    }

                    // Ensure the action exists before navigating
                    try {
                        navController.navigate(action)
                    } catch (e: IllegalArgumentException) {
                        Log.e("SplashScreenFragment", "Navigation error: ${e.message}")
                    }
                }
            }
            start() // Start playing the video
        }
    }

    private fun navigateAfterDelay() {
        val delayMillis = 5000L

        Handler(Looper.getMainLooper()).postDelayed({

        }, delayMillis)
    }

    override fun onPause() {
        super.onPause()
        binding.videoView.pause() // Pause the video when the fragment is paused
    }

    override fun onResume() {
        super.onResume()
        binding.videoView.start() // Resume the video when the fragment is resumed
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
