package com.example.kursmobile.data.remote

import com.example.kursmobile.BuildConfig
import com.example.kursmobile.data.remote.city.CityApiService
import com.example.kursmobile.data.remote.weather.WeatherApiService
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object NetworkModule {

    private const val CITY_BASE_URL = "https://api.api-ninjas.com/"
    private const val WEATHER_BASE_URL = "https://api.open-meteo.com/"

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val cityApiKeyInterceptor = Interceptor { chain ->
        val newRequest = chain.request().newBuilder()
            .addHeader("X-Api-Key", BuildConfig.API_NINJAS_KEY)
            .build()
        chain.proceed(newRequest)
    }

    private val cityOkHttpClient = OkHttpClient.Builder()
        .addInterceptor(cityApiKeyInterceptor)
        .addInterceptor(loggingInterceptor)
        .build()

    private val weatherOkHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    private val cityRetrofit = Retrofit.Builder()
        .baseUrl(CITY_BASE_URL)
        .client(cityOkHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val weatherRetrofit = Retrofit.Builder()
        .baseUrl(WEATHER_BASE_URL)
        .client(weatherOkHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val cityApiService: CityApiService by lazy {
        cityRetrofit.create(CityApiService::class.java)
    }

    val weatherApiService: WeatherApiService by lazy {
        weatherRetrofit.create(WeatherApiService::class.java)
    }
}