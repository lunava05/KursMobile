package com.example.kursmobile.ui.weather

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.kursmobile.R
import com.example.kursmobile.data.repository.WeatherRepository
import com.example.kursmobile.ui.weather.model.WeatherScreenUi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WeatherViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = WeatherRepository()

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    fun loadWeather(cityNameEn: String) {
        viewModelScope.launch {
            _uiState.value = WeatherUiState.Loading

            try {
                val weatherDto = repository.getWeatherForCity(cityNameEn)

                val screenUi = WeatherScreenUi(
                    current = mapToCurrentWeatherUi(cityNameEn, weatherDto),
                    hourly = mapToHourlyForecastUi(weatherDto),
                    daily = mapToDailyForecastUi(weatherDto)
                )

                _uiState.value = WeatherUiState.Success(screenUi)
            } catch (e: Exception) {
                val app = getApplication<Application>()

                _uiState.value = WeatherUiState.Error(
                    e.message ?: app.getString(R.string.error_unknown)
                )
            }
        }
    }
}