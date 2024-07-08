package com.codesroots.doctors.ui.imagesfragment

import AddMedicineReminderFragment
import android.annotation.SuppressLint
import android.app.Activity
import android.content.ContentValues
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.codesroots.data.models.ui.images.FileItem
import com.codesroots.data.models.ui.images.Xray
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.HomeFragmentBinding
import com.codesroots.doctors.databinding.ImagesFragmentBinding
import com.codesroots.doctors.databinding.MedicationsFragmentBinding
import com.codesroots.doctors.ui.imagesfragment.viewmodel.ImagesIntent
import com.codesroots.doctors.ui.imagesfragment.viewmodel.ImagesUiState
import com.codesroots.doctors.ui.imagesfragment.viewmodel.ImagesViewModel
import com.codesroots.doctors.ui.reportsfragment.ReportsIntent
import com.codesroots.doctors.util.FileUtils
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch
import java.io.File

class ImagesFragment : BaseFragment(true) {

    private var _binding: ImagesFragmentBinding? = null
    private val viewModel: ImagesViewModel by viewModels()

    private val binding get() = _binding!!

    private val fileItems = mutableListOf<FileItem>()
    private lateinit var adapter: FilesAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = ImagesFragmentBinding.inflate(inflater, container, false)

        binding.buttonAddRays.setOnClickListener {
            openGalleryForFiles()
        }

        setupRecyclerView()
        observeUiState()
        getAllData()


        return binding.root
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
                            viewModel.intentChannel.send(ImagesIntent.UserMessageShown)
                        }
                    }
                    Log.i(ContentValues.TAG, "observeUiState: ${it.message}")
                    observeImagesResponse(it.data)
                    observeUploadImagesResponse(it.uploadData)
                }
            }
        }
    }
    private fun observeImagesResponse(data: List<Xray>?) {
        data?.let {
            if (it.isNotEmpty()) {
                val xrayItems = it.map { xray -> FileItem.XrayItem(xray) }
                // Clear existing items to avoid duplication
                fileItems.clear()
                fileItems.addAll(xrayItems)
                adapter.submitList(fileItems.toList())
                view?.let { view ->
                    Snackbar.make(view, "Data loaded successfully", Snackbar.LENGTH_LONG).show()
                }
            } else {
                Toast.makeText(requireContext(), "No data available", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun observeUploadImagesResponse(data: com.codesroots.data.models.response.images.upload.Xray?) {
        data?.let {
            if (it.id != null) {

                view?.let { view ->
                    Snackbar.make(view, "Data loaded successfully", Snackbar.LENGTH_LONG).show()
                }
            } else {
                Toast.makeText(requireContext(), "No data available", Toast.LENGTH_SHORT).show()
            }
        }
    }

    @SuppressLint("HardwareIds")
    private fun getAllData() {
        lifecycleScope.launch {
            viewModel.intentChannel.send(ImagesIntent.Images("65327a67bdf268f7e2363be7"))

        }
    }


    private fun uploadImage(patient: String, name: String, photoFiles: List<File>) {
        lifecycleScope.launch {
            viewModel.intentChannel.send(ImagesIntent.UploadImages(patient, name, photoFiles))
        }
    }


    private val selectFilesLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.let { intent ->
                val newUris = mutableListOf<Uri>()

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
                Log.d("ImagesFragment", "Selected URIs: $newUris")

                // Update the file list in the RecyclerView
                updateFileList(newUris)

                // Convert URIs to files
                val photoFiles = newUris.mapNotNull { uri ->
                    val file = FileUtils.uriToFile(requireContext(), uri)
                    if (file != null && file.exists()) {
                        file
                    } else {
                        // Log and show invalid file path
                        Log.e("ImagesFragment", "Invalid file path from URI: $uri")
                        Toast.makeText(requireContext(), "Invalid file path: $uri", Toast.LENGTH_SHORT).show()
                        null
                    }
                }

                // Perform the upload with the list of files
                if (photoFiles.isNotEmpty()) {
                    viewModel.uploadImages("65327a67bdf268f7e2363be7", "hossam", photoFiles)
                } else {
                    Toast.makeText(requireContext(), "No valid files selected for upload", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }






    private fun updateFileList(newUris: List<Uri>) {
        Log.i("ImagesFragment", "Updating file list with ${newUris.size} new URIs")
        val currentUris = adapter.currentList.map { (it as? FileItem.UriItem)?.uri }
        Log.i("ImagesFragment", "Current URIs: $currentUris")
        val newItems = newUris
            .filterNot { uri -> currentUris.contains(uri) }
            .map { FileItem.UriItem(it) }
        val updatedList = adapter.currentList.toMutableList()
        updatedList.addAll(newItems)
        Log.i("ImagesFragment", "Updated list size: ${updatedList.size}")
        adapter.submitList(updatedList)
    }
    private fun openGalleryForFiles() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            type = "*/*"
            putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("image/*", "application/pdf"))
            putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true)
        }
        selectFilesLauncher.launch(intent)
    }

    private fun setupRecyclerView() {
        adapter = FilesAdapter(requireContext()) { item ->
            // Handle item click
            when (item) {
                is FileItem.XrayItem -> {
                    // Handle Xray item click
                }
                is FileItem.UriItem -> {
                    val uri = item.uri
                    val intent = Intent(Intent.ACTION_VIEW).apply {
                        setDataAndType(uri, requireContext().contentResolver.getType(uri))
                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    }
                    startActivity(intent)
                }
            }
        }
        binding.recyclerViewFiles.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.recyclerViewFiles.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
