package com.example.practicegoogleplaces.data.api

import com.example.practicegoogleplaces.BuildConfig

object ApiDetails {
    // APIs -> Post https://places.googleapis.com/v1/places:searchText
    // Takes a Body
    // Also takes headers, X-Goog-Api-Key, X-Goog-FieldMask

    // Add base url and endpoint
    const val BASE_URL = "https://places.googleapis.com/"
    const val ENDPOINT_PLACES_TXT_SEARCH = "v1/places:searchText"
}