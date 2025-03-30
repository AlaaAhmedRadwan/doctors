package com.codesroots.doctors.ui.labsfragment

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.PopupWindow
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.codesroots.data.models.request.images.delete.DeleteXrayRequest
import com.codesroots.data.models.response.images.delete.DeleteXrayResponse
import com.codesroots.data.models.response.labs.Labcat
import com.codesroots.data.models.response.labs.getlabs.Data
import com.codesroots.data.models.ui.images.LabsItem
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.LabsFragmentBinding
import com.codesroots.doctors.ui.imagesfragment.gallery.ImageGalleryFragment
import com.codesroots.doctors.ui.labsfragment.viewmodel.LabsIntent
import com.codesroots.doctors.ui.labsfragment.viewmodel.LabsViewModel
import kotlinx.coroutines.launch

class LabsFragment : BaseFragment(true) {
    private var _binding: LabsFragmentBinding? = null


    private val binding get() = _binding!!

    private lateinit var adapter: LabsAdapter
    private val viewModel: LabsViewModel by viewModels()
    private val fileItems = mutableListOf<LabsItem>()
    var lastDeletedPosition: Int ?= -1

    private lateinit var labsCatsAdapter: LabsCatsAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = LabsFragmentBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeUiState()
        getAllData()
        setupXrayCatsRecycle()
        binding.buttonAdd.setOnClickListener {
            showUploadBottomSheet()
        }

        binding.buttonAdd.setOnClickListener {
            showUploadBottomSheet()
        }


        binding.backIcon.setOnClickListener { findNavController().popBackStack() }
    }

    private fun showPopup(anchorView: View, fileItem: LabsItem,position: Int) {
        val inflater = LayoutInflater.from(requireActivity())
        val popupView = inflater.inflate(R.layout.popup_more_menu, null)

        val popupWindow = PopupWindow(
            popupView,
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT,
            true
        )

        val btnShare = popupView.findViewById<LinearLayout>(R.id.btnShare)
        val btnDelete = popupView.findViewById<LinearLayout>(R.id.btnDelete)

        btnShare.setOnClickListener {
            when (fileItem) {
                is LabsItem.XrayItem -> shareXray(fileItem.labs)
            }
            popupWindow.dismiss()
        }

        btnDelete.setOnClickListener {
            when (fileItem) {

                is LabsItem.XrayItem -> {
                    deleteXray(fileItem.labs,position)
                }
            }
            popupWindow.dismiss()
        }


        popupWindow.elevation = 10f
        popupWindow.showAsDropDown(anchorView, 0, 10)
    }
    private fun deleteXray(xray: Data, position: Int) {
        AlertDialog.Builder(requireContext())
            .setTitle("Delete X-ray")
            .setMessage("Are you sure you want to delete this X-ray?")
            .setPositiveButton("Yes") { _, _ ->
                lifecycleScope.launch {
                    try {
                        lastDeletedPosition = position // Store the position
                        viewModel.intentChannel.send(LabsIntent.DeleteLabsData(DeleteXrayRequest(xray._id!!)))
                    } catch (e: Exception) {
                        Toast.makeText(requireContext(), "Failed to send delete request", Toast.LENGTH_SHORT).show()
                    }
                }
            }
            .setNegativeButton("No", null)
            .show()
    }




    // Share file
    private fun shareFile(uri: Uri) {
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = requireContext().contentResolver.getType(uri)
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        startActivity(Intent.createChooser(shareIntent, "Share file via"))
    }

    // Delete file
    private fun deleteFile(fileItem: LabsItem.XrayItem) {
        fileItems.remove(fileItem)
        adapter.submitList(fileItems.toList())
        Toast.makeText(requireContext(), "File deleted", Toast.LENGTH_SHORT).show()
    }

    private fun showUploadBottomSheet() {
        val action = LabsFragmentDirections.actionLabsFragmentToAddXrayFragment()
        findNavController().navigate(
            action,
            NavOptions.Builder()
                .setEnterAnim(R.anim.slide_in_bottom)
                .setExitAnim(R.anim.slide_out_bottom)
                .setPopEnterAnim(R.anim.slide_in_bottom)
                .setPopExitAnim(R.anim.slide_out_bottom)
                .build()
        )

    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    onLoading(state.isLoading)
                    onFullScreenLoading(state.isLoadingFullScreen)
                    onMessageError(state.message)

                    handleError(state.userMessage?.errorEntity)?.let {
                        viewModel.intentChannel.send(LabsIntent.UserMessageShown)
                    }

                    observeLabsResponse(state.data,state.isLoadingFullScreen)
                    observeLabsCatsResponse(state.labCats)
                    state.deleteResponse?.let { observeDeleteXrayResponse(it) }
                }
            }
        }
    }

    private fun shareXray(xray: Data) {
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "X-ray Report")
            putExtra(Intent.EXTRA_TEXT, "Check this X-ray: ${xray.labsImages}") // Assuming `imageUrl` exists
        }
        startActivity(Intent.createChooser(shareIntent, "Share X-ray via"))
    }

    private fun observeLabsResponse(data: List<Data>?, isLoading: Boolean) {
        if (isLoading) {
            binding.recyclerViewFiles.isVisible = false
            binding.emptyView.isVisible = false
        } else {

            if (!data.isNullOrEmpty()) {
                val xrayItems = data.map { xray -> LabsItem.XrayItem(xray) }
                fileItems.clear()
                fileItems.addAll(xrayItems)

                Log.d("FilterDebug", "Updating Adapter with ${fileItems.size} items")

                adapter.submitList(ArrayList(fileItems))
                adapter.notifyDataSetChanged()

                // Show RecyclerView, Hide Empty View
                binding.recyclerViewFiles.isVisible = true
                binding.emptyView.isVisible = false
            } else {
                // Hide RecyclerView, Show Empty View **only if loading is complete**
                binding.recyclerViewFiles.isVisible = false
                binding.emptyView.isVisible = true

                Log.d("FilterDebug", "Filtered list is empty after loading, showing empty view.")
            }
        }

    }






    private fun observeLabsCatsResponse(data: List<Labcat?>?) {
        data?.let {
            if (it.isNotEmpty()) {
                binding.buttonAddRays.setOnClickListener {
                    showUploadBottomSheet()
                }

                labsCatsAdapter.submitList(data)


                view?.let { view ->
                }
            } else {
            }
        }
    }


    private fun observeDeleteXrayResponse(response: DeleteXrayResponse) {

        if (response.message.contains("X-Ray and associated images deleted successfully")) {
            lastDeletedPosition?.let { position ->
                adapter.removeItem(position)
                lastDeletedPosition = null // Reset after deletion
            }
        }
    }



    @SuppressLint("HardwareIds")
    private fun getAllData() {
        lifecycleScope.launch {
            viewModel.intentChannel.send(LabsIntent.GetLabs(prefUtil.getUserID().toString()))
            viewModel.intentChannel.send(LabsIntent.LabsCats)
        }
    }
    private fun setupXrayCatsRecycle() {
        labsCatsAdapter = LabsCatsAdapter { categoryId ->
            lifecycleScope.launch {
                viewModel.intentChannel.send(
                    LabsIntent.GetLabs(prefUtil.getUserID() ?: "", categoryId)
                )
            }
        }

        binding.recyclerViewFilterImages.layoutManager = LinearLayoutManager(
            context, LinearLayoutManager.HORIZONTAL, false
        )
        binding.recyclerViewFilterImages.adapter = labsCatsAdapter
    }


    private fun setupRecyclerView() {
        adapter = LabsAdapter(
            requireContext(),
            onItemClick = { item ->
                when (item) {
                    is LabsItem.XrayItem -> {
                        // Get only the images related to the clicked item
                        val imageList = item.labs.labsImages?.mapNotNull { it.photo } ?: emptyList()

                        // Find position of clicked image in its own list
                        val clickedImage = item.labs.labsImages?.firstOrNull()?.photo
                        val position = imageList.indexOf(clickedImage)

                        if (position != -1 && imageList.isNotEmpty()) { // Ensure position is valid
                            val fragment = ImageGalleryFragment.newInstance(imageList, position)
                            fragment.show((requireActivity()).supportFragmentManager, "ImageGallery")
                        }
                    }

                }
            }
            ,
            onShowPopup = { view, fileItem, position -> showPopup(view, fileItem , position) }
        )

        binding.recyclerViewFiles.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.recyclerViewFiles.adapter = adapter
    }



    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


