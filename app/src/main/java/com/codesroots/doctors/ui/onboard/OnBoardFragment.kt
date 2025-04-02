package com.codesroots.doctors.ui.onboard

import ImageSliderAdapter
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.viewpager2.widget.ViewPager2
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.OnboardFragmentBinding
import com.codesroots.doctors.ui.myaccount.auth.signup.SignUpFieldsObservable
import com.zhpan.indicator.enums.IndicatorSlideMode
import com.zhpan.indicator.enums.IndicatorStyle


/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class OnBoardFragment : BaseFragment(false) {
    private var _binding: OnboardFragmentBinding? = null

    private val binding get() = _binding!!
    private lateinit var viewPager: ViewPager2

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = OnboardFragmentBinding.inflate(inflater, container, false)
        viewPager = binding.viewPager

        // Sample images
        val imageList = listOf(
            R.drawable.onboardbg1,
            R.drawable.board2,
            R.drawable.board3,
            R.drawable.board4,
            R.drawable.board6
        )

        val dashList = listOf(
            R.drawable.dash1,
            R.drawable.dash2,
            R.drawable.dash2,
            R.drawable.dash2,
            R.drawable.dash3
        )
        val titleList = listOf(
            requireActivity().getString(R.string.board_title1),
            requireActivity().getString(R.string.board_title2),
            requireActivity().getString(R.string.board_title3),
            requireActivity().getString(R.string.board_title4),
            requireActivity().getString(R.string.board_title5)
        )

        val textList = listOf(
            requireActivity().getString(R.string.board_text1),
            requireActivity().getString(R.string.board_text2),
            requireActivity().getString(R.string.board_text2),
            requireActivity().getString(R.string.board_text2),
            requireActivity().getString(R.string.board_text3)
        )

        val buttonList = listOf(
            requireActivity().getString(R.string.next),
            requireActivity().getString(R.string.next),
            requireActivity().getString(R.string.next),
            requireActivity().getString(R.string.next),
            requireActivity().getString(R.string.start)
        )

        // Set up ViewPager2 with adapter
        val adapter = ImageSliderAdapter(onItemClick = {
            if (it > 3){
                findNavController().navigate(R.id.action_OnBoardFragment_to_Login)
            }else {
                viewPager.currentItem++
            }

        },imageList, dashList, titleList,textList,buttonList)


        viewPager.adapter = adapter

        binding.apply {
            //     loginFieldsObservable = LoginFieldsObservable()
        }

        binding.indicatorView.apply {
            setSliderColor(context.getColor(R.color.slidder), context.getColor(R.color.primary_color))
            setSliderWidth(resources.getDimension(R.dimen.dp_10))
            setSliderHeight(resources.getDimension(R.dimen.dp_5))
            setSlideMode(IndicatorSlideMode.WORM)
            setIndicatorStyle(IndicatorStyle.DASH)
            setPageSize(binding.viewPager!!.adapter!!.itemCount)
            setupWithViewPager(binding.viewPager)

        }


        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.apply {
            signupFieldsObservable = SignUpFieldsObservable()
        }


    }


    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }
}