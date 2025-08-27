import { Injectable } from '@angular/core';
import { Conversation } from '../../models/conversation/conversation';
import { Observable } from 'rxjs';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class DiscussionService {

  private discussionApiUrl = 'http://localhost:8050/appRealEstate/discussion';

  constructor(private http: HttpClient) {}

  addDiscussion(discussion: Conversation): Observable<void> {
      return this.http.post<void>(`${this.discussionApiUrl}/addDiscussion`, discussion);
    }

  listDiscussions(): Observable<Conversation[]> {
    return this.http.get<Conversation[]>(`${this.discussionApiUrl}/getAllDiscussions`);
  }

  getDiscussionWithOtherBuyers(sellerId: string): Observable<Conversation[]> {
    return this.http.get<Conversation[]>(`${this.discussionApiUrl}/getDiscussionWithOtherBuyers/`+ sellerId);
  }

  getMyDiscussions(buyerId: string): Observable<Conversation[]> {
    return this.http.get<Conversation[]>(`${this.discussionApiUrl}/getMyDiscussions/`+ buyerId);
  }

}
