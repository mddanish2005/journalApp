package com.ndtv.journalApp.api.response;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@Component
public class WeatherResponse {

    private Current current;

    @Data
    public static class Current {

        private int temperature;

        @JsonProperty("weather_descriptions")
        private List<String> weatherDescriptions;

        @JsonProperty(" wind_speed")
        private int windSpeed;

        @JsonProperty("feelslike")
        private int feelsLike;


    }

}