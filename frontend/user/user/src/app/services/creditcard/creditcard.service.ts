import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { CreditCard } from '../../models/CreditCard/credit-card';

@Injectable({
  providedIn: 'root'
})
export class CreditcardService {

  private jsonPath = 'assets/data/validCards.json';

  constructor(private http: HttpClient) {}

  getValidCards(): Observable<CreditCard[]> {
    return this.http.get<CreditCard[]>(this.jsonPath);
  }
}
