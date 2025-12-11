// Java program to fetch current weather data from https://openweathermap.org/current API

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import tools.jackson.databind.ObjectMapper;

public class CurrentWeatherData {
    static void main(String[] args) throws Exception {

        // Get lat, lon and API key from command line input
        String units = "metric";
        double lat = Double.parseDouble(args[0]);
        double lon = Double.parseDouble(args[1]);
        String apiKey = args[2];

        // Set url from vars
        String url = String.format("https://api.openweathermap.org/data/2.5/weather?lat=%f&lon=%f&appid=%s&units=%s",lat,lon, apiKey, units);
        HttpResponse<String> response;
        try (HttpClient client = HttpClient.newHttpClient()) {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .build();

            // Get response from API
            response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Use Jackson ObjectMapper class to deserialize JSON string into Java object
            ObjectMapper mapper = new ObjectMapper();
            WeatherResponse weather = mapper.readValue(response.body(), WeatherResponse.class);

            // System.out.println("JSON Response :" + response.body());

            // Print deserialize JSON
            System.out.println("Location : " + weather.name);

            // Get weather description from first item in array if not empty
            if (weather.weather != null && !weather.weather.isEmpty()) {
                WeatherResponse.Weather w = weather.weather.getFirst();
                System.out.println("Current Weather : " + w.main);
                System.out.println("Current Weather Description : " + w.description);
            }
            System.out.println("Temperature : " + weather.main.temp);

            // Print rain if available
            if (weather.rain != null) {
                System.out.println("Rain: " + weather.rain.rain + "mm");
            }

            System.out.println("Wind Speed: " + weather.wind.speed);
            System.out.println("Wind Direction: " + weather.wind.deg + "°");
        }
    }
}