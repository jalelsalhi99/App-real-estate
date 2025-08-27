import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Car } from '../models/car.model';
import { Cart } from '../models/cart.model';

@Injectable({ providedIn: 'root' })
export class CartService {
  private apiUrl = 'http://localhost:8060/api/cart';

  constructor(private http: HttpClient) {}


  createCart(cart: Cart){
    return this.http.post<void>(`${this.apiUrl}/create`, cart);
  }

  getCartByCustomerId(customerId: string): Observable<Cart> {
    return this.http.get<Cart>(`${this.apiUrl}/getCartByCustomerId/`+ customerId);
  }
}
