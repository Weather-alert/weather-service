package org.acme.subscription

data class SubscriptionInfo(
    var timeIntervalH: Int,
    var active: Boolean,
    var latLon: LatLon,
    var cityName: String,
)
