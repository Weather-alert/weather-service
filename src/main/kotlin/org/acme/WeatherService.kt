package org.acme

import OpenWeatherClient
import jakarta.enterprise.context.ApplicationScoped
import jakarta.enterprise.context.RequestScoped
import org.acme.openweather.CityResponse
import org.acme.openweather.WeatherResponse
import org.eclipse.microprofile.config.inject.ConfigProperty
import org.eclipse.microprofile.rest.client.inject.RestClient

@ApplicationScoped
class WeatherService(
    @RestClient
    private val client: OpenWeatherClient,

    @ConfigProperty(name = "openweather.api.key")
    private val apiKey: String
) {
    fun getWeather(lat: Float, lon: Float): WeatherResponse {
        return client.getWeather(lon, lat, apiKey)
    }
    fun getCity(lat: Float, lon: Float): CityResponse{
        return client.getCityName(lon, lat, apiKey)
    }
}