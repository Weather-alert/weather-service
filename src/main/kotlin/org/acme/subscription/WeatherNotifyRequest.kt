package org.acme.subscription

import org.acme.openweather.CityInfo
import org.acme.openweather.ForecastItem

data class WeatherNotifyRequest(
    val weatherForecast: ForecastItem,
    val city: CityInfo
)
