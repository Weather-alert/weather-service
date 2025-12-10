package org.acme

import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.QueryParam
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient

@RegisterRestClient
@Path("data/2.5")
interface OpenWeatherClient {

    @GET
    @Path("forecast")
    fun getWeather(
        @QueryParam("lon") lon: Float,
        @QueryParam("lat") lat: Float,
        @QueryParam("appid") key: String
    ) : WeatherResponse
}