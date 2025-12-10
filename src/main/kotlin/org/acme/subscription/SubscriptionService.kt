package org.acme.subscription

import jakarta.enterprise.context.ApplicationScoped

@ApplicationScoped
class SubscriptionService {
    // key: ID, value: Subscription
    private val subscriptions = mutableMapOf<Int, Subscription>()

    fun createSubscription(id: Int, time_interval_h: Int, lat: Float, lon: Float): Boolean?{

        if(subscriptions.get(id) != null) {
            // subscription already exists
            return null
        }
        subscriptions[id] = Subscription(
            time_interval_h = time_interval_h,
            active = true,
            latLon = LatLon(lat,lon)
        )
        return true
    }
    fun updateSubscription(
        id:Int, time_interval_h: Int? = null, lat: Float? = null, lon: Float? = null, active: Boolean? = null
    ): Boolean? {
        var sub = subscriptions[id] ?: return null

        time_interval_h?.let { sub.time_interval_h = it }
        lat?.let { lon?.let { sub.latLon = LatLon(lat, lon) } }
        active?.let { sub.active = it }
        subscriptions[id] = sub

        return true
    }

    fun getSubscription(id: Int): Subscription?{
        return subscriptions.get(id)
    }
}