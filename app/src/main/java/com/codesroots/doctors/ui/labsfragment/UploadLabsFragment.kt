package com.codesroots.doctors.ui.labsfragment

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.content.ContentValues
import android.content.Context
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
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ImageView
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
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.images.category.ImagesCategoryResponse
import com.codesroots.data.models.response.images.category.ImagesCategoryResponseX
import com.codesroots.data.models.response.images.category.Raycat
import com.codesroots.data.models.response.labs.Labcat
import com.codesroots.data.models.response.labs.LabsCategoriesResponse
import com.codesroots.data.models.response.labs.upload.UploadFilesResponse
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseBottomSheetFragment
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.base.IBaseFragment
import com.codesroots.doctors.databinding.FragmentUploadImageBinding
import com.codesroots.doctors.ui.imagesfragment.viewmodel.ImagesIntent
import com.codesroots.doctors.ui.imagesfragment.viewmodel.ImagesViewModel
import com.codesroots.doctors.ui.labsfragment.viewmodel.LabsIntent
import com.codesroots.doctors.ui.labsfragment.viewmodel.LabsViewModel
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
class UploadLabsFragment constructor() : BaseFragment(true) {
    private var _binding: FragmentUploadImageBinding? = null
    private val binding get() = _binding!!
    private val viewModel: LabsViewModel by viewModels()
    private val newUris = mutableListOf<Uri>() // Declare newUris as a member variable
    private var photoUri: Uri? = null
    private val selectedFiles = mutableListOf<Uri>()
    private lateinit var adapter: SelectedFilesAdapter
     private  var xrayCat : String ?= ""
    private val pickFilesLauncher =
        registerForActivityResult(ActivityResultContracts.OpenMultipleDocuments()) { uris ->
            if (uris.isNotEmpty()) {
                updateFileList(uris)
            }
        }

    private var xrayCatId: String? = null

    private fun observeXrayCatsResponse(data: List<Labcat?>?) {
        data?.let {
            if (it.isNotEmpty()) {
                // Create a mapping of category names to IDs
                val categoryMap = it.filterNotNull().associateBy({ it.name ?: "Unknown" }, { it.id ?: "" })
                val categories = categoryMap.keys.toList() // Extract category names

                val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, categories)
                binding.autoCompleteXrayCategory.setAdapter(adapter)

                // Ensure dropdown opens when clicking the field
                binding.autoCompleteXrayCategory.setOnClickListener {
                    binding.autoCompleteXrayCategory.showDropDown()
                }

                // Set the first item as the default selection
                if (categories.isNotEmpty()) {
                    binding.autoCompleteXrayCategory.setText(categories[0], false) // Set first item text
                    xrayCatId = categoryMap[categories[0]] // Set first item ID
                }

                // Handle selection and store the corresponding ID
                binding.autoCompleteXrayCategory.setOnItemClickListener { parent, _, position, _ ->
                    val selectedCategory = parent.getItemAtPosition(position).toString()
                    xrayCatId = categoryMap[selectedCategory] // Get corresponding ID

                    Toast.makeText(requireContext(), "Selected ID: $xrayCatId", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(requireContext(), "No data available", Toast.LENGTH_SHORT).show()
            }
        }
    }


    @SuppressLint("HardwareIds")
    private fun getXrayCatsData() {
        lifecycleScope.launch {
            viewModel.intentChannel.send(LabsIntent.LabsCats)
        }
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUploadImageBinding.inflate(inflater, container, false)
        getXrayCatsData()
        binding.buttonTakePhoto.setOnClickListener {
            checkCameraPermission()
        }

        binding.buttonChooseFileLayout.setOnClickListener {
            openGalleryForFiles()
        }
        binding.dismissBtn.setOnClickListener {
            findNavController().popBackStack()
        }
        // Handle selection
        binding.autoCompleteXrayCategory.setOnItemClickListener { parent, view, position, id ->
            val selectedCategory = parent.getItemAtPosition(position).toString()
             xrayCat = selectedCategory
        }

   binding.dropdownIcon.setOnClickListener {
            binding.autoCompleteXrayCategory.showDropDown()
        }


        binding.buttonAdd.setOnClickListener {
            handleAddButtonClick()
        }
        observeUiState()
        setupRecyclerView()
        return binding.root
    }

    private fun openGalleryForFiles() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            type = "*/*"
            putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("image/*"))
            putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true)
        }

        showUploadBottomSheet()
    }
    private fun showUploadBottomSheet() {
        pickFilesLauncher.launch(arrayOf("image/*"))//, "application/pdf"
    }

    fun updateFileList(newUris: List<Uri>) {
        selectedFiles.addAll(newUris)
        adapter.submitList(selectedFiles.toList()) // Update RecyclerView
    }
    private fun setupRecyclerView() {
        adapter = SelectedFilesAdapter(requireContext()) { uri ->
            selectedFiles.remove(uri)
            adapter.submitList(selectedFiles.toList()) // Refresh list
        }

        binding.recyclerViewFiles.layoutManager = LinearLayoutManager(requireContext(),  RecyclerView.HORIZONTAL, false)
        binding.recyclerViewFiles.adapter = adapter
    }




    private fun handleAddButtonClick() {
        val photoFiles = selectedFiles.mapNotNull { uri ->
            val file = FileUtils.uriToFile(requireContext(), uri)
            file?.takeIf { it.exists() } ?: run {
                Log.e("UploadBottomSheetFragment", "Invalid file path from URI: $uri")
                Toast.makeText(requireContext(), "Invalid file path: $uri", Toast.LENGTH_SHORT).show()
                null
            }
        }

        if (photoFiles.isNotEmpty()) {
            lifecycleScope.launch {
                viewModel.intentChannel.send(LabsIntent.LabsCats)
                viewModel.intentChannel.send(LabsIntent.UploadLabs(prefUtil.getUserID().toString(), xrayCatId!!,"","imageName", photoFiles))
            }
        } else {
            Toast.makeText(requireContext(), "No valid files selected for upload", Toast.LENGTH_SHORT).show()
        }
    }


    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect {
                    onLoading(it.isLoading)

                    onFullScreenLoading(it.isLoadingFullScreen)
                  onMessageError(it.message)
                  handleError(it.userMessage?.errorEntity)?.let {
                        lifecycleScope.launch {
                            viewModel.intentChannel.send(LabsIntent.UserMessageShown)
                        }
                    }

                    observeUploadImagesResponse(it.uploadData)
                    observeXrayCatsResponse(it.labCats)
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
//                    takePhotoLauncher.launch(intent)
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
    private fun observeUploadImagesResponse(data: UploadFilesResponse?) {
        data?.let {
            if (it.labcat!= null) {
                findNavController().popBackStack()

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


class SelectedFilesAdapter(
    private val context: Context,
    private val onRemove: (Uri) -> Unit
) : RecyclerView.Adapter<SelectedFilesAdapter.SelectedFileViewHolder>() {

    private val files = mutableListOf<Uri>()

    fun submitList(newList: List<Uri>) {
        files.clear()
        files.addAll(newList)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SelectedFileViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_selected_file, parent, false)
        return SelectedFileViewHolder(view)
    }

    override fun onBindViewHolder(holder: SelectedFileViewHolder, position: Int) {
        val uri = files[position]
        holder.bind(uri)
    }

    override fun getItemCount(): Int = files.size

    inner class SelectedFileViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val imageView: ImageView = view.findViewById(R.id.imageViewFileIcon)
        private val deleteButton: ImageView = view.findViewById(R.id.deleteFile)

        fun bind(uri: Uri) {
            val mimeType = context.contentResolver.getType(uri)
            if (mimeType?.startsWith("image") == true) {
                imageView.setImageURI(uri) // Show image
            } else {
                imageView.setImageResource(R.drawable.ic_pdf) // Show PDF icon
            }

            deleteButton.setOnClickListener {
                onRemove(uri)
            }
        }
    }
}
