package com.example.kursmobile.ui.weather

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.example.kursmobile.R
import com.example.kursmobile.ui.weather.model.HourlyForecastUi

@Composable
fun HourlyForecastSection(
    hourlyForecast: List<HourlyForecastUi>,
    isTablet: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(dimensionResource(R.dimen.corner_radius)),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(
            defaultElevation = dimensionResource(R.dimen.card_elevation)
        )
    ) {
        Column(
            modifier = Modifier.padding(
                if (isTablet) dimensionResource(R.dimen.padding_large)
                else dimensionResource(R.dimen.padding_large)
            )
        ) {
            Text(
                text = stringResource(R.string.hourly_forecast),
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_medium)))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(
                    dimensionResource(R.dimen.padding_medium)
                )
            ) {
                items(hourlyForecast) { hour ->
                    Column(
                        modifier = Modifier
                            .width(
                                if (isTablet) dimensionResource(R.dimen.hour_item_width_tablet)
                                else dimensionResource(R.dimen.hour_item_width)
                            )
                            .height(dimensionResource(R.dimen.hour_item_height))
                            .padding(dimensionResource(R.dimen.padding_small)),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = hour.time,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_small)))

                        Text(
                            text = weatherCodeToEmoji(hour.weatherCode, hour.isDay),
                            style = MaterialTheme.typography.headlineSmall
                        )

                        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_small)))

                        Text(
                            text = hour.temperature,
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Text(
                            text = hour.precipitationProbability,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}