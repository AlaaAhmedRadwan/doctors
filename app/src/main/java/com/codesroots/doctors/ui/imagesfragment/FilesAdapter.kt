package com.codesroots.doctors.ui.imagesfragment

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat.startActivity
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.codesroots.data.models.ui.images.FileItem
import com.codesroots.data.models.ui.images.Xray
import com.codesroots.doctors.R


import com.codesroots.doctors.databinding.ItemFileBinding
import com.codesroots.doctors.databinding.ItemXrayBinding


class FilesAdapter(
    private val context: Context,
    private val onItemClick: (FileItem) -> Unit
) : ListAdapter<FileItem, RecyclerView.ViewHolder>(Companion) {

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
                XrayViewHolder(binding) { onItemClick(currentList[it]) }
            }
            R.layout.item_file -> {
                val binding = ItemFileBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                FileViewHolder(binding) { onItemClick(currentList[it]) }
            }
            else -> throw IllegalArgumentException("Invalid view type")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = getItem(position)) {
            is FileItem.XrayItem -> (holder as XrayViewHolder).bind(item.xray)
            is FileItem.UriItem -> (holder as FileViewHolder).bind(item.uri)
        }
    }

    inner class XrayViewHolder(
        private val binding: ItemXrayBinding,
        onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener { onItemClick(adapterPosition) }
        }

        fun bind(xray: Xray) {
            binding.xray = xray
            binding.executePendingBindings()
        }
    }

    inner class FileViewHolder(
        private val binding: ItemFileBinding,
        onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener { onItemClick(adapterPosition) }
        }

        fun bind(uri: Uri) {
            val fileType = context.contentResolver.getType(uri)
            binding.uri = uri
            binding.fileType = fileType
            binding.executePendingBindings()

            binding.imageViewFileIcon.setImageURI(null) // Reset image
            if (fileType != null && fileType.startsWith("image")) {
                binding.imageViewFileIcon.setImageURI(uri)
                binding.textViewFileName.text = "Image"
            } else if (fileType != null && fileType == "application/pdf") {
                binding.imageViewFileIcon.setImageResource(R.drawable.ic_pdf)
                binding.textViewFileName.text = "PDF"
            }
        }
    }
}
