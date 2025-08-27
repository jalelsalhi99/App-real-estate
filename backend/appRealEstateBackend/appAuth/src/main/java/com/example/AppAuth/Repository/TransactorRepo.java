package com.example.AppAuth.Repository;
import com.example.AppAuth.Entities.Transactor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TransactorRepo {

    @Autowired
    private MongoTemplate mongoTemplate;

    public void saveTransactor(Transactor transactor) {
        mongoTemplate.save(transactor);

    }

    public List<Transactor> getAllTransactors() {
        return mongoTemplate.findAll(Transactor.class);
    }


    public void updateTransactor(String id, Transactor newTransactor) {
        Transactor existing = mongoTemplate.findById(id, Transactor.class);
        if (existing != null) {
            existing.setFirstName(newTransactor.getFirstName());
            existing.setLastName(newTransactor.getLastName());
            existing.setEmail(newTransactor.getEmail());
            existing.setPassword(newTransactor.getPassword());
            existing.setBirthday(newTransactor.getBirthday());
            existing.setPhoneNumber(newTransactor.getPhoneNumber());
            existing.setAddress(newTransactor.getAddress());
            existing.setSubscribed(newTransactor.isSubscribed());
            existing.setOffers(newTransactor.getOffers());
            mongoTemplate.save(existing);
        }
    }

    public void deleteTransactor(String transactorId) {
        Transactor transactor = mongoTemplate.findById(transactorId, Transactor.class);
        if (transactor != null) {
            mongoTemplate.remove(transactor);
        }
    }

    public Transactor getTransactorById(String id) {
        return mongoTemplate.findById(id, Transactor.class);
    }

    public Transactor getTransactorByEmail(String email) {
        return mongoTemplate.findOne(
                new Query(
                        Criteria.where("email").is(email)),
                Transactor.class);
    }
}
