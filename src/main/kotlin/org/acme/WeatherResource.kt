package org.acme

import jakarta.enterprise.context.RequestScoped
import jakarta.enterprise.inject.Default
import jakarta.inject.Inject
import jakarta.ws.rs.GET
import jakarta.ws.rs.PATCH
import jakarta.ws.rs.POST
import jakarta.ws.rs.Path
import jakarta.ws.rs.PathParam
import jakarta.ws.rs.QueryParam
import jakarta.ws.rs.core.Response
import jdk.jshell.JShell
import org.acme.subscription.Subscription
import org.acme.subscription.SubscriptionService

@RequestScoped
@Path("/weather")
class WeatherResource {

    @Inject
    @field: Default
    private lateinit var weatherService: WeatherService

    @Inject
    @field: Default
    private lateinit var subscriptionService: SubscriptionService

    @GET
    @Path("")
    fun fetchWeather(
        @QueryParam("lon") lon: Float,
        @QueryParam("lat") lat: Float,
        ): WeatherResponse{
        return weatherService.getWeather(lat,lon)
    }
    @GET
    @Path("/subscription/{id}")
    fun getSubscription(
        @PathParam("id") id: Int
    ): Subscription?{
        return subscriptionService.getSubscription(id)
    }

    @POST
    @Path("/subscription/{id}")
    fun subscription(
        @PathParam("id") id: Int,
        @QueryParam("time_interval_h") time: Int,
        @QueryParam("lon") lon: Float,
        @QueryParam("lat") lat: Float,
        ){
        subscriptionService.createSubscription(id,time,lat,lon)
            ?: Response.status(Response.Status.NOT_ACCEPTABLE)
                .entity("Duplicate of subscription")
                .build()

        Response.status(Response.Status.OK)
            .entity("OK")
            .build()
    }
    @PATCH
    @Path("/subscription/{id}")
    fun updateSubscription(
        @PathParam("id") id: Int,
        @QueryParam("time_interval_h") time: Int,
        @QueryParam("lon") lon: Float,
        @QueryParam("lat") lat: Float,
        @QueryParam("cancel") active: Boolean,
        ) {
        subscriptionService.updateSubscription(id, time, lon, lat, active)
            ?: Response.status(Response.Status.NOT_FOUND)
                .entity("Subscription with id doesn't exist")
                .build()

        Response.status(Response.Status.OK)
            .entity("OK")
            .build()
    }
}