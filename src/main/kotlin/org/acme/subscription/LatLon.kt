package org.acme.subscription

import jakarta.persistence.Embeddable

@Embeddable
data class LatLon(val lat: Float, val lon: Float){
    constructor() : this(0f, 0f)
}
