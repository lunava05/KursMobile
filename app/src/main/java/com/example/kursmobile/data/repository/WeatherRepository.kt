package com.example.kursmobile.data.repository

import com.example.kursmobile.data.remote.NetworkModule
import com.example.kursmobile.data.remote.weather.WeatherDto
import retrofit2.HttpException

class WeatherRepository {

    suspend fun getWeatherForCity(cityNameEn: String): WeatherDto {
        try {
            val cities = NetworkModule.cityApiService.getCitiesByName(cityNameEn)

            if (cities.isEmpty()) {
                throw Exception("error_city_not_found")
            }

            val city = cities.first()

            try {
                return NetworkModule.weatherApiService.getForecast(
                    latitude = city.latitude,
                    longitude = city.longitude,
                    current = "temperature_2m,precipitation_probability,weather_code,is_day",
                    hourly = "temperature_2m,precipitation_probability,weather_code,is_day",
                    daily = "weather_code,temperature_2m_max,temperature_2m_min,precipitation_probability_max",
                    forecastDays = 7,
                    timezone = "auto"
                )
            } catch (e: HttpException) {
                val errorBody = e.response()?.errorBody()?.string()
                throw Exception("Weather API error: ${e.code()} ${errorBody ?: ""}")
            }

        } catch (e: HttpException) {
            val errorBody = e.response()?.errorBody()?.string()
            throw Exception("City API error: ${e.code()} ${errorBody ?: ""}")
        }
    }
}