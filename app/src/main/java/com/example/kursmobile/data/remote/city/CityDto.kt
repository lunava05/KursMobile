package com.example.kursmobile.data.remote.city

data class CityDto(
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val country: String?,
    val population: Int?,
    val is_capital: Boolean?
)