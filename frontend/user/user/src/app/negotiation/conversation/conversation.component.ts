import { CommonModule } from '@angular/common';
import { AfterViewChecked, AfterViewInit, Component, ElementRef, OnDestroy, OnInit, ViewChild } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { HeaderComponent } from '../../shared/header/header.component';
import { ActivatedRoute, RouterModule, Router } from '@angular/router';
import { MessageService } from '../../services/message/message.service';
import { Message } from '../../models/message/message';
import { HttpClientModule } from '@angular/common/http';
import { LocalStorageHandlerService } from '../../services/local-storage-handler.service';
import { Discussion } from '../../models/discussion/discussion';
import { interval, Subscription, takeUntil, timer } from 'rxjs';

@Component({
  selector: 'app-conversation',
  standalone: true,
  imports: [FormsModule, HttpClientModule, CommonModule, HeaderComponent, RouterModule],
  providers: [MessageService, LocalStorageHandlerService],
  templateUrl: './conversation.component.html',
  styleUrl: './conversation.component.scss'
})
export class ConversationComponent implements OnInit, AfterViewChecked, AfterViewInit, OnDestroy {
  discussionId: string = '';
  transactorName: string = '';
  listMessages: Message[] = [];
  transactorId: string = '';
  userName: string = '';
  discussion: Discussion[] = [];
  currentUser = 'Buyer';
  newMessage = '';
  @ViewChild('messagesContainer', { static: false }) messagesContainer: ElementRef | undefined;
  private pollingSubscription!: Subscription;
  private previousMessageCount = 0;

  constructor(private router: Router, private route: ActivatedRoute, private messageService: MessageService,private localStorage: LocalStorageHandlerService) {
    this.transactorId = this.localStorage.getItem('userId') || '';
    this.userName = this.localStorage.getItem('userName') || '';
    this.discussionId = this.route.snapshot.paramMap.get('discussionId') || '';
    this.transactorName = this.route.snapshot.paramMap.get('transactorName') || '';
  }
  
  ngOnInit(): void {
    this.getMessagesList();
    this.startPollingMessages();
  }

  ngAfterViewInit() {
    this.scrollToBottom(true);
  }

  ngAfterViewChecked() {
    if (this.discussion.length > this.previousMessageCount) {
      this.scrollToBottom();
      this.previousMessageCount = this.discussion.length;
    }
  }

  startPollingMessages() {
    const pollingStop$ = timer(60 * 60 * 1000);

    this.pollingSubscription = interval(2000)
    .pipe(takeUntil(pollingStop$))
    .subscribe(() => {
      this.getMessagesList();
    });
  }

  scrollToBottom(force: boolean = false): void {
    if (this.messagesContainer?.nativeElement) {
      try {
        this.messagesContainer.nativeElement.scroll({
          top: this.messagesContainer.nativeElement.scrollHeight,
          behavior: force ? 'auto' : 'smooth'
        });
      } catch (err) {
        console.error('Scroll error:', err);
      }
    }
  }

  private getMessagesList() {
    this.messageService.listMessagesByDiscussionId(this.discussionId).subscribe(
      messages => {
        this.listMessages = messages;
        this.manageDiscussion();
      },
      error => {
        console.error("Error fetching messages for discussion ID:", this.discussionId, error);
      }
    );
  }

  manageDiscussion() {
    this.discussion = this.listMessages.map(message => {
      return {
        sender: message.senderId === this.transactorId ? 'Buyer' : 'Seller',
        senderName: message.senderId === this.transactorId ? this.userName : this.transactorName,
        text: message.content,
        timestamp: new Date(message.sentAt)
      };
    });
  }

  sendMessage() {
    let message = new Message(
      this.transactorId,
      this.discussionId,
      this.newMessage,
      new Date()
    );
    this.messageService.sendMessage(message).subscribe(response => {
      this.newMessage = '';
    }, error => {
      console.error("Error sending message:", error);
    });
  }

  ngOnDestroy(): void {
    if (this.pollingSubscription) {
      this.pollingSubscription.unsubscribe();
      console.log("Polling stopped due to component destruction.");
    }
  }
goToSubscription() {
  this.router.navigate(['/subscription']);
}
}
