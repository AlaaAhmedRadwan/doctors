package com.codesroots.doctors.ui.imagesfragment

import AddMedicineReminderFragment
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.HomeFragmentBinding
import com.codesroots.doctors.databinding.ImagesFragmentBinding
import com.codesroots.doctors.databinding.MedicationsFragmentBinding

class ImagesFragment  : Fragment() {

    private var _binding: ImagesFragmentBinding? = null


    private val binding get() = _binding!!

    private val fileUris = mutableListOf<Uri>()
    private lateinit var adapter: FilesAdapter
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = ImagesFragmentBinding.inflate(inflater, container, false)

        binding.apply {
            buttonAddRays.setOnClickListener {
                openGalleryForFiles()
            }
        }


        setupRecyclerView()

        return binding.root

    }
    private val selectFilesLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.let { intent ->
                intent.data?.let { uri ->
                    fileUris.add(uri)
                    adapter.notifyItemInserted(fileUris.size - 1)
                }
                intent.clipData?.let { clipData ->
                    for (i in 0 until clipData.itemCount) {
                        fileUris.add(clipData.getItemAt(i).uri)
                        adapter.notifyItemInserted(fileUris.size - 1)
                    }
                }
            }
        }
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
        adapter = FilesAdapter(requireContext() ,fileUris)
        binding.recyclerViewFiles.layoutManager = GridLayoutManager(requireContext(),2)
        binding.recyclerViewFiles.adapter = adapter
    }


    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }

}