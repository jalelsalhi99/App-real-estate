import { HttpClient, HttpResponse } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Message } from '../../models/message/message';

@Injectable({
  providedIn: 'root'
})
export class MessageService {

  private messageApiUrl = 'http://localhost:8050/appRealEstate/messages';

  constructor(private http: HttpClient) {}

  listMessagesByDiscussionId(discussionId: string): Observable<Message[]> {
    return this.http.get<Message[]>(`${this.messageApiUrl}/getMessagesByDiscussionId/`+discussionId);
  }

  sendMessage(message: Message): Observable<{ message: string }> {
    return this.http.post<{ message: string }>(`${this.messageApiUrl}/sendMessage`, message);
  }

}
