package com.ndtv.journalApp.AppCache;

import com.ndtv.journalApp.entity.Config;
import com.ndtv.journalApp.repository.ConfigRepository;
import jakarta.annotation.PostConstruct;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Component
public class AppCache {

    @Autowired
    public ConfigRepository configRepository;

    public Map<String, String> appCache;

    @PostConstruct
    public void init() {
        appCache = new HashMap<>();
        List<Config> all = configRepository.findAll();
        for (Config c : all) {
            appCache.put(c.getKey(), c.getValue());
        }

    }

}
