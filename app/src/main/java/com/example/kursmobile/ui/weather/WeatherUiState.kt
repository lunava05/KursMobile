package com.example.kursmobile.ui.weather

import com.example.kursmobile.ui.weather.model.WeatherScreenUi

sealed interface WeatherUiState {
    data object Loading : WeatherUiState
    data class Success(val weather: WeatherScreenUi) : WeatherUiState
    data class Error(val message: String) : WeatherUiState
}