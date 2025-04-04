package com.codesroots.doctors.util.image

import android.net.Uri
import android.view.View
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.core.content.ContextCompat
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
@BindingAdapter("imageUrl", "selectedUri", requireAll = false)
fun loadImage(view: ImageView, url: String?, selectedUri: Uri?) {
    if (selectedUri != null) {
        view.setImageURI(selectedUri)
    } else if (!url.isNullOrEmpty()) {
        Glide.with(view.context)
            .load(url)
            .placeholder(R.drawable.img_test_user)
            .into(view)
    } else {
        view.setImageResource(R.drawable.img_test_user)
    }
}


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
@BindingAdapter("setTextColorByValue")
fun setTextColorByValue(textView: TextView, value: Double?) {
    value?.let {
        val color = when {
            it > 0 -> ContextCompat.getColor(textView.context, R.color.orange)  // Green for positive
            it < 0 -> ContextCompat.getColor(textView.context, R.color.red)    // Red for negative
            else -> ContextCompat.getColor(textView.context, R.color.green)   // Orange for zero
        }
        textView.setTextColor(color)
    }
}
@BindingAdapter("intToString")
fun setIntToString(view: TextView, value: Int?) {
    view.text = value?.toString() ?: "N/A" // Default text when null
}
    @BindingAdapter("doubleToString")
    fun setDoubleToString(view: TextView, value: Double?) {
        value?.let {
            view.text = String.format("%.2f", it) // يعرض برقمين عشريين فقط
        } ?: run {
            view.text = "N/A"
        }

}
    @BindingAdapter("setArrowIcon")
    fun setArrowIcon(view: ImageView, value: Double?) {
        if (value != null) {
            view.setImageResource(if (value > 0) R.drawable.arrow_rise else if (value < 0) R.drawable.arrow_down else R.drawable.arrow_zero)
        } else {
            view.setImageResource(R.drawable.arrow_zero) // Optional: Handle null case
        }
    }
@BindingAdapter("app:progress")
fun setProgress(progressBar: ProgressBar, value: Double?) {
    progressBar.progress = value?.let { Math.round(it).toInt() } ?: 0
}


