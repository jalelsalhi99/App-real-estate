package com.example.AppAuth.Services;
import com.example.AppAuth.Entities.Admin;
import com.example.AppAuth.Entities.Transactor;
import com.example.AppAuth.Repository.AdminRepo;
import com.example.AppAuth.Repository.TransactorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AuthService {

    @Autowired
    private AdminRepo adminRepo;

    @Autowired
    private TransactorRepo transactorRepo;

    public ResponseEntity<?> registerAdmin(Admin admin) {
        adminRepo.saveAdmin(admin);
        return ResponseEntity.ok("Admin enregistré avec succès");
    }

    public ResponseEntity<Map<String, String>> registerTransactor(Transactor transactor) {
        generateVerificationCode(transactor);
        verifyEmailUnique(transactor);
        transactorRepo.saveTransactor(transactor);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Transactor enregistré avec succès");
        return ResponseEntity.ok(response);
    }

    private void verifyEmailUnique(Transactor transactor) {
        String email = transactor.getEmail();
        if (transactorRepo.getTransactorByEmail(email) != null) {
            throw new IllegalArgumentException("L'email est déjà utilisé par un autre transactor");
        }
    }

    private void generateVerificationCode(Transactor transactor) {
        String verificationCode = String.valueOf((int) (Math.random() * 9000) + 1000);
        transactor.setVerificationCode(verificationCode);
        transactor.setVerified(false);
    }

    public ResponseEntity<?> loginAdmin(String mail, String motDePass) {
        List<Admin> admins = adminRepo.getAllAdmins();
        return admins.stream()
                .filter(a -> a.getEmail().equals(mail) && a.getPassword().equals(motDePass))
                .findFirst()
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(401).body("Identifiants invalides"));
    }

    public ResponseEntity<?> loginTransactor(String email, String password) {
        List<Transactor> transactors = transactorRepo.getAllTransactors();
        return transactors.stream()
                .filter(t -> email.equals(t.getEmail()) && password.equals(t.getPassword()) && t.isVerified())
                .findFirst()
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(401).body("Identifiants invalides"));
    }

    public Transactor getTransactorById(String id) {
        return transactorRepo.getTransactorById(id);
    }

    public String getVerificationCode(String email) {
        return transactorRepo.getTransactorByEmail(email).getVerificationCode();
    }

    public ResponseEntity<Map<String, String>> verifyAccount(String email, String verificationCode) {
        Map<String, String> response = new HashMap<>();


        Transactor transactor = transactorRepo.getTransactorByEmail(email);
        if (transactor == null) {
            response.put("message", "Transactor non trouvé");
        }
        if (transactor.getVerificationCode().equals(verificationCode)) {
            transactor.setVerified(true);
            transactorRepo.saveTransactor(transactor);
            response.put("message", "Compte vérifié avec succès");
        } else {
            response.put("message", "Code de vérification invalide");
        }
        return ResponseEntity.ok(response);
    }
}
