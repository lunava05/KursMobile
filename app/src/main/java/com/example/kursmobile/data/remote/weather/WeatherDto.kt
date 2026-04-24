package com.example.kursmobile.data.remote.weather

data class WeatherDto(
    val latitude: Double,
    val longitude: Double,
    val timezone: String,
    val current: CurrentWeatherDto?,
    val hourly: HourlyWeatherDto?,
    val daily: DailyWeatherDto?
)

data class CurrentWeatherDto(
    val time: String,
    val temperature_2m: Double,
    val precipitation_probability: Int,
    val weather_code: Int,
    val is_day:Int
)

data class HourlyWeatherDto(
    val time: List<String>,
    val temperature_2m: List<Double>,
    val precipitation_probability: List<Int>,
    val weather_code: List<Int>,
    val is_day:List<Int>
)

data class DailyWeatherDto(
    val time: List<String>,
    val weather_code: List<Int>,
    val temperature_2m_max: List<Double>,
    val temperature_2m_min: List<Double>,
    val precipitation_probability_max: List<Int>
)