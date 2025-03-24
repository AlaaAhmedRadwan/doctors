package com.codesroots.data.models.request.images.delete

import com.google.gson.annotations.SerializedName

data class DeleteXrayRequest(
    @SerializedName("id") val id: String
)