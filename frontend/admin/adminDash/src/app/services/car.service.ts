import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Car } from '../models/car.model';

@Injectable({ providedIn: 'root' })
export class CarService {
  private apiUrl = 'http://localhost:8060/api/admin';

  constructor(private http: HttpClient) {}

  listCars(): Observable<Car[]> {
    return this.http.get<Car[]>(`${this.apiUrl}/car/read`);
  }

  getCarById(id: string): Observable<Car> {
    return this.http.get<Car>(`${this.apiUrl}/car/read/`+ id);
  }
}
