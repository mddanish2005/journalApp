package com.ndtv.journalApp.repository;

import com.ndtv.journalApp.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.util.List;

public class UserRepositoryImpl {
    @Autowired
    private MongoTemplate mongoTemplate;

    public List<User> getUserForSA()
    {
        Query query = new Query();
        query.addCriteria(
                Criteria.where("email")
                        .exists(true)
                        .ne("")
                        .ne(null)
                        .regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
                        .and("sentimentAnalysis").is(true)
        );



        return mongoTemplate.find(query, User.class);

    }




}
