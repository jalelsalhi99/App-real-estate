package com.example.AppRealEstate.Controller;

import com.example.AppRealEstate.Entities.AttachedFile;
import com.example.AppRealEstate.Services.AttachedFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/attached-file")
public class AttachedFileController {

    @Autowired
    private AttachedFileService attachedFileService;

    @PostMapping("/create")
    public void create(@RequestBody AttachedFile file) {
        attachedFileService.save(file);
    }

    @GetMapping("/read")
    public List<AttachedFile> getAll() {
        return attachedFileService.findAll();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Void> update(@PathVariable String id, @RequestBody AttachedFile file) {
        attachedFileService.update(id, file);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable String id) {
        attachedFileService.delete(id);
    }
}
