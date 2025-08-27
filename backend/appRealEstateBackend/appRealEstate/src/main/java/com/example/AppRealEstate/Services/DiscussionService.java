package com.example.AppRealEstate.Services;

import com.example.AppRealEstate.Entities.BuyerDTO;
import com.example.AppRealEstate.Entities.Discussion;
import com.example.AppRealEstate.Entities.Message;
import com.example.AppRealEstate.Entities.Offer;
import com.example.AppRealEstate.Entities.OfferDTO;
import com.example.AppRealEstate.Entities.Transactor;
import com.example.AppRealEstate.Repository.DiscussionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class DiscussionService {

    @Autowired
    private DiscussionRepo discussionRepo;

    @Autowired
    private TransactorService transactorService;

    @Autowired
    private OfferService offerService;

    @Autowired
    private MongoTemplate mongoTemplate;

    public void save(Discussion discussion) {
        discussion.setOffer(getOfferDTO(discussion.getOffer().getId()));
        discussion.setBuyer(getBuyerDTO(discussion.getBuyer().getId()));
        discussionRepo.save(discussion);
    }

    private BuyerDTO getBuyerDTO(String buyerId) {
        BuyerDTO buyerDTO = new BuyerDTO();
        Transactor transactor;
        transactor = transactorService.getAllTransactors().stream().filter(t -> buyerId.equals(t.getId())).findFirst().orElse(null);
        buyerDTO.setId(buyerId);
        buyerDTO.setName(transactor != null ? getBuyerName(transactor) : "Unknown Buyer");
        return buyerDTO;
    }

    private static String getBuyerName(Transactor transactor) {
        return transactor.getFirstName().concat(" ").concat(transactor.getLastName());
    }

    private OfferDTO getOfferDTO(String offerId) {
        Offer offer = offerService.getOfferById(offerId);
        return new OfferDTO(offerId, offer.getTitle(), offer.getPrice());
    }

    public List<Discussion> findAll() {
        return discussionRepo.findAll();
    }

    public List<Discussion> getDiscussionWithOtherBuyers(String sellerId) {
        return discussionRepo.findAll().stream().filter(discussion -> sellerId.equals(discussion.getSellerId())).toList();
    }

    public List<Discussion> getMyDiscussions(String buyerId) {
        return discussionRepo.findAll().stream().filter(discussion -> buyerId.equals(discussion.getBuyer().getId())).toList();
    }

    public void update(String id, Discussion discussion) {
        discussionRepo.update(id, discussion);
    }

    public void delete(String id) {
        discussionRepo.delete(id);
    }

//    public String ouvrirNegotiation(String offerId, String buyerId , String sellerId) {
//        Offer offer = mongoTemplate.findById(offerId, Offer.class);
//
//        if (offer == null) {
//            throw new RuntimeException("Offre introuvable");
//        }
//
//        if (!Boolean.TRUE.equals(offer.getNegotiation())) {
//            throw new RuntimeException("Cette offre n'est pas négociable.");
//        }
//
//        String transactorId = offer.getTransactorId();
//
//        Discussion discussion = new Discussion();
//        discussion.set(offerId);
//        discussion.setBuyerId(buyerId);
//        discussion.setSellerId(sellerId);
//        discussion.setStartDate(LocalDateTime.now());
//        discussion.setMessages(new ArrayList<>());
//
//        discussionRepo.save(discussion);
//        return "Discussion ouverte avec succès.";
//    }

    public String sendMessage(String discussionId, String senderId, String content) {
        Discussion discussion = discussionRepo.findById(discussionId);
        if (discussion == null) {
            throw new RuntimeException("Discussion introuvable.");
        }

        Message message = new Message();
        message.setSenderId(senderId);
        message.setContent(content);
        message.setSentAt(LocalDateTime.now());

        discussion.getMessages().add(message);
        discussionRepo.save(discussion);

        return "Message envoyé.";
    }

    public String fermerDiscussion(String discussionId) {
        Discussion discussion = discussionRepo.findById(discussionId);
        if (discussion == null) {
            throw new RuntimeException("Discussion introuvable.");
        }

        // Clôturer la discussion
        discussion.setEndDate(LocalDateTime.now());
        discussionRepo.save(discussion);

        // Désactiver la négociation sur l'offre
        Offer offer = mongoTemplate.findById(discussion.getOffer(), Offer.class);
        if (offer != null) {
            offer.setNegotiation(false);
            mongoTemplate.save(offer);
        }

        return "Discussion clôturée et négociation désactivée pour l'offre.";
    }

}
