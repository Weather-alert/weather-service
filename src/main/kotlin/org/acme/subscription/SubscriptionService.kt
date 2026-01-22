package org.acme.subscription

import io.quarkus.scheduler.Scheduled
import jakarta.enterprise.context.ApplicationScoped
import jakarta.enterprise.inject.Default
import jakarta.inject.Inject
import org.acme.WeatherService
import org.acme.notificationClient.NotificationService
import java.time.Instant

@ApplicationScoped
class SubscriptionService {

    @Inject
    @field: Default
    private lateinit var weatherService: WeatherService

    @Inject
    @field: Default
    private lateinit var notificationServiceClient: NotificationService

    @Inject
    @field: Default
    private lateinit var subscriptionRepository: SubscriptionRepository


    fun createSubscription(id: String, timeIntervalH: Int, lat: Float, lon: Float, active: Boolean): Boolean?{
        // val isoString = "2025-12-11T15:00:00" // received from REST API

        if(subscriptionRepository.get(id) != null) {
            // subscription with this ID already exists
            println("Subscription :: null")
            return null
        }
        subscriptionRepository.create(
            Subscription(
                userId = id,
                timeIntervalH = timeIntervalH,
                active = active,
                latLon = LatLon(lat,lon),
            )
        )

        println("Created Subscription with interval: ${subscriptionRepository.get(id)?.timeIntervalH} H")
        return true
    }

    fun updateSubscription(
        id: String,
        timeIntervalH: Int? = null,
        lat: Float? = null,
        lon: Float? = null,
        active: Boolean? = null
    ): Boolean? {
        val sub = subscriptionRepository.get(id) ?: return null

        timeIntervalH?.let { sub.timeIntervalH = it }
        lat?.let { lon?.let {
            sub.latLon = LatLon(lat, lon)
        } }
        active?.let { sub.active = it }
        sub.setNextTrigger()

        subscriptionRepository.update(sub)

        return true
    }

    fun deleteSubscription(id: String): Boolean?{
        return if(subscriptionRepository.delete(id) == false) null else true
    }

    fun getSubscription(id: String): SubscriptionInfo?{
        return subscriptionRepository.get(id)?.toInfo()
    }

    fun getSubscriptions(): List<Subscription> {
        return subscriptionRepository.listAll()
    }

    @Scheduled(every="5s")
    fun tick(){
        println("tick")
        subscriptionRepository.getActiveSubscriptions().forEach { sub->
            val now = Instant.now()
            if(now.isAfter(sub.nextTrigger)){
                subscriptionCallback(sub.userId)

            }

        }
    }
    fun subscriptionCallback(id: String) {
        if (subscriptionRepository.get(id) == null) {
            println("subscription with id: $id doesn't exist")
            return
        }

        val latLon = subscriptionRepository.get(id)!!.latLon
        val weather = weatherService.getWeather(latLon.lat, latLon.lon)
        val city = weatherService.getCity(latLon.lat, latLon.lon)
        if(weather == null) {
            println("Weather cannot be fetched it is null")
            return
        }
        val req = WeatherNotifyRequest(weather.list.first(), city)
        if(notificationServiceClient.notifyUser(id, req) == false) {
            return
        }
        println("notified $id")

        if(subscriptionRepository.updateNextTrigger(id) == false)
            println("faled to update next trigger for $id")

    }


}