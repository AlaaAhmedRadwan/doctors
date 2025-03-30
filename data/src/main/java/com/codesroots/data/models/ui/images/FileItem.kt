package com.codesroots.data.models.ui.images

import android.net.Uri
import com.codesroots.data.models.response.images.xray.Data

sealed class FileItem {
    data class XrayItem(val xray: Data) : FileItem()
    data class UriItem(val uri: Uri) : FileItem()
}
sealed class LabsItem {
    data class XrayItem(val labs: com.codesroots.data.models.response.labs.getlabs.Data) : LabsItem()
}
