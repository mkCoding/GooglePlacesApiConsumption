package com.example.practicegoogleplaces.repository

import com.example.practicegoogleplaces.data.api.ApiDetails
import com.example.practicegoogleplaces.data.api.PlacesTXTSearchApi
import com.example.practicegoogleplaces.data.model.request.PlacesTextSearchRequestModel
import javax.inject.Inject

class PlacesTxtSearchRepository @Inject constructor(
    private val placesTXTSearchApi: PlacesTXTSearchApi
) {

    suspend fun getPlacesBasedOnText(
        request: PlacesTextSearchRequestModel
    ) = placesTXTSearchApi.getPlacesBasedOnText(
        request = request
    )
}