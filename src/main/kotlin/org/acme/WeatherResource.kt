package org.acme

import jakarta.enterprise.context.RequestScoped
import jakarta.enterprise.inject.Default
import jakarta.inject.Inject
import jakarta.ws.rs.DELETE
import jakarta.ws.rs.GET
import jakarta.ws.rs.PATCH
import jakarta.ws.rs.POST
import jakarta.ws.rs.Path
import jakarta.ws.rs.PathParam
import jakarta.ws.rs.QueryParam
import jakarta.ws.rs.core.Response
import org.acme.openweather.WeatherResponse
import org.acme.subscription.Subscription
import org.acme.subscription.SubscriptionService

@RequestScoped
@Path("/api/v1/weather")
class WeatherResource {

    @Inject
    @field:Default
    private lateinit var weatherService: WeatherService

    @Inject
    @field:Default
    private lateinit var subscriptionService: SubscriptionService

    @GET
    @Path("")
    fun fetchWeather(
        @QueryParam("lon") lon: Float,
        @QueryParam("lat") lat: Float,
        ): Response {
        val weather = weatherService.getWeather(lat,lon)
        return if(weather == null){
            Response.status(Response.Status.NOT_FOUND).entity("Weather couldn't be fetched").build()
        }else{
            Response.ok(weather).build()
        }
    }
    @GET
    @Path("/subscription/{id}")
    fun getSubscription(
        @PathParam("id") id: String
    ): Response {
        val subscription = subscriptionService.getSubscription(id)

        return if (subscription == null) {
            Response.status(Response.Status.NOT_FOUND).build()
        } else {
            Response.ok(subscription).build()
        }
    }

    @GET
    @Path("/subscription")
    fun returnSubscriptions(): List<Subscription>{
        return subscriptionService.getSubscriptions()
    }

    @POST
    @Path("/subscription/{id}")
    fun createSubscription(
        @PathParam("id") id: String,
        @QueryParam("timeIntervalH") time: Int,
        @QueryParam("lon") lon: Float,
        @QueryParam("lat") lat: Float,
        @QueryParam("active") active: Boolean,
        ): Response {
            return if (subscriptionService.createSubscription(id, time, lat, lon, active) == null) {
                Response.status(Response.Status.NOT_ACCEPTABLE)
                    .entity("Duplicate of subscription")
                    .build()
            } else {
                Response.ok("Created Subscription $id").build()
            }
        }
    @PATCH
    @Path("/subscription/{id}")
    fun updateSubscription(
        @PathParam("id") id: String,
        @QueryParam("timeIntervalH") time: Int,
        @QueryParam("lon") lon: Float,
        @QueryParam("lat") lat: Float,
        @QueryParam("active") active: Boolean,
        ): Response {
        return if (subscriptionService.updateSubscription(
                    id,
                    timeIntervalH = time,
                    lon = lon,
                    lat = lat,
                    active = active
                ) == null
            ) {
                Response.status(Response.Status.NOT_FOUND)
                    .entity("Subscription with $id doesn't exist")
                    .build()
            } else {
                Response.status(Response.Status.OK)
                    .entity("Updated subscription $id")
                    .build()
            }
    }
    @DELETE
    @Path("/subscription/{id}")
    fun deleteSubscription(@PathParam("id") id: String): Response{
        return if (subscriptionService.deleteSubscription(id) == null) {
            Response.status(Response.Status.NOT_FOUND)
                .entity("Subscription with id doesn't exist")
                .build()
        } else {
            Response.status(Response.Status.OK)
                .entity("DELETED subscription: ${id}")
                .build()
        }
    }
}