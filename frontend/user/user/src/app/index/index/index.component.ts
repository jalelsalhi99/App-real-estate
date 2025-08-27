import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Router, RouterModule } from '@angular/router';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { OfferService } from '../../services/offer/offer.service';
import { EnumStatus, Offer } from '../../models/offer/offer';
import { HeaderComponent } from '../../shared/header/header.component';

@Component({
  selector: 'app-index',
  imports: [
    CommonModule,
    FormsModule,
    HttpClientModule,
    HeaderComponent,
    RouterModule
  ],
  providers: [OfferService],
  templateUrl: './index.component.html',
  styleUrl: './index.component.scss'
})
export class IndexComponent implements OnInit {
  carData: any[] = [];
  selectedCategory: string = '';
  offersList: Offer[] = [];
  offerListFiltered: Offer[] = [];
  enumStatus: EnumStatus = EnumStatus.SOLD;

  constructor(private router: Router, private offerService: OfferService) { }

  ngOnInit(): void {
    this.offerService.listAcceptedAndSoldOffers().subscribe(offers => {
      this.offersList = offers;
    }, error => {
      console.error("Error listAcceptedOffers:", error);
    });
    this.getOffersWithoutCategory();
  }

  isLoggedIn(): boolean {
    if (typeof window === 'undefined') return false;
    return !!localStorage.getItem('userId');
  }

  getOffersWithoutCategory() {
    const shuffled = [...this.offersList].sort(() => 0.5 - Math.random());
    this.offerListFiltered = shuffled.slice(0, 8);
  }

  getOffersByCategory() {
    this.offerListFiltered = this.offersList.filter(offer => offer.category === this.selectedCategory);
  }
  goToSubscription() {
  this.router.navigate(['/subscription']);
}

}
