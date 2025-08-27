package com.example.AppAuth.Controller;

import com.example.AppAuth.Entities.Admin;
import com.example.AppAuth.Entities.Transactor;
import com.example.AppAuth.Services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    // Sign Up - Admin
    @PostMapping("/register/admin")
    public ResponseEntity<?> registerAdmin(@RequestBody Admin admin) {
        return authService.registerAdmin(admin);
    }

    // Sign Up - Transactor
    @PostMapping("/register/transactor")
    public ResponseEntity<Map<String, String>> registerTransactor(@RequestBody Transactor transactor) {
        return authService.registerTransactor(transactor);
    }

    // Login - Admin
    @PostMapping("/login/admin")
    public ResponseEntity<?> loginAdmin(@RequestParam String email, @RequestParam String password) {
        return authService.loginAdmin(email, password);
    }

    // Login - Transactor
    @PostMapping("/login/transactor/{email}/{password}")
    public ResponseEntity<?> loginTransactor(@PathVariable String email, @PathVariable String password) {
        return authService.loginTransactor(email, password);
    }

    @GetMapping("/getTransactorById/{id}")
    public Transactor getTransactorById(@PathVariable String id) {
        return authService.getTransactorById(id);
    }

    @GetMapping("/getVerificationCode/{email}")
    public String getVerificationCode(@PathVariable String email) {
        return authService.getVerificationCode(email);
    }

    @GetMapping("/verifyAccount/{email}/{verificationCode}")
    public ResponseEntity<Map<String, String>> verifyAccount(@PathVariable String email, @PathVariable String verificationCode) {
        return authService.verifyAccount(email, verificationCode);
    }
}
