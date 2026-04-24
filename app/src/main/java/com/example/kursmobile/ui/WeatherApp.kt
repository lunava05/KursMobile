package com.example.kursmobile.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.kursmobile.ui.city.CityViewModel
import com.example.kursmobile.ui.navigation.WeatherNavGraph
import com.example.kursmobile.ui.theme.KursMobileTheme

@Composable
fun WeatherApp() {
    val navController = rememberNavController()
    val cityViewModel: CityViewModel = viewModel()

    KursMobileTheme {
        WeatherNavGraph(
            navController = navController,
            cityViewModel = cityViewModel
        )
    }
}