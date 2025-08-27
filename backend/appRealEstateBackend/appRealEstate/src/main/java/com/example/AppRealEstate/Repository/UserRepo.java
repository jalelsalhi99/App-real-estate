package com.example.AppRealEstate.Repository;

import com.example.AppRealEstate.Entities.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepo {

    @Autowired
    private MongoTemplate mongoTemplate;



    public void save(User user) {
        mongoTemplate.save(user);
    }


}
