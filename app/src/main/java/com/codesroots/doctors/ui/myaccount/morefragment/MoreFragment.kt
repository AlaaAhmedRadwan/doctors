package com.codesroots.doctors.ui.myaccount.morefragment

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.ProfileFragmentBinding
import com.codesroots.doctors.ui.home.viewmodel.HomeIntent
import com.codesroots.doctors.ui.home.viewmodel.HomeViewModel
import com.codesroots.doctors.util.image.bindImage
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream


/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class MoreFragment : BaseFragment(true) {

    private var _binding: ProfileFragmentBinding? = null

    private val viewModel: HomeViewModel by viewModels()

    private val binding get() = _binding!!

    private lateinit var navController: NavController

    private val pickImageLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val uri: Uri? = result.data?.data
                uri?.let {
                    viewModel.selectedImageUri = it // Save in ViewModel
                    binding.profileImageView.setImageURI(it)

                    val file = getFileFromUri(it) // Convert URI to File
                    uploadProfileImage(file) // Upload the file
                }
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = ProfileFragmentBinding.inflate(inflater, container, false)

        binding.apply {
            //     loginFieldsObservable = LoginFieldsObservable()
        }

        binding.profileImageView.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            pickImageLauncher.launch(intent) // Launch the image picker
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

    private fun getFileFromUri(uri: Uri): File {
        val inputStream =requireActivity(). contentResolver.openInputStream(uri)
        val file = File(requireActivity(). cacheDir, "profile_image.jpg")
        val outputStream = FileOutputStream(file)
        inputStream?.copyTo(outputStream)
        inputStream?.close()
        outputStream.close()
        return file
    }
    private fun uploadProfileImage(file: File) {
        val userId = prefUtil.getUserID() ?: "0"
        lifecycleScope.launch {
            viewModel.intentChannel.send(HomeIntent.ChangeProfileImage(userId, file))
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }
}