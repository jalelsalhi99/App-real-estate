import { CommonModule } from '@angular/common';
import { AfterViewInit, Component, OnInit } from '@angular/core';
import { Router, RouterModule } from '@angular/router';
import { OfferService } from '../../services/offer/offer.service';
import { HttpClientModule } from '@angular/common/http';
import { LocalStorageHandlerService } from '../../services/local-storage-handler.service';
import { DiscussionService } from '../../services/discussion/discussion.service';
import { AuthService } from '../../auth/services/auth.service';
import { Transactor } from '../../models/transactor/transactor';

@Component({
  standalone: true,
  selector: 'app-header',
  imports: [CommonModule, HttpClientModule, RouterModule],
  providers: [OfferService, DiscussionService, AuthService],
  templateUrl: './header.component.html',
  styleUrl: './header.component.scss',
  
})
export class HeaderComponent implements OnInit, AfterViewInit {


  offerSize: number = 0;
  conversationsSize: number = 0;
  userId: string = '';
  transactorId: string = '';
  transactor: Transactor = new Transactor();
  constructor(
    private router: Router,
    private offerService: OfferService,
    private localStorage: LocalStorageHandlerService,
    private discussionService: DiscussionService,
    private authService: AuthService
  ) { 
    this.transactorId = this.localStorage.getItem('userId') || '';
  }

  ngOnInit(): void {
    this.userId = this.localStorage.getItem('userId') || '';
    this.getMyConversation();
    this.getConversationWithOtherBuyers();
  }
  
  async ngAfterViewInit(): Promise<void> {
    await this.getTransactorInformation();
    await this.getListOffersByTransactorId();
  }

  private async getListOffersByTransactorId() {
    this.offerService.listOffersByTransactorId(this.userId).subscribe(offers => {
      this.offerSize = offers.length;
    }, error => {
      
    });
  }

  private async getTransactorInformation() {
    this.authService.getTransactorById(this.transactorId).subscribe(transactor => {
      console.log("Transactor fetched:", transactor);
      
      this.transactor = transactor;
    });
  }

  getMyConversation() {
    this.discussionService.getMyDiscussions(this.transactorId).subscribe(discussionList => {
      this.conversationsSize += discussionList.length;
    }, error => {
      console.error("Error getMyConversation:", error);
    });
  }

  private getConversationWithOtherBuyers() {
    this.discussionService.getDiscussionWithOtherBuyers(this.transactorId).subscribe(discussionList => {
       this.conversationsSize += discussionList.length;
    }, error => {
      console.error("Error getConversationWithOtherBuyers:", error);
    });
  }

  openCart(){
    this.router.navigate(['/cart']);
  }

    isLoggedIn(): boolean {
    if (typeof window === 'undefined') return false;
    return !!this.localStorage.getItem('userId');
  }

  goToConversationList() {
    this.router.navigate(['/conversationlist']);
  }
  logout() {
    this.localStorage.removeItem('userId');
    this.localStorage.removeItem('userName');
    this.router.navigate(['/signin']);
  }

  openSubscription() {
    this.router.navigate(['/subscription']);
  }

  profile() {
    this.router.navigate(['/customerprofile']);
  }
}
