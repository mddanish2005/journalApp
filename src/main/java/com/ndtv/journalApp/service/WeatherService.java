package com.ndtv.journalApp.service;


import com.ndtv.journalApp.AppCache.AppCache;
import com.ndtv.journalApp.api.response.WeatherResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {
    @Autowired
    private WeatherResponse weatherResponse;
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private RedisService redisService;
    @Autowired
    private AppCache appCache;
    @Value("${Weather.Api.key}")
    public String apiKey;


    public WeatherResponse getWeather(String city) {
        WeatherResponse response1 = redisService.get("weather_of_" + city, WeatherResponse.class);
        if (response1 != null)
            return response1;
        else {
            String finalAPI = appCache.appCache.get("weatherApi").replace("<city>", city).replace("<apiKey>", apiKey);
            ResponseEntity<WeatherResponse> response = restTemplate.exchange(finalAPI, HttpMethod.GET, null, WeatherResponse.class);
            WeatherResponse body = response.getBody();
            if (body != null)
                redisService.set("weather_of_" + city, body, 300L);
            return body;
        }

    }
}
