package com.codesroots.doctors.ui.home

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.codesroots.data.models.response.homereport.HomeReportResponse
import com.codesroots.data.models.response.homereport.UserInfoModel
import com.codesroots.data.models.response.homereport.change_profile_image.ChangeProfileImageResponse
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.HomeFragmentBinding
import com.codesroots.doctors.ui.home.viewmodel.HomeIntent
import com.codesroots.doctors.ui.home.viewmodel.HomeViewModel
import com.codesroots.doctors.util.image.bindImage
import com.codesroots.doctors.util.image.loadImage
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream

class HomeFragment : BaseFragment(true) {

    private var _binding: HomeFragmentBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeViewModel by viewModels()

    private val pickImageLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val uri: Uri? = result.data?.data
                uri?.let {
                    viewModel.selectedImageUri = it // Save in ViewModel
                    binding.userImage.setImageURI(it)

                    val file = getFileFromUri(it) // Convert URI to File
                    uploadProfileImage(file) // Upload the file
                }
            }
        }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = HomeFragmentBinding.inflate(inflater, container, false)

        // Restore selected image URI if available


        setupUI()
        binding.editProfileImage.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            pickImageLauncher.launch(intent) // Launch the image picker
        }

        // Example to reset to Step 1


        return binding.root
    }


    private fun setupUI() {
        binding.apply {
            notifications.setOnClickListener { navigateTo(R.id.action_home_to_notifications) }
            cardViewVitals.setOnClickListener { navigateTo(R.id.action_home_to_reports) }
            cardViewMedications.setOnClickListener { navigateTo(R.id.action_home_to_medication) }
            cardViewImages.setOnClickListener { navigateTo(R.id.action_home_to_images) }
            //  cardViewAppointments.setOnClickListener { navigateTo(R.id.aaction_home_to_appointments) }
            cardViewLabs.setOnClickListener { navigateTo(R.id.action_home_to_labs) }
            cardViewReports.setOnClickListener { navigateTo(R.id.action_home_to_vitals) }
            cardView.setOnClickListener { navigateTo(R.id.action_home_to_patient_info) }
            bpLayout.setOnClickListener { navigateTo(R.id.action_home_to_vitals) }
            hrLayout.setOnClickListener { navigateTo(R.id.action_home_to_vitals) }
            wtLayout.setOnClickListener { navigateTo(R.id.action_home_to_vitals) }
            rbsLayout.setOnClickListener { navigateTo(R.id.action_home_to_vitals) }
            fbLayout.setOnClickListener { navigateTo(R.id.action_home_to_vitals) }
            satsLayout.setOnClickListener { navigateTo(R.id.action_home_to_vitals) }

        }
    }

    private fun navigateTo(actionId: Int) {
        findNavController().navigate(actionId)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        getAllData()
        observeUiState()
    }

    private fun getAllData() {
        lifecycleScope.launch {
            viewModel.intentChannel.send(HomeIntent.HomeReports(prefUtil.getUserID() ?: "0"))
            viewModel.intentChannel.send(HomeIntent.UserInfo(prefUtil.getUserID() ?: "0"))

        }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewModel.uiState.collect { state ->
                when {
                    state.isLoadingFullScreen -> {
                        onFullScreenLoading(true)
                    }

                    state.isLoading -> {
                        onLoading(true)
                    }

                    state.message != null -> {
                        onMessageError(state.message)
                        onFullScreenLoading(false)
                        onLoading(false)
                    }

                    state.userInfoData != null && state.data != null -> {
                        // Both userInfoData and data exist, so display them together
                        observeUserInfoResponse(state.userInfoData)
                        observeReportsResponse(state.data)
                        onFullScreenLoading(false)
                        onLoading(false)
                    }

                    state.data != null -> {
                        observeReportsResponse(state.data)
                        onFullScreenLoading(false)
                        onLoading(false)
                    }

                    state.changeUserImage != null -> {
                        observeUploadPhotoResponse(state.changeUserImage)
                    }

                    state.userMessage?.errorEntity != null -> {
                        handleError(state.userMessage.errorEntity)?.let {
                            lifecycleScope.launch {
                                viewModel.intentChannel.send(HomeIntent.UserMessageShown)
                            }
                        }
                        onFullScreenLoading(false)
                        onLoading(false)
                    }

                    else -> {
                        onFullScreenLoading(false)
                        onLoading(false)
                    }
                }
            }
        }
    }


    private fun observeReportsResponse(data: HomeReportResponse?) {
        data?.let {
            binding.homeReportsData = data.data


        } ?: run {
            showToast("Failed to load reports data")
        }
    }

    private fun observeUploadPhotoResponse(data: ChangeProfileImageResponse?) {
        data?.let {

        } ?: run {
            showToast("Failed to load reports data")
        }
    }


    private fun observeUserInfoResponse(data: List<UserInfoModel>?) {
        data?.firstOrNull()?.let {
            binding.userInfoData = it
            binding.gender.text = it.gender + " " + ","
            binding.username.text = resources.getString(R.string.welcome_user) + " " + it.first_name
            binding.textView10.text = resources.getString(R.string.Dx) + " " + it.first_diagnosis!!.name
            binding.age.text = it.age + " " + resources.getString(R.string.age)
            prefUtil.setUserPhoto(it.photo)
            prefUtil.setUserName(it.first_name + " " + it.last_name)

            // If user has selected a new image, keep showing it instead of backend photo
            if (viewModel.selectedImageUri != null) {
                loadImage(binding.userImage, it.photo, viewModel.selectedImageUri)

            } else {
                bindImage(binding.userImage, it.photo)
            }
        } ?: run {
            showToast("Failed to load user info data")
        }
    }


    private fun getFileFromUri(uri: Uri): File {
        val inputStream = requireActivity().contentResolver.openInputStream(uri)
        val file = File(requireActivity().cacheDir, "profile_image.jpg")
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

    private fun showToast(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
