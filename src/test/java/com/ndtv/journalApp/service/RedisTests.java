package com.ndtv.journalApp.service;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class RedisTests {
    @Autowired
    private RedisTemplate redisTemplate;

    @Test
    @Disabled
    public void redistemplate()
    {
        Object o = redisTemplate.opsForValue().get("email");
        int x = 0;
        redisTemplate.opsForValue().set("name","ram");
        Object g = redisTemplate.opsForValue().get("name");
        int yv = 0;

    }


}
