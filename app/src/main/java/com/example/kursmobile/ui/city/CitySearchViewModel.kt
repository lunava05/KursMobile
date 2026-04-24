package com.example.kursmobile.ui.city

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kursmobile.data.repository.CityRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CitySearchViewModel : ViewModel() {

    private val repository = CityRepository()

    private val _uiState = MutableStateFlow<CitySearchUiState>(CitySearchUiState.Idle)
    val uiState: StateFlow<CitySearchUiState> = _uiState.asStateFlow()

    fun searchCities(query: String) {
        viewModelScope.launch {
            if (query.isBlank()) {
                _uiState.value = CitySearchUiState.Idle
                return@launch
            }

            _uiState.value = CitySearchUiState.Loading

            try {
                val result = repository.searchCities(query)

                _uiState.value = if (result.isEmpty()) {
                    CitySearchUiState.Empty
                } else {
                    CitySearchUiState.Success(result)
                }
            } catch (e: Exception) {
                _uiState.value = CitySearchUiState.Error(
                    e.message ?: "Unknown error"
                )
            }
        }
    }
}