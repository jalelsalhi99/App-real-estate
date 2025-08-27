import { Component } from '@angular/core';
import { NavigationEnd, Router } from '@angular/router';
import { filter } from 'rxjs';
import { Offer, EnumStatus } from '../../models/offer/offer';
import { LocalStorageHandlerService } from '../../services/local-storage-handler.service';
import { OfferService } from '../../services/offer/offer.service';
import { CommonModule } from '@angular/common';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { HeaderComponent } from '../../shared/header/header.component';
import { CreditCard } from '../../models/CreditCard/credit-card';
import { CreditcardService } from '../../services/creditcard/creditcard.service';
import { AuthService } from '../../auth/services/auth.service';

@Component({
  selector: 'app-subscription',
  standalone: true,
  imports: [FormsModule, CommonModule, HttpClientModule, HeaderComponent],
  providers: [OfferService, CreditcardService, LocalStorageHandlerService, AuthService],
  templateUrl: './subscription.component.html',
  styleUrl: './subscription.component.scss'
})
export class SubscriptionComponent {

  message: string = '';
  creditCard: CreditCard = new CreditCard();
  offer: Offer = new Offer();
  mode: 'Add' | 'Update' = 'Add';
  formattedCardNumber: string = '';
  validCards: CreditCard[] = [];
  transactorId: string = '';

  constructor(private router: Router,
    private localStorage: LocalStorageHandlerService, private creditCardService: CreditcardService,
    private authService: AuthService) {
      this.transactorId = this.localStorage.getItem('userId') || '';
  }
    
  ngOnInit(): void {
    this.creditCardService.getValidCards().subscribe(cards => {
      this.validCards = cards;
    });
  }

  isLoggedIn(): boolean {
    return !!this.localStorage.getItem('userId');
  }

  processPayment() {
    if (this.creditCard.validateCard()) {
      const match = this.validCards.find(card =>
        card.cardHolderName === this.creditCard.cardHolderName &&
        card.cardNumber === this.creditCard.cardNumber &&
        card.expirationDate === this.creditCard.expirationDate &&
        card.cvv === this.creditCard.cvv
      );

      if (match) {
        console.log('Payment processed with card:', this.creditCard);
        this.message = 'Payment successful!';

        // Subscribe the transactor
        this.authService.subscribeTransactor(this.transactorId).subscribe({
          next: (res) => {
            console.log(res.message);
            this.message = res.message;
            setTimeout(() => {
              this.router.navigate(['/']);
            }, 2000);
          },
          error: (err) => {
            console.error(err);
            this.message = err;
          }
        });

      } else {
        this.message = 'Card not found in our system.';
      }
    } else {
      this.message = 'Invalid credit card details.';
    }
  }

  allowOnlyNumbers(event: KeyboardEvent): boolean {
    const charCode = event.which ? event.which : event.keyCode;
    if (charCode < 48 || charCode > 57) {
      event.preventDefault();
      return false;
    }
    return true;
  }

  formatCardNumber(event: Event): void {
    const input = event.target as HTMLInputElement;

    // Remove all non-digit characters
    let digits = input.value.replace(/\D/g, '');

    // Limit to 16 digits
    if (digits.length > 16) {
      digits = digits.substring(0, 16);
    }

    // Store numeric-only version in the model
    this.creditCard.cardNumber = digits;

    // Format with spaces every 4 digits
    this.formattedCardNumber = digits.replace(/(\d{4})(?=\d)/g, '$1 ');
  }


}
