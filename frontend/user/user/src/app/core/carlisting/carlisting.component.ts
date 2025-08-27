import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { OfferService } from '../../services/offer/offer.service';
import { EnumStatus, Offer } from '../../models/offer/offer';
import { HttpClientModule } from '@angular/common/http';
import { HeaderComponent } from '../../shared/header/header.component';

@Component({
  selector: 'app-carlisting',
  imports: [CommonModule, HttpClientModule, HeaderComponent],
  providers: [OfferService],
  templateUrl: './carlisting.component.html',
  styleUrl: './carlisting.component.scss'
})
export class CarlistingComponent {

  offerList: Offer[] = [];
  offerSize: number = 0;
  enumStatus: EnumStatus = EnumStatus.SOLD;

  constructor(private router: Router, private offerService: OfferService) { }
  ngOnInit(): void {
    console.log("CarListing component initialized");

    this.offerService.listAcceptedAndSoldOffers().subscribe(offers => {
      this.offerList = offers;
      this.offerSize = offers.length;
    }, error => {
      console.error("Error loading car list:", error);
    });
  }

  openCart(){
    this.router.navigate(['/cart']);
  }

  isLoggedIn(): boolean {
    if (typeof window === 'undefined') return false;
    return !!localStorage.getItem('userId');
  }
goToSubscription() {
  this.router.navigate(['/subscription']);
}
}
