package com.ndtv.journalApp.repository;


import com.ndtv.journalApp.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.util.List;

@SpringBootTest
public class UserRepositoryImplTests {

    @Autowired
    private UserRepositoryImpl userRepositoryimpl;
   @Autowired
   private MongoTemplate mongoTemplate;
    @Test
    public void testSaveNewUser() {
        Query query = new Query();


        List<User> users =  mongoTemplate.find(query, User.class);

    }

}
