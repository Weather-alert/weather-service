package org.acme.notificationClient

import jakarta.enterprise.context.ApplicationScoped
import jakarta.enterprise.context.RequestScoped
import jakarta.ws.rs.core.Response
import org.acme.openweather.ForecastItem
import org.acme.subscription.WeatherNotifyRequest
import org.eclipse.microprofile.rest.client.inject.RestClient
import org.intellij.lang.annotations.JdkConstants

@ApplicationScoped
class NotificationService(
    @RestClient
    private val client: NotificationServiceClient
){
    fun notifyUser(userId: String, weather: WeatherNotifyRequest): Boolean?{
        return try {
            client.notifyUser(userId, weather)
            true
        } catch(e: Exception){
            println("cant notify user $userId")
            false
        }
    }
}