package com.example.AppRealEstate.Repository;

import com.example.AppRealEstate.Entities.Admin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AdminRepo {

    @Autowired

    private MongoTemplate mongoTemplate;


    public void saveAdmin(Admin admin) {
        mongoTemplate.save(admin);
    }

   public List<Admin> getAllAdmins() {
        return mongoTemplate.findAll(Admin.class);
    }

    public void updateAdmin(String id, Admin newAdmin) {
        Admin existing = mongoTemplate.findById(id, Admin.class);
        if (existing != null) {
            existing.setAdminRole(newAdmin.getAdminRole());
            existing.setFirstName(newAdmin.getFirstName());
            existing.setLastName(newAdmin.getLastName());
            existing.setEmail(newAdmin.getEmail());
            existing.setPassword(newAdmin.getPassword());
            existing.setBirthday(newAdmin.getBirthday());
            existing.setPhone(newAdmin.getPhone());
            existing.setAddress(newAdmin.getAddress());
            existing.setNotifications(newAdmin.getNotifications());
            mongoTemplate.save(existing);
        }
    }


    public void deleteAdmin(String adminId) {
        Admin admin = mongoTemplate.findById(adminId, Admin.class);
        if (admin != null) {
            mongoTemplate.remove(admin);
        }
    }


}
