package com.codesroots.doctors.ui.imagesfragment.viewmodel


sealed interface ImagesIntent {
    data object UserMessageShown : ImagesIntent
    data class Images(val id: String) : ImagesIntent
}