package com.codesroots.data.models.response.doctordetails

data class Data(
    val DoctorCertification: List<DoctorCertification>? ?=null,
    val __v: Int ?=null,
    val _id: String ?=null,
    val address: String ?=null,
    val biography: String ?=null,
    val booking: List<Booking> ?=null,
    val category: Category ?=null,
    val cities: String ?=null,
    val createdAt: String ?=null,
    val dateOfBirth: String ?=null,
    val email: String ?=null,
    val first_name: String ?=null,
    val gender: String ?=null,
    val id: String ?=null,
    val last_name: String ?=null,
    val mobile: String ?=null,
    val nationalId: String ?=null,
    val password: String ?=null,
    val price: Int ?=null,
    val updatedAt: String?=null,
)