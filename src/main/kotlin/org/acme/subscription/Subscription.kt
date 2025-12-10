package org.acme.subscription

data class Subscription(
    var time_interval_h: Int,
    var active: Boolean,
    var latLon: LatLon,
)

data class LatLon(val lat: Float, val lon: Float)