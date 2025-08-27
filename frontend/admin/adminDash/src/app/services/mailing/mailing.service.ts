import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { VerificationMailBodyRequest } from '../../models/VerificationMailBodyRequest/verification-mail-body-request';
import { MailBodyRequest } from '../../models/MailBodyRequest/mail-body-request';

@Injectable({
  providedIn: 'root'
})
export class MailingService {

  private messageApiUrl = 'http://localhost:8052/appMailing/mail';

  constructor(private http: HttpClient) {}

  sendMessage(message: VerificationMailBodyRequest): Observable<{ message: string }> {
    return this.http.post<{ message: string }>(`${this.messageApiUrl}/verifyemail`, message);
  }

  sendApporvalMail(message: MailBodyRequest): Observable<{ message: string }> {
    return this.http.post<{ message: string }>(`${this.messageApiUrl}/approvemail`, message);
  }
}
