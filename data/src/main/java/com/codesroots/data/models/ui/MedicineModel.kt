package com.codesroots.data.models.ui
import android.os.Parcelable
import kotlinx.parcelize.Parcelize
@Parcelize
data class MedicineModel(
    val alarm: String?,
    val notes: String?,
    val name: String?,
    val duration: Int?,
    val id: String?,
    val photo: String?,
    val lastalarmdate: String?,  // If Any? is used, ensure it's a Parcelable type; otherwise, consider a specific type.
    val took: String?             // Same as above.
) : Parcelable