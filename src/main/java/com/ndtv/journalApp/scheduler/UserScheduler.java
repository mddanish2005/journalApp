package com.ndtv.journalApp.scheduler;

import com.ndtv.journalApp.AppCache.AppCache;
import com.ndtv.journalApp.entity.JournalEntry;
import com.ndtv.journalApp.entity.User;
import com.ndtv.journalApp.enums.Sentiment;
import com.ndtv.journalApp.repository.UserRepositoryImpl;
import com.ndtv.journalApp.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class UserScheduler {

    @Autowired
    private UserRepositoryImpl userRepository;
    @Autowired
    private EmailService emailService;
    @Autowired
    private AppCache appCache;

    @Scheduled(cron = "0 * * * * *")
   public void fetchUsersAndSendEmail()
   {
       List<User> userForSA = userRepository.getUserForSA();
       for(User user : userForSA)
       {
           List<JournalEntry> journalEntries = user.getJournalEntries();
           List<Sentiment> sentiments = journalEntries.stream().filter(x -> x.getDate().isAfter(LocalDateTime.now().minus(7, ChronoUnit.DAYS))).map(m -> m.getSentiment()).collect(Collectors.toList());
           Map<Sentiment,Integer> sentimentCounts = new HashMap<>();

           for(Sentiment sentiment : sentiments)
           {
               if(sentiment != null)
               {
                   sentimentCounts.put(sentiment,sentimentCounts.getOrDefault(sentiment,0)+1);
               }
           }
           Sentiment mostFrequentSentiment =  null;
           Integer maxCount = 0;
           for(Map.Entry<Sentiment,Integer> entry : sentimentCounts.entrySet()){
                if(entry.getValue()>maxCount)
                {
                    maxCount = entry.getValue();
                    mostFrequentSentiment = entry.getKey();
                }
           }

           if(mostFrequentSentiment != null) {

               System.out.println("hello"+LocalDateTime.now());
           }
       }
   }

   @Scheduled(cron = "0 * * * * *")
   public void clearAppCache()
   {
      appCache.init();
   }

}
