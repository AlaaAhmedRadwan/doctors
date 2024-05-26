package com.codesroots.doctors.ui.notificationsfragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.codesroots.doctors.R
import com.codesroots.doctors.base.BaseFragment
import com.codesroots.doctors.databinding.FragmentAboutAppBinding
import com.codesroots.doctors.databinding.HomeFragmentBinding
import com.codesroots.doctors.databinding.NotificationsFragmentBinding
import com.codesroots.doctors.util.autoCleared

class NotificationFragment : BaseFragment(true) {
    private var binding: NotificationsFragmentBinding by autoCleared()
 //   private val viewModel: AccountViewModel by activityViewModels()
    private lateinit var notificationAdapter: NotificationAdapter
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment
        binding = NotificationsFragmentBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAdapter()
       // observeUiState()

        binding.backButton.setOnClickListener { findNavController().popBackStack() }
    }

    private fun setupAdapter() {
        notificationAdapter = NotificationAdapter { }
        binding.notificationRecyclerView.adapter = notificationAdapter
    }

//    private fun observeUiState() {
//        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
//            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
//                viewModel.uiState
//                    .collect {
//                        onLoading(it.isLoading)
//                        onFullScreenLoading(it.isLoadingFullScreen)
//                        onMessageError(it.userMessage?.message)
//                        handleError(it.userMessage?.errorEntity, onAccessDenied = {
//                            onAccessDenied()
//                        })?.let {
//                            lifecycleScope.launch {
//                                viewModel.intentChannel.send(AccountIntent.UserMessageShown)
//                            }
//                        }
//                        observeNotifications(it.notifications)
//                    }
//            }
//        }
//    }

//    private fun observeNotifications(notifications: List<Notification?>?) {
//        notifications?.let {
//            binding.isEmpty = it.isEmpty()
//            notificationAdapter.submitList(it)
//        }
//    }

}