package com.codesroots.doctors.ui.imagesfragment.viewmodel

import java.io.File


sealed interface ImagesIntent {
    data object UserMessageShown : ImagesIntent
    data class Images(val id: String) : ImagesIntent
    data class UploadImages(val patient: String, val name: String, val photoFile: List<File>) : ImagesIntent

}