package com.ndtv.journalApp.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ndtv.journalApp.api.response.WeatherResponse;
import com.ndtv.journalApp.config.RedisConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class RedisService {
    @Autowired
    private RedisTemplate<String,String> redisTemplate;

    public <T> T get(String key, Class<T> entityclass) {
        try {
            Object o = redisTemplate.opsForValue().get(key);
            if(o!=null)
            {
                ObjectMapper mapper = new ObjectMapper();;
                return mapper.readValue(o.toString(), entityclass);
            }
            return null;
        } catch (JsonProcessingException e) {
            log.error("Exception ", e);
            return null;
        }
    }

    public void set(String key, Object value, Long ttl) {
        try {
            ObjectMapper mapper = new ObjectMapper();;
            String jsonValue = mapper.writeValueAsString(value);
            redisTemplate.opsForValue().set(key, jsonValue , ttl, TimeUnit.SECONDS);

        } catch (Exception e) {
            log.error("Exception ", e);
        }
    }
}
