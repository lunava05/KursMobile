package com.example.kursmobile.ui.weather.model

data class CurrentWeatherUi(
    val cityName: String,
    val temperature: String,
    val conditionResId: Int,
    val precipitationProbability: String,
    val isDay: Boolean,
    val weatherCode: Int
)