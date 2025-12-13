package org.acme.openweather

import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.QueryParam
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient

data class WeatherResponse(
    val list: List<ForecastItem>,
    val city: CityInfo
)

data class ForecastItem(
    val dt: Long,
    val main: MainInfo,
    val weather: List<WeatherInfo>,
    val dt_txt: String?
)

data class MainInfo(
    val temp: Double,
    val feels_like: Double,
    val pressure: Double,
    val grnd_level: Double,
    val humidity: Int
)

data class WeatherInfo(
    val main: String,
    val description: String
)

data class CityInfo(
    val name: String,
    val country: String
)
