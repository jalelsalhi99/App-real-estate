import { Component, OnDestroy, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../services/auth.service';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { HttpClientModule } from '@angular/common/http';
import { LocalStorageHandlerService } from '../../services/local-storage-handler.service';
import { Transactor } from '../../models/transactor/transactor';
import { MailingService } from '../../services/mailing/mailing.service';
import { VerificationMailBodyRequest } from '../../models/VerificationMailBodyRequest/verification-mail-body-request';
import { interval, Subscription } from 'rxjs';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [FormsModule, CommonModule, HttpClientModule],
  providers: [AuthService, MailingService],
  templateUrl: './register.component.html',
  styleUrl: './register.component.scss'
})
export class RegisterComponent implements OnInit, OnDestroy {
  transactor: Transactor = new Transactor();
  confirmPassword: string = '';
  message: string = '';

  private redirect!: Subscription;

  constructor(private router: Router, private authService: AuthService, 
    private localStorage: LocalStorageHandlerService, private mailingService: MailingService) { }

  ngOnInit(): void {
    console.log("Register component initialized");
  }

  register() {
    
    this.authService.registerTransactor(this.transactor).subscribe((response) => {
      console.log('Registration response:', response);
        
        this.message = 'Registration successful!';
        this.sendVerificationEmail(this.transactor.email);

        this.redirect = interval(2000)
            .subscribe(() => {
              console.log("Redirecting to sign-in page...");
          this.router.navigateByUrl('/verificationCode/'+this.transactor.email);
            });
    });
  }

  sendVerificationEmail(email: string) {
    this.getVerificationCode(email);
    
  }
  getVerificationCode(email: string) {
    this.authService.getVerificationCode(email).subscribe({
      next: (response: string) => {
        
        let verificationMail : VerificationMailBodyRequest = new VerificationMailBodyRequest();
        verificationMail.mailTo = email;
        verificationMail.subject = 'Email Verification';
        verificationMail.message = 'Please verify your email address.';
        verificationMail.userMail = email;
        verificationMail.verificationCode = response;
        verificationMail.firstName = this.transactor.firstName;
        verificationMail.lastName = this.transactor.lastName;

        this.mailingService.sendMessage(verificationMail).subscribe({
          next: (response) => {
            console.log('Verification email sent successfully:', response);
          },
          error: (error) => {
            console.error('Error sending verification email:', error);
          }
        });
      },
      error: (error) => {
        console.error('Error retrieving verification code:', error);
      }
    });
  }

  openCart(){
    this.router.navigate(['/cart']);
  }

  isLoggedIn(): boolean {
    return !!this.localStorage.getItem('userId');
  }

  ngOnDestroy(): void {
    if (this.redirect){
      this.redirect.unsubscribe();
    }
  }

}

