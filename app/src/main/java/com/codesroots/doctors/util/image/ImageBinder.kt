package com.codesroots.doctors.util.image

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.databinding.BindingAdapter
import androidx.fragment.app.FragmentManager
import androidx.viewpager.widget.ViewPager
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.bumptech.glide.request.RequestOptions
import com.codesroots.doctors.R
import java.text.DecimalFormat

import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*


@BindingAdapter("imageUrl")
fun bindImage(imgView: ImageView, imgUrl: String?) {
    imgUrl?.let {
        if (it.isNotEmpty()) {
            try {
                imgView.clipToOutline = true
                Glide.with(imgView.context)
                .load("https://imake-app.com:4001/$imgUrl")
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .apply(
                        RequestOptions()
                            .placeholder(R.drawable.loading_animation)
                            .error(R.drawable.loading_animation)
                    )
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .into(imgView)
            } catch (e: Exception) {
            }
        } else imgView.setImageResource(R.mipmap.ic_launcher)
    }
}

@BindingAdapter("android:visibility")
fun setVisibility(view: View, value: Int) {
    view.visibility = if (value == 1) View.VISIBLE else View.GONE
}
@BindingAdapter("formattedDouble")
fun bindFormattedDouble(textView: TextView, value: Double?) {
    value?.let {
        val decimalFormat = DecimalFormat("#.##")
        textView.text = decimalFormat.format(it)
    } ?: run {
        textView.text = ""
    }
}

@BindingAdapter("formattedDate")
fun bindFormattedDate(textView: TextView, dateStr: String?) {
    dateStr?.let {
        val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
        inputFormat.timeZone = TimeZone.getTimeZone("UTC") // Ensure the input is parsed as UTC
        val outputFormat = SimpleDateFormat("MM/dd/yyyy", Locale.getDefault())
        try {
            val date = inputFormat.parse(dateStr)
            textView.text = outputFormat.format(date)
        } catch (e: ParseException) {
            e.printStackTrace()
            textView.text = dateStr // Fallback to the original string in case of error
        }
    } ?: run {
        textView.text = "" // Handle null case
    }
}
@BindingAdapter("imageUrlFull")
fun bindImageFull(imgView: ImageView, imgUrl: String?) {
    imgUrl?.let {
        if (imgUrl.isNotEmpty()) {
            try {
                imgView.clipToOutline = true
                Glide.with(imgView.context)
                    .load(imgUrl)
                    .apply(
                        RequestOptions()
                            .placeholder(R.drawable.loading_animation)
                            .error(R.mipmap.ic_launcher_foreground)
                    )
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .into(imgView)
            } catch (e: Exception) {
            }
        }
    }
}


