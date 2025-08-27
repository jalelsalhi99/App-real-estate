package com.example.AppRealEstate.Controller;

import com.example.AppRealEstate.Entities.Offer;
import com.example.AppRealEstate.Entities.Transactor;
import com.example.AppRealEstate.Services.TransactorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/transactor")
public class TransactorController {

    @Autowired
    private TransactorService transactorService;

    @PostMapping("/create")
    public void createTransactor(@RequestBody Transactor transactor) {
        transactorService.saveTrans(transactor);
    }

    @GetMapping("/read")
    public List<Transactor> getAll() {
        return transactorService.getAllTransactors();
    }

    @PutMapping("/update")
    public ResponseEntity<Void> updateTransactor(@RequestBody Transactor transactor) {
        transactorService.updateTransactor(transactor.getId(), transactor);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/delete/{id}")
    public void deleteTransactor(@PathVariable String id) {
        transactorService.deleteTransactorById(id);
    }

    // Ajouter une offre
    @PostMapping("/add-offer/{transactorId}")
    public ResponseEntity<?> addOffer(@PathVariable String transactorId, @RequestBody Offer offer) {
        try {
            transactorService.addOfferToTransactor(transactorId, offer);
            return ResponseEntity.ok("Offre ajoutée avec succès.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    //  S’abonner
    @PutMapping("/subscribe/{transactorId}")
    public ResponseEntity<?> abonner(@PathVariable String transactorId) {
        try {
            transactorService.SubscribedTransactor(transactorId);
            return ResponseEntity.ok("Abonnement activé !");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    //  Vérifier abonnement
    @GetMapping("/is-abonner/{transactorId}")
    public ResponseEntity<?> isAbonner(@PathVariable String transactorId) {
        try {
            boolean status = transactorService.isSubscribed(transactorId);
            return ResponseEntity.ok(Map.of("abonner", status));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
