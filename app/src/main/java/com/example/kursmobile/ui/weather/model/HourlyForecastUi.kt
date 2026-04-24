package com.example.kursmobile.ui.weather.model

data class HourlyForecastUi(
    val time: String,
    val temperature: String,
    val precipitationProbability: String,
    val weatherCode: Int,
    val isDay: Boolean
)