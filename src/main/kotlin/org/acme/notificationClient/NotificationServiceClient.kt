package org.acme.notificationClient

import jakarta.enterprise.inject.Default
import jakarta.inject.Inject
import jakarta.ws.rs.Consumes
import jakarta.ws.rs.DELETE
import jakarta.ws.rs.GET
import jakarta.ws.rs.PATCH
import jakarta.ws.rs.POST
import jakarta.ws.rs.Path
import jakarta.ws.rs.PathParam
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response
import org.acme.openweather.ForecastItem
import org.acme.subscription.WeatherNotifyRequest
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient

@RegisterRestClient(configKey = "notification-service")
@Path("/api/v1/notification")
interface NotificationServiceClient {

    @POST
    @Path("/notify/{userId}")
    @Consumes(MediaType.APPLICATION_JSON)
    fun notifyUser(
        @PathParam("userId") userId: String,
        weather: WeatherNotifyRequest
    ): Response
}