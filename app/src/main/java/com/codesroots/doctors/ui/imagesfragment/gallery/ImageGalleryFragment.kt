package com.codesroots.doctors.ui.imagesfragment.gallery

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.FragmentImageGalleryBinding

class ImageGalleryFragment : DialogFragment() {
    private lateinit var binding: FragmentImageGalleryBinding
    private lateinit var imageAdapter: ViewPagerAdapter
    private var imageList: List<String> = emptyList() // List of image URLs or URIs
    private var startPosition: Int = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentImageGalleryBinding.inflate(inflater, container, false)

        arguments?.let {
            imageList = it.getStringArrayList(ARG_IMAGES) ?: emptyList()
            startPosition = it.getInt(ARG_POSITION, 0)
        }

        imageAdapter = ViewPagerAdapter(requireContext(), imageList)

        binding.viewPager.adapter = imageAdapter


        binding.viewPager.apply {
            offscreenPageLimit = 1
            (getChildAt(0) as RecyclerView).apply {
                clipToPadding = false
                clipChildren = false
                setPadding(80, 0, 80, 0) // تحديد المساحة حول الصفحة لعرض جزء من الصورة التالية
            }

        }



        binding.viewPager.layoutDirection = View.LAYOUT_DIRECTION_RTL

        binding.viewPager.setCurrentItem(5, false)

        binding.closeButton.setOnClickListener { dismiss() }

        return binding.root
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setStyle(STYLE_NO_FRAME, android.R.style.Theme_Translucent_NoTitleBar)
    }

    companion object {
        private const val ARG_IMAGES = "images"
        private const val ARG_POSITION = "position"

        fun newInstance(images: List<String>, position: Int): ImageGalleryFragment {
            return ImageGalleryFragment().apply {
                arguments = Bundle().apply {
                    putStringArrayList(ARG_IMAGES, ArrayList(images))
                    putInt(ARG_POSITION, position)
                }
            }
        }
    }
    override fun onStart() {
        super.onStart()
        binding.viewPager.apply {
            setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        }
        dialog?.window?.apply {
            setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        }
    }

}
