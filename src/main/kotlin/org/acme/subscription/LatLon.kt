package org.acme.subscription

data class LatLon(val lat: Float, val lon: Float){
    /**
     * Checks if the other LatLon is within the given range.
     * @param other the other LatLon to compare
     * @param range the allowed deviation in degrees
     */
    fun outOfRange(other: LatLon, range: Double = 0.1): Boolean {
        val latDiff = kotlin.math.abs(this.lat - other.lat)
        val lonDiff = kotlin.math.abs(this.lon - other.lon)

        if (latDiff > range || lonDiff > range) {
            return true
            // println("Out of range! Δlat=$latDiff, Δlon=$lonDiff")
        }
        // println("Within range. Δlat=$latDiff, Δlon=$lonDiff")
        return false
    }
}
