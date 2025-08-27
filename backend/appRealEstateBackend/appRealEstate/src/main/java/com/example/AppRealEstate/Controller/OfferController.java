package com.example.AppRealEstate.Controller;

import com.example.AppRealEstate.Entities.EnumStatus;
import com.example.AppRealEstate.Entities.Offer;
import com.example.AppRealEstate.Services.OfferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping ("/offer")
@CrossOrigin(origins = "http://localhost:4200")
public class OfferController {

    @Autowired
    private OfferService offerService;


    @PostMapping ("/createOffer")
    public void createOffer(@RequestBody Offer offer) {

        offerService.saveOffer(offer);
    }
    @GetMapping ("/getAllOffers")
    public List<Offer> getAllOffers() {
        return offerService.getAllOffers();
    }

    @GetMapping ("/getAllAcceptedOffers")
    public List<Offer> getAllAcceptedOffers() {
        return offerService.getAllAcceptedOffers();
    }

    @GetMapping ("/getAllAcceptedAndSoldOffers")
    public List<Offer> getAllAcceptedAndSoldOffers() {
        return offerService.getAllAcceptedAndSoldOffers();
    }

    @GetMapping ("/listOffersByTransactorId/{transactorId}")
    public List<Offer> listOffersByTransactorId(@PathVariable String transactorId) {
        return offerService.listOffersByTransactorId(transactorId);
    }

    @GetMapping ("/getOfferById/{offerId}")
    public Offer getOfferById(@PathVariable String offerId) {
        return offerService.getOfferById(offerId);
    }

    @PutMapping ("/updateOffer")
    public ResponseEntity<Void> updateOffer (@RequestBody Offer offer) {
        offerService.updateOffer(offer);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping ("/deleteOffer/{offerId}")
    public void deleteOffer(@PathVariable String offerId) {
        offerService.deleteOfferById(offerId);
    }

    @PutMapping ("/treat/{offerId}/{status}")
    public void treatOffer( @PathVariable String  offerId , @PathVariable EnumStatus status) {
        offerService.treatOffer(offerId , status);
    }

}
