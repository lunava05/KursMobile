package com.example.kursmobile.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.kursmobile.R
import com.example.kursmobile.ui.city.model.CityItem
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.cityDataStore by preferencesDataStore(name = "city_preferences")

class CityPreferencesRepository(
    private val context: Context
) {
    private val gson = Gson()

    private val citiesKey = stringPreferencesKey("cities_json")
    private val selectedCityQueryKey = stringPreferencesKey("selected_city_query")

    val citiesFlow: Flow<List<CityItem>> = context.cityDataStore.data.map { preferences ->
        val json = preferences[citiesKey]
        if (json.isNullOrBlank()) {
            listOf(getDefaultCity())
        } else {
            try {
                val type = object : TypeToken<List<CityItem>>() {}.type
                gson.fromJson<List<CityItem>>(json, type) ?: listOf(getDefaultCity())
            } catch (e: Exception) {
                listOf(getDefaultCity())
            }
        }
    }

    val selectedCityQueryFlow: Flow<String> = context.cityDataStore.data.map { preferences ->
        preferences[selectedCityQueryKey] ?: getDefaultCity().queryName
    }

    suspend fun saveCities(cities: List<CityItem>) {
        context.cityDataStore.edit { preferences ->
            preferences[citiesKey] = gson.toJson(cities)
        }
    }

    suspend fun saveSelectedCityQuery(queryName: String) {
        context.cityDataStore.edit { preferences ->
            preferences[selectedCityQueryKey] = queryName
        }
    }

    fun getDefaultCity(): CityItem {
        return CityItem(
            displayName = context.getString(R.string.default_city_display_name),
            queryName = context.getString(R.string.default_city_query_name),
            country = context.getString(R.string.default_city_country)
        )
    }
}