package org.acme.subscription

import IntervalTimer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import org.acme.WeatherService

class Subscription(
    private val weatherService: WeatherService,
    timeIntervalH: Int,
    active: Boolean,
    latLon: LatLon,
    var callback: () ->Unit
){
    private val scope = createUniqueScope()
    private val timer = IntervalTimer(scope)
    private var cityName: String = weatherService.getCity(latLon.lat, latLon.lon).name

    /*
    private fun parseIsoToLocalDateTime(isoString: String): LocalDateTime {
        // Standard ISO 8601 format
        return LocalDateTime.parse(isoString, DateTimeFormatter.ISO_DATE_TIME)
    }
    */

    // =========================== SETTERS ===================================================
    var latLon: LatLon = latLon
        set(value) {
            if ( value.outOfRange(field,0.05) ){
               setCityName(value)
            }
             field = value
        // must use 'field' to refer to backing property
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
        return SubscriptionInfo(timeIntervalH, active, latLon, cityName)
    //    return SubscriptionInfo(timeIntervalH, active, latLon, "Ljubljana")
    }

    // ================================Private functions==============================================
    private fun setCityName(value: LatLon){
        cityName = weatherService.getCity(value.lat,value.lon).name
    }

    private fun createUniqueScope(): CoroutineScope {
        val job = Job()  // a new parent job
        return CoroutineScope(Dispatchers.IO + job)
    }
}
