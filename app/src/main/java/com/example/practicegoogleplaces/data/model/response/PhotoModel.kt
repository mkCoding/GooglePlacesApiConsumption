package com.example.practicegoogleplaces.data.model.response

data class PhotoModel(
    val authorAttributions: List<AuthorAttributionModel?>? = listOf(),
    val flagContentUri: String? = "",
    val googleMapsUri: String? = "",
    val heightPx: Int? = 0,
    val name: String? = "",
    val widthPx: Int? = 0
)