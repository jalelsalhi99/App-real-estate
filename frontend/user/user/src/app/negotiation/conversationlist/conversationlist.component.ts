import { Component, OnInit } from '@angular/core';
import { LocalStorageHandlerService } from '../../services/local-storage-handler.service';
import { Router, RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { HeaderComponent } from '../../shared/header/header.component';
import { DiscussionService } from '../../services/discussion/discussion.service';
import { Conversation } from '../../models/conversation/conversation';
import { AuthService } from '../../auth/services/auth.service';

@Component({
  selector: 'app-conversationlist',
  imports: [CommonModule, HttpClientModule, FormsModule, HeaderComponent, RouterModule],
  providers: [LocalStorageHandlerService, DiscussionService, AuthService],
  templateUrl: './conversationlist.component.html',
  styleUrl: './conversationlist.component.scss'
})
export class ConversationlistComponent implements OnInit{

  transactorId: string = '';
  myOffersdiscussionsList: Conversation[] = [];

  mydiscussionsList: Conversation[] = [];

  constructor(private router: Router, private localStorage: LocalStorageHandlerService, 
    private discussionService: DiscussionService, private authService: AuthService) 
  { 
    this.transactorId = this.localStorage.getItem('userId') || '';
  }
  
  ngOnInit(): void {
    this.getConversationWithOtherBuyers();
    this.getMyConversation();
    
  }

  getMyConversation() {
    this.discussionService.getMyDiscussions(this.transactorId).subscribe(discussionList => {
      this.mydiscussionsList = discussionList;
    }, error => {
      console.error("Error getMyConversation:", error);
    });
  }

  private getConversationWithOtherBuyers() {
    this.discussionService.getDiscussionWithOtherBuyers(this.transactorId).subscribe(discussionList => {
      this.myOffersdiscussionsList = discussionList;
    }, error => {
      console.error("Error getConversationWithOtherBuyers:", error);
    });
  }

  isLoggedIn(): boolean {
    if (typeof window === 'undefined') return false;
    return !!localStorage.getItem('userId');
  }

  goToConversation(conversation: Conversation, transactorName: string): void {
    this.router.navigate(['/conversation', conversation.id, transactorName]);
  }

  goToMyConversation(conversation: Conversation, sellerId: string): void {
    this.authService.getTransactorById(sellerId).subscribe(transactor => {
      const transactorNameInhanced = transactor.firstName + " " + transactor.lastName;
      this.router.navigate(['/conversation', conversation.id, transactorNameInhanced]);
    }, error => {
      console.error("Error fetching transactor:", error);
    }
    )
    
    
  }
  goToSubscription() {
    this.router.navigate(['/subscription']);
  }

}