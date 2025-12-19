package com.example.practicegoogleplaces.data.api

import com.example.practicegoogleplaces.data.model.request.PlacesTextSearchRequestModel
import com.example.practicegoogleplaces.data.model.response.PlacesSearchTextModel
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Url

interface PlacesTXTSearchApi {

    @POST(ApiDetails.ENDPOINT_PLACES_TXT_SEARCH)
    suspend fun getPlacesBasedOnText(
        @Body request: PlacesTextSearchRequestModel
    ): PlacesSearchTextModel
}
