package com.example.practicegoogleplaces.di

import com.example.practicegoogleplaces.BuildConfig
import com.example.practicegoogleplaces.data.api.ApiDetails
import com.example.practicegoogleplaces.data.api.PlacesTXTSearchApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttp
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {

    // OKHttp
    @Provides
    @Singleton
    fun providesOkHttp(): OkHttpClient{
        return OkHttpClient.Builder().addInterceptor { chain->
            val request = chain.request().newBuilder()
                .addHeader("X-Goog-Api-Key", BuildConfig.PLACES_API_KEY)
                .addHeader("X-Goog-FieldMask",FIELD_MASK )
                .build()
            chain.proceed(request)
        }.build()
    }


    // Retrofit
    @Provides
    @Singleton
    fun providesRetroFit(okHttpClient: OkHttpClient): Retrofit{
        return Retrofit.Builder()
            .baseUrl(ApiDetails.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    }

    // PlacesTXTSearchAPI
    @Provides
    @Singleton
    fun providesPlacesTXTSearchAPI(retrofit: Retrofit): PlacesTXTSearchApi{
        return retrofit.create(PlacesTXTSearchApi::class.java)
    }


    companion object{
        const val FIELD_MASK ="places.displayName,places.formattedAddress,places.priceLevel,places.photos,places.currentOpeningHours,places.types,places.rating,places.servesBeer"

    }
}