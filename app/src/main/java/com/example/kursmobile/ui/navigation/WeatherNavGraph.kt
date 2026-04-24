package com.example.kursmobile.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.kursmobile.ui.city.CityListScreen
import com.example.kursmobile.ui.city.CitySearchScreen
import com.example.kursmobile.ui.city.CityViewModel
import com.example.kursmobile.ui.weather.WeatherScreen

@Composable
fun WeatherNavGraph(
    navController: NavHostController,
    cityViewModel: CityViewModel
) {
    val selectedCity by cityViewModel.selectedCity.collectAsStateWithLifecycle()
    val cities by cityViewModel.cities.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = WeatherNavRoute.WEATHER
    ) {
        composable(WeatherNavRoute.WEATHER) {
            WeatherScreen(
                selectedCityName = selectedCity.displayName,
                selectedCityQuery = selectedCity.queryName,
                onOpenCityList = {
                    navController.navigate(WeatherNavRoute.CITY_LIST)
                }
            )
        }

        composable(WeatherNavRoute.CITY_LIST) {
            CityListScreen(
                cities = cities,
                selectedCity = selectedCity,
                onBackClick = {
                    navController.popBackStack()
                },
                onSearchClick = {
                    navController.navigate(WeatherNavRoute.CITY_SEARCH)
                },
                onCityClick = { city ->
                    cityViewModel.selectCity(city)
                    navController.popBackStack(WeatherNavRoute.WEATHER, false)
                },
                onDeleteCityClick = { city ->
                    cityViewModel.deleteCity(city)
                }
            )
        }

        composable(WeatherNavRoute.CITY_SEARCH) {
            CitySearchScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onCitySelected = { city ->
                    cityViewModel.addCity(city)
                    navController.popBackStack(WeatherNavRoute.WEATHER, false)
                }
            )
        }
    }
}