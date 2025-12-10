package org.acme

import io.quarkus.rest.client.reactive.ClientQueryParams
import jakarta.enterprise.context.RequestScoped
import jakarta.enterprise.inject.Default
import jakarta.inject.Inject
import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.QueryParam
import jakarta.ws.rs.core.Application

@RequestScoped
@Path("/weather")
class WeatherResource {
    @Inject
    @field: Default
    private lateinit var weatherService: WeatherService

    @GET
    @Path("")
    fun fetchWeather(
        @QueryParam("lon") lon:Float,
        @QueryParam("lat") lat: Float,
        ): WeatherResponse{
        return weatherService.getWeather(lat,lon)
    }
}