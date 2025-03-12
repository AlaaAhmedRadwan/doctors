package com.codesroots.data.mapper.addpatient.getpatientdata

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.addpatient.getpatient.User
import com.codesroots.data.models.response.diagnosis.Data
import com.codesroots.data.models.response.diagnosis.Diagnosis
import com.codesroots.data.models.response.diagnosis.DiagnosisResponse

class PatientDataUserMapper: Mapper<User?, User?> {
    override fun map(input: User?): User? = input?.run {
        User(
            first_name = input.first_name ?: "",
            first_diagnosis = input.first_diagnosis ?: "",
            address = input.address,
            age = input.age,
            biography = input.biography,
            bmi = input.bmi,
            bsa = input.bsa,
            dateOfBirth = input.dateOfBirth,
            email = input.email,
            gender = input.gender,
            height = input.height,
            language = input.language,
            last_name = input.last_name,
            marital_state = input.marital_state,
            nationalId = input.nationalId,
            photo = input.photo,
            race = input.race,
            secondary_diagnosis = input.secondary_diagnosis,
            third_diagnosis = input.third_diagnosis,
            weight = input.weight
        )
    }
}