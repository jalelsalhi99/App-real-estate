package com.example.AppRealEstate.Services;

import com.example.AppRealEstate.Entities.EnumStatus;
import com.example.AppRealEstate.Entities.Offer;
import com.example.AppRealEstate.Repository.OfferRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OfferService {

    @Autowired

    private  OfferRepo offerRepo;

    public void saveOffer(Offer offer) {
        System.out.println("Saving offer: " + offer.toString());
        offerRepo.saveOffer(offer);
    }

    public List<Offer> getAllOffers() {
        return offerRepo.getAllOffers();
    }

    public List<Offer> getAllAcceptedOffers() {
        return offerRepo.getAllOffers().stream().filter(offer -> offer.getStatus() == EnumStatus.ACCEPTED).toList();
    }

    public List<Offer> getAllAcceptedAndSoldOffers() {
        return offerRepo.getAllOffers().stream().filter(offer ->
                offer.getStatus() == EnumStatus.ACCEPTED || offer.getStatus() == EnumStatus.SOLD)
                .toList();
    }

    public List<Offer> listOffersByTransactorId(String transactorId) {
        return offerRepo.getAllOffers().stream().filter(offer -> transactorId.equals(offer.getTransactorId())).toList();
    }

    public void updateOffer(Offer offer) {
        offerRepo.updateOffer(offer);
    }

    public void deleteOfferById(String id) {
        offerRepo.deleteOffer(id);
    }


    public void treatOffer(String id , EnumStatus status) {
        Offer offer = offerRepo.getOfferById(id);
        if (offer != null) {
            offer.setStatus(status);
            offerRepo.updateOffer(offer);
        }
    }

    public Offer getOfferById(String id) {
        return offerRepo.getOfferById(id);
    }
}
