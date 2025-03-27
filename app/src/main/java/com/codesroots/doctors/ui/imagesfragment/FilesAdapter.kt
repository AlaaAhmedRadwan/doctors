package com.codesroots.doctors.ui.imagesfragment

import android.content.Context
import android.net.Uri
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.codesroots.data.models.response.images.xray.Data
import com.codesroots.data.models.ui.images.FileItem
import com.codesroots.doctors.R


import com.codesroots.doctors.databinding.ItemFileBinding
import com.codesroots.doctors.databinding.ItemXrayBinding

class FilesAdapter(
    private val context: Context,
    private val onItemClick: (FileItem) -> Unit,
    private val onShowPopup: (View, FileItem,Int) -> Unit,
) : ListAdapter<FileItem, RecyclerView.ViewHolder>(Companion) {
    private var originalList = listOf<FileItem>()
    companion object : DiffUtil.ItemCallback<FileItem>() {
        override fun areItemsTheSame(oldItem: FileItem, newItem: FileItem): Boolean {
            return when {
                oldItem is FileItem.XrayItem && newItem is FileItem.XrayItem -> oldItem.xray.id == newItem.xray.id
                oldItem is FileItem.UriItem && newItem is FileItem.UriItem -> oldItem.uri == newItem.uri
                else -> false
            }
        }

        override fun areContentsTheSame(oldItem: FileItem, newItem: FileItem): Boolean {
            return oldItem == newItem
        }
    }

    fun removeItem(position: Int) {
        val currentList = currentList.toMutableList()
        if (position in currentList.indices) {
            currentList.removeAt(position)
            submitList(currentList)
        }
    }

    override fun getItemViewType(position: Int): Int {
        return when (getItem(position)) {
            is FileItem.XrayItem -> R.layout.item_xray
            is FileItem.UriItem -> R.layout.item_file
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            R.layout.item_xray -> {
                val binding = ItemXrayBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                XrayViewHolder(binding)
            }
            R.layout.item_file -> {
                val binding = ItemFileBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                FileViewHolder(binding)
            }
            else -> throw IllegalArgumentException("Invalid view type")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = getItem(position)) {
            is FileItem.XrayItem -> (holder as XrayViewHolder).bind(item)
            is FileItem.UriItem -> (holder as FileViewHolder).bind(item)
        }
    }

    inner class XrayViewHolder(
        private val binding: ItemXrayBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.imageViewFileIcon.setOnClickListener {
                val item = getItem(adapterPosition)
                if (item is FileItem.XrayItem) {
                    onItemClick(item)
                }
            }
            binding.moreLayout.setOnClickListener {
                onShowPopup(binding.root, getItem(adapterPosition),adapterPosition)
            }
        }

        fun bind(item: FileItem.XrayItem) {
            binding.xray = item.xray
            binding.executePendingBindings()
        }
    }

    inner class FileViewHolder(
        private val binding: ItemFileBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.imageViewFileIcon.setOnClickListener {
                val item = getItem(adapterPosition)
                if (item is FileItem.UriItem) {
                    onItemClick(item)
                }
            }
            binding.moreLayout.setOnClickListener {
                onShowPopup(binding.root, getItem(adapterPosition),adapterPosition)
            }
        }

        fun bind(item: FileItem.UriItem) {
            val uri = item.uri
            val fileType = context.contentResolver.getType(uri)
            binding.uri = uri
            binding.fileType = fileType
            binding.executePendingBindings()

            if (fileType != null && fileType.startsWith("image")) {
                Glide.with(context)
                    .load(uri)
                    .into(binding.imageViewFileIcon)
                binding.textViewFileName.text = "Image"
            } else if (fileType != null && fileType == "application/pdf") {
                binding.imageViewFileIcon.setImageResource(R.drawable.ic_pdf)
                binding.textViewFileName.text = "PDF"
            }
        }

    }

}
