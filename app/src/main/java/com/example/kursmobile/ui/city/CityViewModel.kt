package com.example.kursmobile.ui.city

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.kursmobile.data.local.CityPreferencesRepository
import com.example.kursmobile.ui.city.model.CityItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class CityViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = CityPreferencesRepository(application)
    private val defaultCity = repository.getDefaultCity()

    private val _cities = MutableStateFlow(listOf(defaultCity))
    val cities: StateFlow<List<CityItem>> = _cities.asStateFlow()

    private val _selectedCity = MutableStateFlow(defaultCity)
    val selectedCity: StateFlow<CityItem> = _selectedCity.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                repository.citiesFlow,
                repository.selectedCityQueryFlow
            ) { cities, selectedQuery ->
                val selected = cities.firstOrNull {
                    it.queryName.equals(selectedQuery, ignoreCase = true)
                } ?: cities.firstOrNull() ?: defaultCity

                cities to selected
            }.collect { (cities, selected) ->
                _cities.value = cities
                _selectedCity.value = selected
            }
        }
    }

    fun selectCity(city: CityItem) {
        viewModelScope.launch {
            repository.saveSelectedCityQuery(city.queryName)
        }
    }

    fun addCity(city: CityItem) {
        viewModelScope.launch {
            val currentCities = _cities.value
            val alreadyExists = currentCities.any {
                it.queryName.equals(city.queryName, ignoreCase = true)
            }

            val updatedCities = if (alreadyExists) {
                currentCities
            } else {
                currentCities + city
            }

            repository.saveCities(updatedCities)
            repository.saveSelectedCityQuery(city.queryName)
        }
    }

    fun deleteCity(city: CityItem) {
        viewModelScope.launch {
            val updatedCities = _cities.value.filterNot {
                it.queryName.equals(city.queryName, ignoreCase = true)
            }

            if (updatedCities.isNotEmpty()) {
                repository.saveCities(updatedCities)

                if (_selectedCity.value.queryName.equals(city.queryName, ignoreCase = true)) {
                    repository.saveSelectedCityQuery(updatedCities.first().queryName)
                }
            }
        }
    }
}