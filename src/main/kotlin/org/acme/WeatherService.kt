package org.acme

import jakarta.enterprise.context.ApplicationScoped
import jakarta.enterprise.context.RequestScoped
import org.acme.openweather.CityInfo
import org.acme.openweather.CityResponse
import org.acme.openweather.OpenWeatherClient
import org.acme.openweather.WeatherResponse
import org.eclipse.microprofile.config.inject.ConfigProperty
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient
import org.eclipse.microprofile.rest.client.inject.RestClient

@RequestScoped
class WeatherService(
    @RestClient
    private val client: OpenWeatherClient,

    @ConfigProperty(name = "open-weather.api.key")
    private val apiKey: String
) {
    fun getWeather(lat: Float, lon: Float): WeatherResponse? {
        return try {
            client.getWeather(lon, lat, apiKey)
        }catch(e: Exception){
            null
        }
    }
    fun getCity(lat: Float, lon: Float): CityInfo{
        val cityInfo = client.getCityName(lon, lat, apiKey).firstOrNull()
        return cityInfo ?: CityInfo("NULL")
    }
}