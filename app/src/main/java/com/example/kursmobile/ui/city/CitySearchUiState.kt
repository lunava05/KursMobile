package com.example.kursmobile.ui.city

import com.example.kursmobile.ui.city.model.CityItem

sealed interface CitySearchUiState {
    data object Idle : CitySearchUiState
    data object Loading : CitySearchUiState
    data object Empty : CitySearchUiState
    data class Success(val cities: List<CityItem>) : CitySearchUiState
    data class Error(val message: String) : CitySearchUiState
}