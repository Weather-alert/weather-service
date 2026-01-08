package org.acme.subscription

import jakarta.persistence.Embedded
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.transaction.Transactional
import jakarta.ws.rs.SeBootstrap
import java.time.Instant
import java.time.temporal.ChronoUnit

@Entity
@Table(name="subscriptions")
class Subscription(
    @Id
    val userId: String = "",

    var active: Boolean = false,

    var timeIntervalH: Int = 5,

    @Embedded
    var latLon: LatLon = LatLon(),

    var nextTrigger: Instant = Instant.now()
){
    fun toInfo(): SubscriptionInfo {
        return SubscriptionInfo(
            timeIntervalH = timeIntervalH,
            active = active,
            latLon = latLon,
        )
    }

    fun setNextTrigger(){
        // TEST CODE
        nextTrigger = Instant.now().plus(timeIntervalH.toLong(), ChronoUnit.SECONDS)

        // TODO  PROD CODE
        // nextTrigger = Instant.now().plus(timeIntervalH.toLong(), ChronoUnit.HOURS)

    }
}