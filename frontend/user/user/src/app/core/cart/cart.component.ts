import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { Router, RouterModule } from '@angular/router';
import { LocalStorageHandlerService } from '../../services/local-storage-handler.service';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { HeaderComponent } from '../../shared/header/header.component';
import { OfferService } from '../../services/offer/offer.service';
import { EnumStatus, Offer } from '../../models/offer/offer';

@Component({
  selector: 'app-cart',
  imports: [CommonModule, HttpClientModule, FormsModule, HeaderComponent, RouterModule],
  providers: [LocalStorageHandlerService, OfferService],
  templateUrl: './cart.component.html',
  styleUrl: './cart.component.scss'
})
export class CartComponent {

  customerId: string = '';
  offerList: Offer[] = [];
  enumStatus: EnumStatus = EnumStatus.ACCEPTED;

  constructor(private router: Router, private localStorage: LocalStorageHandlerService, private offerService: OfferService) { }
    
    ngOnInit(): void {
      console.log("Cart component initialized");
      this.customerId = this.localStorage.getItem('userId') || '';
      console.log("Customer ID:", this.customerId);
      this.offerService.listOffersByTransactorId(this.customerId).subscribe(offers => {
      this.offerList = offers;
    }, error => {
      console.error("Error listOffersByTransactorId:", error);
    });
    }

    isLoggedIn(): boolean {
      if (typeof window === 'undefined') return false;
      return !!localStorage.getItem('userId');
    }

    removeOffer(offerId: string){  
      console.log("Removing offer with ID:", offerId);
      
      this.offerService.removeOffer(offerId).subscribe({
        next: (res) => {
          console.log('Offer removed successfully:', res);
          window.location.reload();
        },
        error: (err) => {
          console.error('Failed to remove offer:', err);
        }
      });
    }

    updateOffer(offer: Offer) {
      console.log("Updating offer:", offer);
      
      this.router.navigate(['/addOffer'], {
        state: { offer: offer }
      });
    }

    changeOfferToSold(offer: Offer) {
      offer.status = EnumStatus.SOLD;
      this.offerService.updateOffer(offer).subscribe({
        next: (res) => {
          console.log('Offer marked as sold successfully:', res);
          window.location.reload();
        },
        error: (err) => {
          console.error('Failed to mark offer as sold:', err);
        }
      });
    }
goToSubscription() {
  this.router.navigate(['/subscription']);
}
}
