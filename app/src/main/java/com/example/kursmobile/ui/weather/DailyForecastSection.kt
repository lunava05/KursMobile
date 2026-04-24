package com.example.kursmobile.ui.weather

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.example.kursmobile.R
import com.example.kursmobile.ui.weather.model.DailyForecastUi

@Composable
fun DailyForecastSection(
    dailyForecast: List<DailyForecastUi>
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
            modifier = Modifier.padding(dimensionResource(R.dimen.padding_large))
        ) {
            Text(
                text = stringResource(R.string.daily_forecast),
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_medium)))

            dailyForecast.forEach {day ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = dimensionResource(R.dimen.padding_small)),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (day.isToday) {
                            stringResource(R.string.today)
                        } else {
                            day.dayName
                        },
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Text(
                        text = day.precipitationProbability,
                        modifier = Modifier.width(dimensionResource(R.dimen.daily_precip_width)),
                        textAlign = TextAlign.End,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Text(
                        text = weatherCodeToEmoji(day.weatherCode, true),
                        modifier = Modifier.width(dimensionResource(R.dimen.daily_icon_width)),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.titleLarge
                    )

                    Text(
                        text = day.dayTemperature,
                        modifier = Modifier.width(dimensionResource(R.dimen.daily_temp_width)),
                        textAlign = TextAlign.End,
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Text(
                        text = day.nightTemperature,
                        modifier = Modifier.width(dimensionResource(R.dimen.daily_temp_width)),
                        textAlign = TextAlign.End,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

            }
        }
    }
}