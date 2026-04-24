package com.example.kursmobile.ui.city

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.kursmobile.R
import com.example.kursmobile.ui.city.model.CityItem
import com.example.kursmobile.ui.theme.CardBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CitySearchScreen(
    onBackClick: () -> Unit,
    onCitySelected: (CityItem) -> Unit,
    citySearchViewModel: CitySearchViewModel = viewModel()
) {
    var query by rememberSaveable { mutableStateOf("") }
    val uiState by citySearchViewModel.uiState.collectAsState()
    val configuration = LocalConfiguration.current
    val isTablet = configuration.smallestScreenWidthDp >= 600

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                CenterAlignedTopAppBar(
                    modifier = Modifier.widthIn(max = dimensionResource(R.dimen.content_max_width)),
                    title = {
                        Text(text = stringResource(R.string.city_search_screen_title))
                    },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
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
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = dimensionResource(R.dimen.content_max_width))
                    .padding(dimensionResource(R.dimen.padding_large))
            ) {
                if (isTablet) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(
                            dimensionResource(R.dimen.padding_medium)
                        ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = query,
                            onValueChange = { query = it },
                            modifier = Modifier.weight(1f),
                            label = {
                                Text(text = stringResource(R.string.city_search_hint))
                            },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                imeAction = ImeAction.Search
                            ),
                            keyboardActions = KeyboardActions(
                                onSearch = {
                                    citySearchViewModel.searchCities(query)
                                }
                            ),
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = null
                                )
                            }
                        )

                        Button(
                            onClick = {
                                citySearchViewModel.searchCities(query)
                            }
                        ) {
                            Text(text = stringResource(R.string.search_button_text))
                        }
                    }
                } else {
                    OutlinedTextField(
                        value = query,
                        onValueChange = { query = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text(text = stringResource(R.string.city_search_hint))
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            imeAction = ImeAction.Search
                        ),
                        keyboardActions = KeyboardActions(
                            onSearch = {
                                citySearchViewModel.searchCities(query)
                            }
                        ),
                        trailingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = null
                            )
                        }
                    )

                    Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_medium)))

                    Button(
                        onClick = { citySearchViewModel.searchCities(query) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CardBackground,
                            contentColor = Color.Black
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(text = stringResource(R.string.search_button_text))
                    }
                }

                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_large)))

                when (val state = uiState) {
                    is CitySearchUiState.Idle -> {
                        Text(text = stringResource(R.string.city_search_help_text))
                    }

                    is CitySearchUiState.Loading -> {
                        Text(text = stringResource(R.string.loading_text))
                    }

                    is CitySearchUiState.Empty -> {
                        Text(text = stringResource(R.string.city_not_found_text))
                    }

                    is CitySearchUiState.Error -> {
                        Text(text = "${stringResource(R.string.error_label)}: ${state.message}")
                    }

                    is CitySearchUiState.Success -> {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(
                                dimensionResource(R.dimen.padding_small)
                            )
                        ) {
                            items(state.cities) { city ->
                                Card(
                                    shape = RoundedCornerShape(dimensionResource(R.dimen.corner_radius_small)),
                                    elevation = CardDefaults.cardElevation(
                                        defaultElevation = dimensionResource(R.dimen.card_elevation)
                                    ),
                                    modifier = Modifier.clickable {
                                        onCitySelected(city)
                                    }
                                ) {
                                    ListItem(
                                        headlineContent = {
                                            Text(text = city.displayName)
                                        },
                                        supportingContent = {
                                            city.country?.let {
                                                Text(text = it)
                                            }
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}