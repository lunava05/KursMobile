package com.example.kursmobile.ui.weather.model

data class WeatherScreenUi(
    val current: CurrentWeatherUi,
    val hourly: List<HourlyForecastUi>,
    val daily: List<DailyForecastUi>
)