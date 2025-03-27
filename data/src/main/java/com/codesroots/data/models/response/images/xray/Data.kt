package com.codesroots.data.models.response.images.xray

data class Data(
    val Raycat: String?=null,
    val xRaycat: String?=null,
    val id: String?=null,
    val __v: Int?=null,
    val _id: String?=null,
    val createdAt: String?=null,
    val cat: List<Cat>?=null,
    val date: String?=null,
    val name: String?=null,
    val patient: String?=null,
    val photo: String?=null,
    val updatedAt: String?=null,
    val xraysImages: List<XrayImage>? = null // Change List<String> to List<XrayImage>
)
// Define a new data class for XrayImage
data class XrayImage(
    val photo: String?=null, // Assuming the API returns something like {"url": "image_link"}
)