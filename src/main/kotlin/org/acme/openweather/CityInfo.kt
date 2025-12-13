package org.acme.openweather

data class CityInfo(var name: String)

typealias CityResponse = List<CityInfo>
/*
data class CityResponse(val list: List<CityName>){
    var name: String =  list[0].name
        get() = list[0].name

        set(value) {
            field = value
        }

}
data class CityName(val name: String)
*/
