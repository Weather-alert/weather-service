package org.acme.subscription

import io.quarkus.scheduler.Scheduled
import jakarta.enterprise.context.ApplicationScoped
import jakarta.enterprise.inject.Default
import jakarta.inject.Inject
import org.acme.WeatherService
import org.acme.notificationClient.NotificationService
import org.acme.test.TestApplicationScope
import org.eclipse.microprofile.context.ManagedExecutor
import org.jetbrains.annotations.Async
import java.time.Instant

@ApplicationScoped
class SubscriptionService {

    @Inject
    @field: Default
    private lateinit var testApplicationScope: TestApplicationScope

    @Inject
    @field: Default
    private lateinit var weatherService: WeatherService

    @Inject
    @field: Default
    private lateinit var notificationServiceClient: NotificationService

    // key: userId, value: Subscription class
    private val subscriptions = mutableMapOf<String, Subscription>()

    fun createSubscription(id: String, timeIntervalH: Int, lat: Float, lon: Float, active: Boolean): Boolean?{
        // val isoString = "2025-12-11T15:00:00" // received from REST API

        if(subscriptions.get(id) != null) {
            // subscription with this ID already exists
            println("Subscription :: null")
            return null
        }
        subscriptions[id] = Subscription(
            timeIntervalH = timeIntervalH,
            active = active,
            latLon = LatLon(lat,lon),
        )

        println("Created Subscription with interval: ${subscriptions[id]?.timeIntervalH} H")
        return true
    }

    fun updateSubscription(
        id: String,
        timeIntervalH: Int? = null,
        lat: Float? = null,
        lon: Float? = null,
        active: Boolean? = null
    ): Boolean? {
        val sub = subscriptions[id] ?: return null

        timeIntervalH?.let { sub.timeIntervalH = it }
        lat?.let { lon?.let {
            sub.latLon = LatLon(lat, lon)
        } }
        active?.let { sub.active = it }

        subscriptions[id] = sub

        return true
    }

    fun deleteSubscription(id: String): Boolean?{
        return if(subscriptions.remove(id) == null) null else true
    }

    fun getSubscription(id: String): SubscriptionInfo?{
        return subscriptions.get(id)?.toInfo()
    }

    fun getSubscriptions(): List<String> {
        return subscriptions.keys.toList()
    }

    fun getActive() = subscriptions.filter { sub-> sub.value.active == true }

    @Scheduled(every="5s")
    fun tick(){
        println("tick")
        getActive().forEach { sub->
            val now = Instant.now()
            if(now.isAfter(sub.value.nextTrigger)){
                subscriptionCallback(sub.key)
            }

        }
    }
    fun subscriptionCallback(id: String) {
        if (subscriptions[id] == null) {
            println("subscription with id: $id doesn't exist")
            return
        }

        val latLon = subscriptions[id]!!.latLon
        val weather = weatherService.getWeather(latLon.lat, latLon.lon)
        val city = weatherService.getCity(latLon.lat, latLon.lon)
        if(weather == null) {
            println("Weather cannot be fetched it is $weather")
            return
        }
        val req = WeatherNotifyRequest(weather.list.first(), city)
        notificationServiceClient.notifyUser(id, req)
        println("notified $id")

    }


}