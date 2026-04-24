package com.example.kursmobile.ui.city

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.example.kursmobile.R
import com.example.kursmobile.ui.city.model.CityItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityListScreen(
    cities: List<CityItem>,
    selectedCity: CityItem,
    onBackClick: () -> Unit,
    onSearchClick: () -> Unit,
    onCityClick: (CityItem) -> Unit,
    onDeleteCityClick: (CityItem) -> Unit
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                CenterAlignedTopAppBar(
                    modifier = Modifier.widthIn(max = dimensionResource(R.dimen.content_max_width)),
                    title = { Text(text = stringResource(R.string.cities_screen_title)) },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = null
                            )
                        }
                    },
                    actions = {
                        IconButton(onClick = onSearchClick) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = null
                            )
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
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
                    .padding(dimensionResource(R.dimen.padding_large)),
                verticalArrangement = Arrangement.spacedBy(
                    dimensionResource(R.dimen.padding_small)
                )
            ) {
                items(cities) { city ->
                    val isSelected =
                        city.queryName.equals(selectedCity.queryName, ignoreCase = true)

                    val supportingText = buildString {
                        if (!city.country.isNullOrBlank()) {
                            append(city.country)
                        }
                        if (isSelected) {
                            if (isNotEmpty()) append(" • ")
                            append(stringResource(R.string.current_city_label))
                        }
                    }

                    Card(
                        shape = RoundedCornerShape(dimensionResource(R.dimen.corner_radius_small)),
                        elevation = CardDefaults.cardElevation(defaultElevation = dimensionResource(R.dimen.card_elevation)),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier.clickable {
                            onCityClick(city)
                        }
                    ) {
                        ListItem(
                            headlineContent = {
                                Text(text = city.displayName)
                            },
                            supportingContent = {
                                if (supportingText.isNotBlank()) {
                                    Text(text = supportingText)
                                }
                            },
                            trailingContent = {
                                if (cities.size > 1) {
                                    IconButton(
                                        onClick = {
                                            onDeleteCityClick(city)
                                        }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Remove,
                                            contentDescription = null,
                                            tint = Color.Red
                                        )
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}