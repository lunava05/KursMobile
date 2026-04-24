package com.example.kursmobile.data.repository

import com.example.kursmobile.data.remote.NetworkModule
import com.example.kursmobile.ui.city.model.CityItem

class CityRepository {

    suspend fun searchCities(cityNameEn: String): List<CityItem> {
        if (cityNameEn.isBlank()) return emptyList()

        val cities = NetworkModule.cityApiService.getCitiesByName(cityNameEn.trim())

        return cities
            .map {
                CityItem(
                    displayName = it.name,
                    queryName = it.name,
                    country = it.country
                )
            }
            .distinctBy { "${it.queryName.lowercase()}_${it.country.orEmpty()}" }
    }
}