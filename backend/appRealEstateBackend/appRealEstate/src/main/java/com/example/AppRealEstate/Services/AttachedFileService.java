package com.example.AppRealEstate.Services;

import com.example.AppRealEstate.Entities.AttachedFile;
import com.example.AppRealEstate.Repository.AttachedFileRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttachedFileService {

    @Autowired
    private AttachedFileRepo attachedFileRepo;

    public void save(AttachedFile file) {
        attachedFileRepo.save(file);
    }

    public List<AttachedFile> findAll() {
        return attachedFileRepo.findAll();
    }

    public void update(String id, AttachedFile file) {
        attachedFileRepo.update(id, file);
    }

    public void delete(String id) {
        attachedFileRepo.delete(id);
    }
}
