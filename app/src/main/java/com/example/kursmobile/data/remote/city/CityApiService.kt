package com.example.kursmobile.data.remote.city

import retrofit2.http.GET
import retrofit2.http.Query

interface CityApiService {
    @GET("v1/city")
    suspend fun getCitiesByName(
        @Query("name") cityName: String
    ): List<CityDto>
}