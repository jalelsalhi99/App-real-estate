import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { HttpClientModule } from '@angular/common/http';
import { OfferService } from '../../services/offer/offer.service';
import { EnumStatus, Offer } from '../../models/offer/offer';
import { HeaderComponent } from '../../shared/header/header.component';
import { LocalStorageHandlerService } from '../../services/local-storage-handler.service';
import { DiscussionService } from '../../services/discussion/discussion.service';
import { BuyerDTO, Conversation, OfferDTO } from '../../models/conversation/conversation';
import { AuthService } from '../../auth/services/auth.service';
import { Transactor } from '../../models/transactor/transactor';

@Component({
  selector: 'app-cardetail',
  imports: [CommonModule, HttpClientModule,HeaderComponent],
  providers: [OfferService, LocalStorageHandlerService, DiscussionService, AuthService],
  templateUrl: './cardetail.component.html',
  styleUrl: './cardetail.component.scss'
})
export class CardetailComponent {

  offerId: string = '';
  offer!: Offer;

  offerList: Offer[] = [];
  showNegociateButton: boolean = true;
  transactorId: string = '';
  enumStatus: EnumStatus = EnumStatus.SOLD;
  transactor: Transactor | undefined;

  constructor(
    private router: Router,
    private route: ActivatedRoute,
    private offerService: OfferService,
    private discussionService: DiscussionService,
    private localStorage: LocalStorageHandlerService,
    private authService: AuthService
  ) { }
  ngOnInit(): void {
    
    console.log("CarDetail component initialized");
    this.offerId = this.route.snapshot.paramMap.get('id') || '';
    this.offerService.getOfferById(this.offerId).subscribe(offer => {
      this.showNegociateButton = !(offer.transactorId === this.localStorage.getItem('userId'));
      this.offer = offer;
      this.authService.getTransactorById(offer.transactorId).subscribe(transactor => {
        this.transactor = transactor;
      }, error => {
        console.error("Error fetching transactor details:", error);
      });
    }, error => {
      console.error("Error loading offer details:", error);
    });

    this.offerService.listAcceptedAndSoldOffers().subscribe(offers => {
      this.offerList = offers.filter(o => o.category === this.offer.category);
    }, error => {
      console.error("Error loading offer list:", error);
    });
    console.log("Offer details loaded for ID:", this.offerList);
    
  }

  openConversation() {    
    let offerDTO = new OfferDTO();
    offerDTO.id = this.offer.id;
    
    let buyerDTO = new BuyerDTO();
    buyerDTO.id = this.localStorage.getItem('userId') || '';
    
    let conversation = new Conversation();
    conversation.sellerId = this.offer.transactorId;
    conversation.startDate = new Date();
    conversation.messages = [];
    conversation.buyer = buyerDTO;
    conversation.offer = offerDTO;
    console.log("conversation", conversation);
    
    this.discussionService.addDiscussion(conversation).subscribe(() => {
      console.log("Conversation created successfully");
      this.router.navigate(['/conversationlist']);
    }, error => {
      console.error("Error creating conversation:", error);
    });
  } 
goToSubscription() {
  this.router.navigate(['/subscription']);
}
}
