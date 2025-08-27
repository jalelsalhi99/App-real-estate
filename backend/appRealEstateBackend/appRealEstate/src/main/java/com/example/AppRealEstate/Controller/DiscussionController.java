package com.example.AppRealEstate.Controller;

import com.example.AppRealEstate.Entities.Discussion;
import com.example.AppRealEstate.Services.DiscussionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/discussion")
@CrossOrigin(origins = "http://localhost:4200")
public class DiscussionController {

    @Autowired
    private DiscussionService discussionService;

    @PostMapping("/addDiscussion")
    public void addDiscussion(@RequestBody Discussion discussion) {
        discussionService.save(discussion);
    }

    @GetMapping("/getAllDiscussions")
    public List<Discussion> getAll() {
        return discussionService.findAll();
    }

    @GetMapping("/getDiscussionWithOtherBuyers/{sellerId}")
    public List<Discussion> getDiscussionWithOtherBuyers(@PathVariable String sellerId) {
        return discussionService.getDiscussionWithOtherBuyers(sellerId);
    }

    @GetMapping("/getMyDiscussions/{buyerId}")
    public List<Discussion> getMyDiscussions(@PathVariable String buyerId) {
        return discussionService.getMyDiscussions(buyerId);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Void> update(@PathVariable String id, @RequestBody Discussion discussion) {
        discussionService.update(id, discussion);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable String id) {
        discussionService.delete(id);
    }

//    @PostMapping("/open")
//    public ResponseEntity<?> openDiscussion(@RequestParam String offerId, @RequestParam String buyerId , @RequestParam String sellerId) {
//        try {
//            String result = discussionService.ouvrirNegotiation(offerId, buyerId , sellerId);
//            return ResponseEntity.ok(result);
//        } catch (RuntimeException e) {
//            return ResponseEntity.badRequest().body(e.getMessage());
//        }
//    }

    @PostMapping("/send-message")
    public ResponseEntity<?> sendMessage(
            @RequestParam String discussionId,
            @RequestParam String senderId,
            @RequestParam String content
    ) {
        try {
            String result = discussionService.sendMessage(discussionId, senderId, content);
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/close/{discussionId}")
    public ResponseEntity<?> closeDiscussion(@PathVariable String discussionId) {
        try {
            String result = discussionService.fermerDiscussion(discussionId);
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }



}
