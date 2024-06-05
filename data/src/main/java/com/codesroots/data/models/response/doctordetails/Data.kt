package com.codesroots.data.models.response.doctordetails

data class Data(
    val DoctorCertification: List<DoctorCertification>,
    val __v: Int,
    val _id: String,
    val address: String,
    val biography: String,
    val booking: List<Booking>,
    val category: Category,
    val cities: String,
    val createdAt: String,
    val dateOfBirth: String,
    val email: String,
    val first_name: String,
    val gender: String,
    val id: String,
    val last_name: String,
    val mobile: String,
    val nationalId: String,
    val password: String,
    val price: Int,
    val updatedAt: String
)