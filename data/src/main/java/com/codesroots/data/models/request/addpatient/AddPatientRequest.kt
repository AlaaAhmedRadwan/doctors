package com.codesroots.data.models.request.addpatient

import com.codesroots.data.GraphqlRequest
data class AddPatientRequest(
    val id: String?,
    val tall: Int?,
    val weight: String?,
    val pmi: String?,
    val first_name: String?,
    val last_name: String?,
    val mobile: String?,
    val email: String?,
    val nationalId: String?,
    val age: String?,
    val patient: String?,
    val basic_diagnosis: String?,
    val secondary_diagnosis: String?,
    val tertiary_diagnosis: String?,
    val photo: String?,
    val biography: String?,
    val gender: String?,
    val dateOfBirth: String?,
    val race: String?,
    val bsa: String?,
    val bmi: String?,
    val marital_state: String?,
    val language: String?,
    val address: String?,
    val name_kin: String?,
    val nurse_name: String?,
    val team_name: String?


) {
    fun sanitize(): AddPatientRequest {
        return this.copy(
            secondary_diagnosis = if (secondary_diagnosis.isNullOrBlank()) null else secondary_diagnosis,
                    nationalId = if (nationalId.isNullOrBlank()) null else nationalId,
            email = if (email.isNullOrBlank()) null else email,
            mobile = if (mobile.isNullOrBlank()) null else mobile

        )
    }

    fun buildRequestBody(): GraphqlRequest<AddPatientRequest> {
        val sanitizedRequest = sanitize() // تنظيف البيانات قبل إرسال الطلب
        val query =
            """    
          query {
            users(Function: "Edit" address_orderBy: "1") {
               first_name
               last_name
               mobile
               email
               first_diagnosis { name }
               secondary_diagnosis { name }
               third_diagnosis { name }
               photo
               biography
               gender
               name_kin
               nurse_name
               team_name
               nationalId
               dateOfBirth
               age
               race
               weight
               height
               bsa
               bmi
               marital_state
               language
               address
           }
         }"""

        return GraphqlRequest(query, sanitizedRequest)
    }
}
