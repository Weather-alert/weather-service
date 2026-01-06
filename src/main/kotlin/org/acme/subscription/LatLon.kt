package org.acme.subscription

import jakarta.persistence.Embeddable

@Embeddable
data class LatLon(var lat: Float, var lon: Float){
    // Hibernate requires a no-arg constructor — the default values already serve this
    constructor() : this(0f, 0f)
}
