package com.codesroots.data.models.ui.images

import android.net.Uri

sealed class FileItem {
    data class XrayItem(val xray: Xray) : FileItem()
    data class UriItem(val uri: Uri) : FileItem()
}
