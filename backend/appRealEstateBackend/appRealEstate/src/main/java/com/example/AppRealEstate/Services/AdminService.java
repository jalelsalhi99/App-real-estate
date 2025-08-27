package com.example.AppRealEstate.Services;

import com.example.AppRealEstate.Entities.Admin;
import com.example.AppRealEstate.Repository.AdminRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    @Autowired
    private AdminRepo adminRepo;

    public void saveAdmin(Admin admin) {
        adminRepo.saveAdmin(admin);
    }

    public List<Admin> getAllAdmins() {
        return adminRepo.getAllAdmins();
    }

    public void updateAdmin(String id, Admin admin) {
        adminRepo.updateAdmin(id, admin);
    }

    public void deleteAdminById(String id) {
        adminRepo.deleteAdmin(id);
    }


}
