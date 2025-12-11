import java.util.List;

public class WeatherResponse {
    public Main main;
    public Wind wind;
    public String name;
    public List<Weather> weather;
    public Rain rain;

    public static class Main {
        public double temp;
        public double feels_like;
        public double temp_min;
        public double temp_max;
        public int humidity;
        public int sea_level;
    }

    public static class Wind {
        public double speed;
        public int deg;
    }

    public static class Weather {
        public int id;
        public String main;
        public String description;
        public String icon;
    }

    public static class Rain{
        public double rain;
    }
}
