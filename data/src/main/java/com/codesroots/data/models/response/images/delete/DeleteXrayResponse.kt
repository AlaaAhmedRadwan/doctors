package com.codesroots.data.models.response.images.delete

import com.google.gson.annotations.SerializedName

data class DeleteXrayResponse(
    @SerializedName("message") val message: String
)