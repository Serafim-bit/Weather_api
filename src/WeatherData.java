import org.json.JSONObject;

public class WeatherData {
    private String city;
    private String description;
    private double temperature;
    private double feelsLike;
    private int humidity;
    private double windSpeed;


    public static WeatherData fromJson(String json){
        JSONObject obj = new JSONObject(json);
        WeatherData data = new WeatherData();
        data.city = obj.getString("name");
        data.description = obj.getJSONArray("weather").getJSONObject(0).getString("description");
        data.temperature = obj.getJSONObject("main").getDouble("temp");
        data.feelsLike = obj.getJSONObject("main").getDouble("feels_like");
        data.humidity = obj.getJSONObject("main").getInt("humidity");

        return data;
    }

    @Override
    public String toString() {
        return String.format(
                "Город: %s\n" +
                        "Температура: %.1f°C (ощущается как %.1f°C)\n" +
                        "Погода: %s\n" +
                        "Влажность: %d%%\n" +
                        "Ветер: %.1f м/с",
                city, temperature, feelsLike, description, humidity, windSpeed
        );
    }
}

