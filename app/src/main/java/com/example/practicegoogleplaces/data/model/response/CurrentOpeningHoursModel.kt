package com.example.practicegoogleplaces.data.model.response

data class CurrentOpeningHoursModel(
    val nextCloseTime: String? = "",
    val nextOpenTime: String? = "",
    val openNow: Boolean? = false,
    val periods: List<PeriodModel>? = listOf(),
    val specialDays: List<SpecialDayModel>? = listOf(),
    val weekdayDescriptions: List<String>? = listOf()
)