package org.acme

import OpenWeatherClient
import jakarta.enterprise.context.ApplicationScoped
import org.acme.openweather.CityInfo
import org.acme.openweather.CityResponse
import org.acme.openweather.WeatherResponse
import org.eclipse.microprofile.config.inject.ConfigProperty
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient
import org.eclipse.microprofile.rest.client.inject.RestClient

@ApplicationScoped
class WeatherService(
    @RestClient
    private val client: OpenWeatherClient,

    @ConfigProperty(name = "open-weather.api.key")
    private val apiKey: String
) {
    fun getWeather(lat: Float, lon: Float): WeatherResponse {
        return client.getWeather(lon, lat, apiKey)
    }
    fun getCity(lat: Float, lon: Float): CityInfo{
        val cityInfo = client.getCityName(lon, lat, apiKey).firstOrNull()
        return if ( cityInfo == null){
                return CityInfo("NULL")
            } else {
                return cityInfo
            }

    }
}