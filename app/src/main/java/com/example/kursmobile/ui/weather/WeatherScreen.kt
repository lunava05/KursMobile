package com.example.kursmobile.ui.weather

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.kursmobile.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(
    selectedCityName: String,
    selectedCityQuery: String,
    onOpenCityList: () -> Unit,
    weatherViewModel: WeatherViewModel = viewModel()
) {
    val uiState by weatherViewModel.uiState.collectAsState()
    val configuration = LocalConfiguration.current
    val isTablet = configuration.smallestScreenWidthDp >= 600

    LaunchedEffect(selectedCityQuery) {
        weatherViewModel.loadWeather(selectedCityQuery)
    }

    val title = when (val state = uiState) {
        is WeatherUiState.Success -> state.weather.current.cityName
        else -> selectedCityName
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.TopCenter
            ) {
                CenterAlignedTopAppBar(
                    modifier = Modifier.widthIn(max = dimensionResource(R.dimen.content_max_width)),
                    title = { Text(text = title) },
                    navigationIcon = {
                        IconButton(onClick = onOpenCityList) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = null
                            )
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        when (val state = uiState) {
            is WeatherUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(
                            if (isTablet) dimensionResource(R.dimen.padding_tablet)
                            else dimensionResource(R.dimen.padding_large)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.loading_text),
                        style = MaterialTheme.typography.headlineSmall
                    )
                }
            }

            is WeatherUiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(
                            if (isTablet) dimensionResource(R.dimen.padding_tablet)
                            else dimensionResource(R.dimen.padding_large)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${stringResource(R.string.error_label)}: ${state.message}",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            is WeatherUiState.Success -> {
                val weather = state.weather

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.TopCenter
                ) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = dimensionResource(R.dimen.content_max_width))
                            .padding(
                                horizontal = if (isTablet) {
                                    dimensionResource(R.dimen.padding_tablet)
                                } else {
                                    dimensionResource(R.dimen.padding_large)
                                }
                            ),
                        verticalArrangement = Arrangement.spacedBy(
                            dimensionResource(R.dimen.padding_large)
                        )
                    ) {
                        item {
                            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_medium)))

                            Text(
                                text = weather.current.temperature,
                                style = MaterialTheme.typography.displayLarge
                            )

                            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_xsmall)))

                            Text(
                                text = "${weatherCodeToEmoji(weather.current.weatherCode, weather.current.isDay)} ${stringResource(weather.current.conditionResId)}",
                                style = if (isTablet) {
                                    MaterialTheme.typography.headlineSmall
                                } else {
                                    MaterialTheme.typography.titleMedium
                                }
                            )

                            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_xsmall)))

                            Text(
                                text = "${stringResource(R.string.precipitation_probability_label)}: ${weather.current.precipitationProbability}",
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }

                        item {
                            HourlyForecastSection(
                                hourlyForecast = weather.hourly,
                                isTablet = isTablet
                            )
                        }

                        item {
                            DailyForecastSection(
                                dailyForecast = weather.daily
                            )
                        }

                        item {
                            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_small)))
                        }
                    }
                }
            }
        }
    }
}