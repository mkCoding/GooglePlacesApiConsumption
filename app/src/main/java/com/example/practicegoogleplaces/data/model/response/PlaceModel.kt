package com.example.practicegoogleplaces.data.model.response

data class PlaceModel(
    val currentOpeningHours: CurrentOpeningHoursModel? = CurrentOpeningHoursModel(),
    val displayName: DisplayNameModel? = DisplayNameModel(),
    val formattedAddress: String? = "",
    val photos: List<PhotoModel>? = listOf(),
    val priceLevel: String? = "",
    val rating: Double? = 0.0,
    val servesBeer: Boolean? = false,
    val types: List<String>? = listOf()
)