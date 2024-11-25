package com.codesroots.doctors.ui.imagesfragment

import android.Manifest
import android.app.Activity
import android.content.ContentValues
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavDirections
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseBottomSheetFragment
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.base.IBaseFragment
import com.codesroots.doctors.databinding.FragmentUploadImageBinding
import com.codesroots.doctors.ui.imagesfragment.viewmodel.ImagesIntent
import com.codesroots.doctors.ui.imagesfragment.viewmodel.ImagesViewModel
import com.codesroots.doctors.util.FileUtils
import com.codesroots.doctors.util.loading.LoadingType
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.snackbar.Snackbar


import com.google.android.material.textfield.TextInputLayout
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.io.File
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject


@AndroidEntryPoint
class UploadBottomSheetFragment constructor() : BaseBottomSheetFragment(true) {
    private var _binding: FragmentUploadImageBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ImagesViewModel by viewModels()
    private val newUris = mutableListOf<Uri>() // Declare newUris as a member variable
    private var photoUri: Uri? = null
    private val selectFilesLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                result.data?.let { intent ->
                    handleSelectedFiles(intent)
                }
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUploadImageBinding.inflate(inflater, container, false)

        binding.buttonTakePhoto.setOnClickListener {
            checkCameraPermission()
        }

        binding.buttonChooseFile.setOnClickListener {
            openGalleryForFiles()
        }
        binding.dismissBtn.setOnClickListener {
            dismiss()
        }

        binding.buttonAdd.setOnClickListener {
            handleAddButtonClick()
        }
        observeUiState()
        return binding.root
    }

    private fun openGalleryForFiles() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            type = "*/*"
            putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("image/*", "application/pdf"))
            putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true)
        }
        selectFilesLauncher.launch(intent)
    }

    private val takePhotoLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                photoUri?.let {
                    newUris.add(it)
                    Log.d("UploadBottomSheetFragment", "Photo URI: $it")
                }
            } else {
                // Handle cancellation
                photoUri = null
            }
        }

    private fun handleSelectedFiles(intent: Intent) {
        newUris.clear() // Clear previous URIs

        // Handle single URI
        intent.data?.let { uri ->
            newUris.add(uri)
        }

        // Handle multiple URIs
        intent.clipData?.let { clipData ->
            for (i in 0 until clipData.itemCount) {
                clipData.getItemAt(i).uri?.let { uri ->
                    newUris.add(uri)
                }
            }
        }

        // Debug logging
        Log.d("UploadBottomSheetFragment", "Selected URIs: $newUris")
    }

    private fun handleAddButtonClick() {
        val imageName = binding.textInputImageName.text.toString().trim()
        if (imageName.isEmpty()) {
            Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        // Convert URIs to files
        val photoFiles = newUris.mapNotNull { uri ->
            val file = FileUtils.uriToFile(requireContext(), uri)
            if (file != null && file.exists()) {
                file
            } else {
                // Log and show invalid file path
                Log.e("UploadBottomSheetFragment", "Invalid file path from URI: $uri")
                Toast.makeText(requireContext(), "Invalid file path: $uri", Toast.LENGTH_SHORT)
                    .show()
                null
            }
        }
        if (photoFiles.isNotEmpty()) {
            viewModel.uploadImages("65327a67bdf268f7e2363be7", imageName, photoFiles)

        } else {
            Toast.makeText(
                requireContext(),
                "No valid files selected for upload",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect {
                    BaseFragment(false).onFullScreenLoading(it.isLoadingFullScreen)
                    BaseFragment(false).onMessageError(it.message)
                    BaseFragment(false).handleError(it.userMessage?.errorEntity)?.let {
                        lifecycleScope.launch {
                            viewModel.intentChannel.send(ImagesIntent.UserMessageShown)
                        }
                    }

                    observeUploadImagesResponse(it.uploadData)
                }
            }
        }
    }

    private fun openCamera() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        if (intent.resolveActivity(requireActivity().packageManager) != null) {
            try {
                val photoFile = createImageFile()
                photoFile?.also {
                    photoUri = FileProvider.getUriForFile(
                        requireContext(),
                        "com.codesroots.doctors.fileprovider",
                        it
                    )
                    intent.putExtra(MediaStore.EXTRA_OUTPUT, photoUri)
                    takePhotoLauncher.launch(intent)
                }
            } catch (ex: IOException) {
                Toast.makeText(
                    requireContext(),
                    "Error occurred while creating the file",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    @Throws(IOException::class)
    private fun createImageFile(): File {
        val timeStamp: String = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date())
        val storageDir: File? = requireContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES)
        return File.createTempFile(
            "JPEG_${timeStamp}_",
            ".jpg",
            storageDir
        ).apply {
            // Save a file: path for use with ACTION_VIEW intents
            currentPhotoPath = absolutePath
        }
    }

    private fun checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.CAMERA
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            // Permission is not granted
            // Request the permission
            ActivityCompat.requestPermissions(
                requireActivity(),
                arrayOf(Manifest.permission.CAMERA),
                100
            )
        } else {
            // Permission has already been granted
            // Proceed with your camera operation
            openCamera()
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        if (requestCode == 100) {
            // If request is cancelled, the result arrays are empty.
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Permission granted
                openCamera()
            } else {
                // Permission denied
                // Handle the case where the user denies the permission
                Toast.makeText(
                    requireContext(),
                    "Camera permission is required to take a photo",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun observeUploadImagesResponse(data: com.codesroots.data.models.response.images.upload.Xray?) {
        data?.let {
            if (it.id != null) {
                dismiss()
                view?.let { view ->

                    Snackbar.make(view, "Data loaded successfully", Snackbar.LENGTH_LONG).show()
                }
            } else {
                Toast.makeText(requireContext(), "No data available", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val REQUEST_CAMERA_PERMISSION = 1001
        private var currentPhotoPath: String? = null
    }

}
