import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Offer } from '../../models/offer/offer';

@Injectable({
  providedIn: 'root'
})
export class OfferService {

  private offerApiUrl = 'http://localhost:8050/appRealEstate/offer';

  constructor(private http: HttpClient) {}

  listOffers(): Observable<Offer[]> {
    return this.http.get<Offer[]>(`${this.offerApiUrl}/getAllOffers`);
  }

  listOffersByTransactorId(transactorId: string): Observable<Offer[]> {
    return this.http.get<Offer[]>(`${this.offerApiUrl}/listOffersByTransactorId/`+ transactorId);
  }

  listAcceptedOffers(): Observable<Offer[]> {
    return this.http.get<Offer[]>(`${this.offerApiUrl}/getAllAcceptedOffers`);
  }

  listAcceptedAndSoldOffers(): Observable<Offer[]> {
    return this.http.get<Offer[]>(`${this.offerApiUrl}/getAllAcceptedAndSoldOffers`);
  }

  getOfferById(id: string): Observable<Offer> {
    return this.http.get<Offer>(`${this.offerApiUrl}/getOfferById/`+ id);
  }

  updateOffer(offer: Offer): Observable<void> {
    return this.http.put<void>(`${this.offerApiUrl}/updateOffer`, offer);
  }

  addOffer(offer: Offer): Observable<{ message: string }> {
    return this.http.post<{ message: string }>(`${this.offerApiUrl}/createOffer`, offer);
  }

  removeOffer(offerId: string) {
    return this.http.delete<void>(`${this.offerApiUrl}/deleteOffer/`+ offerId);
  }

}
