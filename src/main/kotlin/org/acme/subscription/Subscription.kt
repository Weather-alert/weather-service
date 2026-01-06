package org.acme.subscription

import IntervalTimer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import org.acme.WeatherService

/*
class Subscription(
    timeIntervalH: Int,
    active: Boolean,
    latLon: LatLon,
    var callback: () ->Unit
){
    private val scope = createUniqueScope()
    private val timer = IntervalTimer(scope)
    /*
    private fun parseIsoToLocalDateTime(isoString: String): LocalDateTime {
        // Standard ISO 8601 format
        return LocalDateTime.parse(isoString, DateTimeFormatter.ISO_DATE_TIME)
    }
    */

    // =========================== SETTERS ===================================================
    var latLon: LatLon = latLon
        set(value) {
            /*if ( value.outOfRange(field,0.05) ){
               setCityName(value)
            }
            */
             field = value
         }
    var active: Boolean = active
        set(value){
            if( field == true && value == false){
                stop()
            } else if( field == false && value == true){
                start()
            }
            field = value
        }
    var timeIntervalH: Int = timeIntervalH
        set(value) {
            val before = field
            field = value
            if (before != value) {
                stop()
                start()
            }
        }

    // ===============================Control functions===============================================
    fun start(){
        //val startDateTime = parseIsoToLocalDateTime(isoString)
        timer.start(intervalH = timeIntervalH, block = callback)
    }
    fun stop(){
        timer.stop()
    }

    fun toInfo(): SubscriptionInfo{
        return SubscriptionInfo(timeIntervalH, active, latLon)
    //    return SubscriptionInfo(timeIntervalH, active, latLon, "Ljubljana")
    }

    // ================================Private functions==============================================

    private fun createUniqueScope(): CoroutineScope {
        val job = Job()  // a new parent job
        return CoroutineScope(Dispatchers.IO + job)
    }
}
*/