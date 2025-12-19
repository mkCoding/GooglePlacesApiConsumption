package com.example.practicegoogleplaces.data.model.response

data class OpenModel(
    val date: DateModel? = DateModel(),
    val day: Int? = 0,
    val hour: Int? = 0,
    val minute: Int? = 0,
    val truncated: Boolean? = false
)