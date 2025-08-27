import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Transactor } from '../../models/transactor/transactor';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private apiTransactorUrl = 'http://localhost:8051/appAuth/auth';
  private appRealEstateTransactorApiUrl = 'http://localhost:8050/appRealEstate/transactor';

  constructor(private http: HttpClient) {}

  registerTransactor(customer: Transactor): Observable<{ message: string }> {
    return this.http.post<{ message: string }>(`${this.apiTransactorUrl}/register/transactor`, customer);
  }

  loginTransactor(email: string, password: string): Observable<any> {
    return this.http.post<any>(`${this.apiTransactorUrl}/login/transactor/${email}/${password}`, null);
  }

  getTransactorById(id: string): Observable<Transactor> {
    return this.http.get<Transactor>(`${this.apiTransactorUrl}/getTransactorById/${id}`);
  }


  getVerificationCode(email: string): Observable<string> {
    return this.http.get<string>(`${this.apiTransactorUrl}/getVerificationCode/${email}`);
  }

  verifyAccount(email: string, verificationCode: string): Observable<{ message: string }> {
    return this.http.get<{ message: string }>(`${this.apiTransactorUrl}/verifyAccount/${email}/${verificationCode}`);
  }

  subscribeTransactor(transactorId: string): Observable<{ message: string }> {
    return this.http.put<{ message: string }>(
      `${this.appRealEstateTransactorApiUrl}/subscribe/${transactorId}`,
      null
    );
  }
  
}
