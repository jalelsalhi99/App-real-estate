package com.example.AppRealEstate.Repository;

import com.example.AppRealEstate.Entities.AttachedFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AttachedFileRepo {

    @Autowired
    private MongoTemplate mongoTemplate;

    public void save(AttachedFile file) {
        mongoTemplate.save(file);
    }

    public List<AttachedFile> findAll() {
        return mongoTemplate.findAll(AttachedFile.class);
    }

    public void update(String id, AttachedFile newFile) {
        AttachedFile existing = mongoTemplate.findById(id, AttachedFile.class);
        if (existing != null) {
            existing.setFileName(newFile.getFileName());
            existing.setOfferId(newFile.getOfferId());
            mongoTemplate.save(existing);
        }
    }

    public void delete(String id) {
        AttachedFile file = mongoTemplate.findById(id, AttachedFile.class);
        if (file != null) {
            mongoTemplate.remove(file);
        }
    }
}
