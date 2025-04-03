package com.codesroots.data.models.request.home.userinfo

import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.doctordetails.GetDoctorsRequest

data class GetUserInfoRequest(val id: String) {
    fun buildRequestBody(): GraphqlRequest<GetUserInfoRequest> {
        val query = """
        {
            users(id_Eq:  "$id" address_orderBy: "1") {
                first_name
                last_name
                photo
                email
                mobile
                photo
                biography
                gender
                nationalId
                address
                age
                first_diagnosis { name }
            }
        }
        """.trimIndent()

        return GraphqlRequest(query, this)
    }
}
