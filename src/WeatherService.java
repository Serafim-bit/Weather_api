import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;


public class WeatherService {

    private static final String BASE_URL = "https://api.openweathermap.org/data/2.5/weather";
    HttpClient client = HttpClient.newHttpClient();
    private final String API_KEY = "b5e6d8ad4728880c90939896fca1eedc";

    public String getWeatherByCity(String city) throws Exception{
        String URL = BASE_URL + "?q=" + city + "&appid=" + API_KEY + "&units=metric&lang=ru";

        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(URL)).GET().build();

        HttpResponse<String> response = client.send(request,
                HttpResponse.BodyHandlers.ofString());

        if (response.statusCode()==200){
            return response.body();
        }
        else{
            throw new Exception("API Error" + response.statusCode());
        }
    }
}
