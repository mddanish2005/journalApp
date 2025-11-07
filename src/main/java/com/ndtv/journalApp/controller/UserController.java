package com.ndtv.journalApp.controller;

import com.ndtv.journalApp.api.response.WeatherResponse;
import com.ndtv.journalApp.entity.JournalEntry;
import com.ndtv.journalApp.entity.User;
import com.ndtv.journalApp.service.JournalEntryService;
import com.ndtv.journalApp.service.UserService;
import com.ndtv.journalApp.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;


//at least one mapping is necessary

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private JournalEntryService journalEntryService;
    @Autowired
    private WeatherService weatherService;


    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user)
    {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

         User userInDb = userService.findUserByUserName(auth.getName());
             if(userInDb!=null)
             {
                 userInDb.setUserName(user.getUserName());
                 userInDb.setPassword(user.getPassword());
                 userInDb.setEmail(user.getEmail());
                 userInDb.setSentimentAnalysis(user.isSentimentAnalysis());
                 userService.registerUser(userInDb);
                 return new ResponseEntity<>(HttpStatus.OK);
             }
             return new ResponseEntity<>( HttpStatus.NOT_FOUND);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteUser()
    {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User userInDb = userService.findUserByUserName(auth.getName());
        List<JournalEntry> entries = userInDb.getJournalEntries();
        for (JournalEntry entry : entries) {
            journalEntryService.deleteById(entry.getId());
        }

        userService.deleteUserById(userInDb.getId());

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping
    public ResponseEntity<?> greeting()
    {  Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String greeting = "";
        WeatherResponse response = weatherService.getWeather("Mumbai");
        if(response!=null)
        {
             greeting = " Weather feels like: "+response.getCurrent().getFeelsLike();
        }

        return new ResponseEntity<String>(" Hi "+ auth.getName() + greeting , HttpStatus.OK);
    }
}
