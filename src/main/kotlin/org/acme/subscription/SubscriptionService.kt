package org.acme.subscription

import jakarta.enterprise.context.ApplicationScoped
import jakarta.enterprise.inject.Default
import jakarta.inject.Inject
import org.acme.WeatherService
import org.acme.test.TestApplicationScope

@ApplicationScoped
class SubscriptionService {

    @Inject
    @field: Default
    private lateinit var testApplicationScope: TestApplicationScope

    @Inject
    @field: Default
    private lateinit var weatherService: WeatherService

    // key: ID, value: Subscription class
    private val subscriptions = mutableMapOf<Int, Subscription>()

    fun createSubscription(id: Int, timeIntervalH: Int, lat: Float, lon: Float): Boolean?{
        // val isoString = "2025-12-11T15:00:00" // received from REST API

        if(subscriptions.get(id) != null) {

            print("Subscription :: null")
            return null // subscription already exists
        }
        subscriptions[id] = Subscription(
            weatherService = weatherService,
            timeIntervalH = timeIntervalH,
            active = true,
            latLon = LatLon(lat,lon),
            callback = { subscriptionCallback(id) },
        )
        subscriptions[id]!!.start()

        return true
    }
    fun updateSubscription(
        id: Int,
        timeIntervalH: Int? = null,
        lat: Float? = null,
        lon: Float? = null,
        active: Boolean? = null
    ): Boolean? {
        var sub = subscriptions[id] ?: return null

        timeIntervalH?.let { sub.timeIntervalH = it }
        lat?.let { lon?.let {
            sub.latLon = LatLon(lat, lon)
        } }
        active?.let { sub.active = it }

        subscriptions[id] = sub

        return true
    }
    fun deleteSubscription(id: Int): Boolean?{
        if (subscriptions.remove(id) == null){
            return null
        }
        return true
    }
    fun getSubscription(id: Int): SubscriptionInfo?{
        return subscriptions.get(id)?.toInfo()
    }
    fun getSubscriptions(): List<Int> {
        return subscriptions.keys.toList()
    }

    fun subscriptionCallback(id: Int){
        testApplicationScope.inc()
    }

}