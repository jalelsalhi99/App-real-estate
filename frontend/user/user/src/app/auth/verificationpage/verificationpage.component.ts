import { CommonModule } from '@angular/common';
import { HttpClientModule } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { LocalStorageHandlerService } from '../../services/local-storage-handler.service';
import { AuthService } from '../services/auth.service';
import { ActivatedRoute, Router } from '@angular/router';
import { HeaderComponent } from '../../shared/header/header.component';

@Component({
  selector: 'app-verificationpage',
  standalone: true,
  imports: [FormsModule, CommonModule, HttpClientModule],
  providers: [AuthService],
  templateUrl: './verificationpage.component.html',
  styleUrl: './verificationpage.component.scss'
})
export class VerificationpageComponent {

  code1: string = '';
  code2: string = '';
  code3: string = '';
  code4: string = '';
  message: string = '';
  email!: string;

  constructor(private router: Router, private authService: AuthService, private localStorage: LocalStorageHandlerService, private route: ActivatedRoute) { }
  ngOnInit(): void {
    this.email = decodeURIComponent(this.route.snapshot.paramMap.get('email') || '');
    console.log("Signin component initialized");
  }

  
  verifyAccount() {
    console.log(`Verifying account for email: ${this.email} with code: ${this.code1}${this.code2}${this.code3}${this.code4}`);
    
    const verificationCode = `${this.code1}${this.code2}${this.code3}${this.code4}`;
    this.authService.verifyAccount(this.email, verificationCode).subscribe({
                next: () => {
                  this.message = 'Account verified successfully!';
                  setTimeout(() => {
                    this.router.navigate(['/signin']);
                  }, 2000);
                },
                error: (error) => {
                  console.error('Error verifying account:', error);
                  this.message = 'Verification failed. Please try again.';
                }
              });

  }

  autoFocusNext(event: any, nextInput: HTMLInputElement) {
    if (event.target.value.length === 1) {
      nextInput.focus();
    }
  }

  openCart(){
    this.router.navigate(['/cart']);
  }

}
