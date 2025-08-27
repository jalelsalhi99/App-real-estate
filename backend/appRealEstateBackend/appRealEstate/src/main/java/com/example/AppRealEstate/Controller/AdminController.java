package com.example.AppRealEstate.Controller;


import com.example.AppRealEstate.Entities.Admin;
import com.example.AppRealEstate.Services.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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
@RequestMapping ("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;


    @PostMapping("/create")
    public void createUser(@RequestBody Admin admin) {

        adminService.saveAdmin(admin);
    }

    @GetMapping("/read")
    public List<Admin> getAllAdmins() {

        return adminService.getAllAdmins();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Void> updateAdmin(@PathVariable String id, @RequestBody Admin admin) {
        adminService.updateAdmin(id, admin);
        return ResponseEntity.ok().build();
    }


    @DeleteMapping("/delete/{id}")
    public void deleteAdmin(@PathVariable String id) {
        adminService.deleteAdminById(id);
    }

}
