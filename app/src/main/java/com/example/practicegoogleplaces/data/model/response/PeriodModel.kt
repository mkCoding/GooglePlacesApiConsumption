package com.example.practicegoogleplaces.data.model.response

data class PeriodModel(
    val close: CloseModel? = CloseModel(),
    val `open`: OpenModel? = OpenModel()
)