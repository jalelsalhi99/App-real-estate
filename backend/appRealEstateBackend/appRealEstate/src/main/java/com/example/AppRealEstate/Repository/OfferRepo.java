package com.example.AppRealEstate.Repository;

import com.example.AppRealEstate.Entities.Offer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OfferRepo {

    @Autowired

    private MongoTemplate mongoTemplate;

    public void saveOffer(Offer offer) {
        mongoTemplate.save(offer);
    }

    public List<Offer> getAllOffers() {
        return mongoTemplate.findAll(Offer.class);
    }

    public void updateOffer(Offer updatedOffer) {
        Offer existing = mongoTemplate.findById(updatedOffer.getId() , Offer.class);
        if (existing != null) {
            existing.setTitle(updatedOffer.getTitle());
            existing.setSurface(updatedOffer.getSurface());
            existing.setPrice(updatedOffer.getPrice());
            existing.setDescription(updatedOffer.getDescription());
            existing.setNegotiation(updatedOffer.getNegotiation());
            existing.setStatus(updatedOffer.getStatus());
            existing.setTransactorId(updatedOffer.getTransactorId());
            existing.setAttachedFiles(updatedOffer.getAttachedFiles());
            mongoTemplate.save(existing);
        }
    }

    public void deleteOffer(String offerId) {
        Offer offer = mongoTemplate.findById(offerId, Offer.class);
        if (offer != null) {
            mongoTemplate.remove(offer);
        }
    }

    public Offer getOfferById(String id) {

        return mongoTemplate.findById(id, Offer.class);
    }

}
