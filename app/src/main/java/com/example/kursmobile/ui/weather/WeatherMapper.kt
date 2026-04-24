package com.example.kursmobile.ui.weather

import com.example.kursmobile.R
import com.example.kursmobile.data.remote.weather.WeatherDto
import com.example.kursmobile.ui.weather.model.CurrentWeatherUi
import com.example.kursmobile.ui.weather.model.DailyForecastUi
import com.example.kursmobile.ui.weather.model.HourlyForecastUi
import java.text.SimpleDateFormat
import java.util.Locale

fun mapToCurrentWeatherUi(
    cityName: String,
    weatherDto: WeatherDto
): CurrentWeatherUi {
    val current = weatherDto.current

    return CurrentWeatherUi(
        cityName = cityName,
        temperature = "${current?.temperature_2m?.toInt() ?: 0}°",
        conditionResId = weatherCodeToTextRes(current?.weather_code ?: 0),
        precipitationProbability = "${current?.precipitation_probability ?: 0}%",
        isDay = current?.is_day == 1,
        weatherCode = current?.weather_code ?: 0
    )
}

fun mapToHourlyForecastUi(weatherDto: WeatherDto): List<HourlyForecastUi> {
    val hourly = weatherDto.hourly ?: return emptyList()
    val currentTimeString = weatherDto.current?.time ?: return emptyList()

    val formatter = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm")
    val currentTime = java.time.LocalDateTime.parse(currentTimeString, formatter)

    val startTime = if (
        currentTime.minute == 0 &&
        currentTime.second == 0 &&
        currentTime.nano == 0
    ) {
        currentTime
    } else {
        currentTime.plusHours(1).withMinute(0).withSecond(0).withNano(0)
    }

    val startTimeString = startTime.format(formatter)

    val startIndex = hourly.time.indexOfFirst { it == startTimeString }.let {
        if (it == -1) 0 else it
    }

    val result = mutableListOf<HourlyForecastUi>()

    val count = minOf(
        hourly.time.size - startIndex,
        hourly.temperature_2m.size - startIndex,
        hourly.precipitation_probability.size - startIndex,
        hourly.weather_code.size - startIndex,
        hourly.is_day.size - startIndex,
        12
    )

    for (i in 0 until count) {
        val index = startIndex + i

        result.add(
            HourlyForecastUi(
                time = formatHour(hourly.time[index]),
                temperature = "${hourly.temperature_2m[index].toInt()}°",
                precipitationProbability = "${hourly.precipitation_probability[index]}%",
                weatherCode = hourly.weather_code[index],
                isDay = hourly.is_day[index] == 1
            )
        )
    }

    return result
}

fun mapToDailyForecastUi(weatherDto: WeatherDto): List<DailyForecastUi> {
    val daily = weatherDto.daily ?: return emptyList()

    val result = mutableListOf<DailyForecastUi>()

    val count = minOf(
        daily.time.size,
        daily.temperature_2m_max.size,
        daily.temperature_2m_min.size,
        daily.weather_code.size,
        daily.precipitation_probability_max.size,
        7
    )

    for (i in 0 until count) {
        result.add(
            DailyForecastUi(
                isToday = i == 0,
                dayName = formatDayName(daily.time[i]),
                precipitationProbability = "${daily.precipitation_probability_max[i]}%",
                dayTemperature = "${daily.temperature_2m_max[i].toInt()}°",
                nightTemperature = "${daily.temperature_2m_min[i].toInt()}°",
                weatherCode = daily.weather_code[i]
            )
        )
    }

    return result
}

fun weatherCodeToTextRes(code: Int): Int {
    return when (code) {
        0 -> R.string.weather_clear
        1, 2, 3 -> R.string.weather_cloudy
        45, 48 -> R.string.weather_fog
        51, 53, 55, 56, 57 -> R.string.weather_drizzle
        61, 63, 65, 66, 67 -> R.string.weather_rain
        71, 73, 75, 77 -> R.string.weather_snow
        80, 81, 82 -> R.string.weather_shower
        85, 86 -> R.string.weather_snow
        95, 96, 99 -> R.string.weather_thunderstorm
        else -> R.string.weather_unknown
    }
}

fun weatherCodeToEmoji(code: Int, isDay: Boolean): String {
    return when (code) {
        0 -> if (isDay) "☀️" else "🌙"
        1, 2, 3 -> if (isDay) "⛅" else "☁️"
        45, 48 -> "🌫️"
        51, 80 -> "🌦️"
        53, 55, 61, 63, 65, 66, 67, 81, 82 -> "🌧️"
        56, 57 -> "🧊"
        71, 77, 85-> "🌨️"
        73, 75, 86 -> "❄️"
        95, 96, 99 -> "⛈️"
        else -> "?"
    }
}

private fun formatHour(time: String): String {
    return try {
        if (time.length >= 16) {
            time.substring(11, 16)
        } else {
            time
        }
    } catch (e: Exception) {
        time
    }
}

private fun formatDayName(date: String): String {
    return try {
        val parser = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val formatter = SimpleDateFormat("EEE", Locale.getDefault())
        val parsedDate = parser.parse(date)
        if (parsedDate != null) {
            formatter.format(parsedDate).lowercase(Locale.getDefault())
        } else {
            date
        }
    } catch (e: Exception) {
        date
    }
}