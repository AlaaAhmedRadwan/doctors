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
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.doctors.R

class FilesAdapter(private val context: Context, private val fileUris: List<Uri>) : RecyclerView.Adapter<FilesAdapter.FileViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FileViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_file, parent, false)
        return FileViewHolder(view)
    }

    override fun onBindViewHolder(holder: FileViewHolder, position: Int) {
        val uri = fileUris[position]
        val fileType = context.contentResolver.getType(uri)

        if (fileType != null && fileType.startsWith("image")) {
            // Display image thumbnail
            holder.fileIcon.setImageURI(uri)
            holder.fileName.text = "Image"
        } else if (fileType != null && fileType == "application/pdf") {
            // Display PDF icon
            holder.fileIcon.setImageResource(R.drawable.ic_pdf)
            holder.fileName.text = "PDF"
        }

        holder.itemView.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, fileType)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            startActivity(context, intent, null)
        }
    }

    override fun getItemCount(): Int = fileUris.size

    inner class FileViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val fileIcon: ImageView = itemView.findViewById(R.id.imageViewFileIcon)
        val fileName: TextView = itemView.findViewById(R.id.textViewFileName)
    }
}
