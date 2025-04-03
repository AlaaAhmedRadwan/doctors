package com.codesroots.data.mapper.home.change_image

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.homereport.change_profile_image.ChangeProfileImageResponse

class ChangeProfileImageMapper : Mapper<ChangeProfileImageResponse, ChangeProfileImageResponse> {
    override fun map(input: ChangeProfileImageResponse): ChangeProfileImageResponse {
        return input ?: throw IllegalStateException("No xray found in response")
    }
}
