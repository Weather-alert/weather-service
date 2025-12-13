import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.QueryParam
import org.acme.openweather.CityInfo
import org.acme.openweather.CityResponse
import org.acme.openweather.WeatherResponse
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient

@RegisterRestClient(baseUri = "https://api.openweathermap.org")
interface OpenWeatherClient {

    @GET
    @Path("/data/2.5/forecast")
    fun getWeather(
        @QueryParam("lon") lon: Float,
        @QueryParam("lat") lat: Float,
        @QueryParam("appid") key: String
    ) : WeatherResponse

    @GET
    @Path("/geo/1.0/reverse")
    fun getCityName(
        @QueryParam("lon") lon: Float,
        @QueryParam("lat") lat: Float,
        @QueryParam("appid") key: String
    ) : CityResponse
}