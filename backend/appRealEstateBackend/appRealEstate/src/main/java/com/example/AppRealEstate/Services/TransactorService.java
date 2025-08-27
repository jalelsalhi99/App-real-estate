package com.example.AppRealEstate.Services;

import com.example.AppRealEstate.Entities.Offer;
import com.example.AppRealEstate.Entities.Transactor;
import com.example.AppRealEstate.Repository.TransactorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TransactorService {

    @Autowired
    private TransactorRepo transactorRepo;

    @Autowired
    private MongoTemplate mongoTemplate;

    public void saveTrans(Transactor transactor) {
        transactorRepo.saveTransactor(transactor);
    }

    public List<Transactor> getAllTransactors() {
        return transactorRepo.getAllTransactors();
    }

    public void updateTransactor(String id, Transactor transactor) {
        transactorRepo.updateTransactor(id, transactor);
    }

    public void deleteTransactorById(String id) {
        transactorRepo.deleteTransactor(id);
    }

    // Ajouter une offre avec vérification d’abonnement
    public void addOfferToTransactor(String transactorId, Offer newOffer) {
        Transactor transactor = mongoTemplate.findById(transactorId, Transactor.class);

        if (transactor == null) {
            throw new RuntimeException("Transactor introuvable");
        }

        if (transactor.getOffers() == null) {
            transactor.setOffers(new ArrayList<>());
        }

        if (!transactor.isSubscribed() && transactor.getOffers().size() >= 2) {
            throw new RuntimeException("Vous n'êtes pas abonné. Pour poster plus de 2 offres, veuillez vous abonner.");
        }

        transactor.getOffers().add(newOffer);
        mongoTemplate.save(transactor);
    }

    // Activer l’abonnement
    public void SubscribedTransactor(String transactorId) {
        Transactor transactor = mongoTemplate.findById(transactorId, Transactor.class);
        if (transactor == null) {
            throw new RuntimeException("Transactor introuvable");
        }
        transactor.setSubscribed(true);
        mongoTemplate.save(transactor);
    }

    // Vérifier si abonné
    public boolean isSubscribed(String transactorId) {
        Transactor transactor = mongoTemplate.findById(transactorId, Transactor.class);
        if (transactor == null) {
            throw new RuntimeException("Transactor introuvable");
        }
        return transactor.isSubscribed();
    }
}
