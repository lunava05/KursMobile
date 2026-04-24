package com.example.kursmobile.ui.weather.model

data class DailyForecastUi(
    val isToday: Boolean,
    val dayName: String,
    val precipitationProbability: String,
    val dayTemperature: String,
    val nightTemperature: String,
    val weatherCode: Int
)