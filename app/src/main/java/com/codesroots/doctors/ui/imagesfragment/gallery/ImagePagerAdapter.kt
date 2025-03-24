package com.codesroots.doctors.ui.imagesfragment.gallery

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.ItemGalleryImageBinding
import com.codesroots.doctors.util.image.bindImage
import jp.wasabeef.glide.transformations.BlurTransformation

class ViewPagerAdapter(
    private val context: Context,
    private val images: List<String>
) : RecyclerView.Adapter<ViewPagerAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val backgroundImageView: ImageView = itemView.findViewById(R.id.backgroundImageView)
        val foregroundImageView: ImageView = itemView.findViewById(R.id.foregroundImageView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_gallery_image, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val imageUrl = "https://imake-app.com:4001/${images.get(position)}"
        // Load blurred background image
        Glide.with(context)
            .load(imageUrl)
            .apply(RequestOptions.bitmapTransform(BlurTransformation(25, 3))) // Blur effect
            .into(holder.backgroundImageView)

        // Load sharp foreground image
        Glide.with(context)
            .load(imageUrl)
            .into(holder.foregroundImageView)
    }

    override fun getItemCount(): Int = images.size
}

