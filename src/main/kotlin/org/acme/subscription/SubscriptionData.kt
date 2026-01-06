package org.acme.subscription

import java.time.Instant
import java.time.temporal.ChronoUnit

class Subscription(
    active: Boolean,
    timeIntervalH: Int,
    var latLon: LatLon,
){
    lateinit var nextTrigger: Instant

    var timeIntervalH: Int = timeIntervalH
        set(value) {
            field = value
            setNextTrigger()
        }
    var active: Boolean = active
        set(value){
            if( field == true && value == false){
                setNextTrigger()
            } else if( field == false && value == true){
                setNextTrigger()
            }
            field = value
        }

    init {
        setNextTrigger()
    }

    fun toInfo(): SubscriptionInfo {
        return SubscriptionInfo(
            timeIntervalH = timeIntervalH,
            active = active,
            latLon = latLon,
        )
    }

    private fun setNextTrigger(){
        // TEST CODE
        nextTrigger = Instant.now().plus(timeIntervalH.toLong(), ChronoUnit.SECONDS)

        // TODO  PROD CODE
        // nextTrigger = Instant.now().plus(timeIntervalH.toLong(), ChronoUnit.HOURS)

    }
}