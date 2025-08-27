import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../services/auth.service';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { HttpClientModule } from '@angular/common/http';
import { LocalStorageHandlerService } from '../../services/local-storage-handler.service';

@Component({
  selector: 'app-signin',
  standalone: true,
  imports: [FormsModule, CommonModule, HttpClientModule],
  providers: [AuthService],
  templateUrl: './signin.component.html',
  styleUrl: './signin.component.scss'
})
export class SigninComponent {
  email: string = '';
  password: string = '';
  message: string = '';

  constructor(private router: Router, private authService: AuthService, private localStorage: LocalStorageHandlerService) { }
  ngOnInit(): void {
    console.log("Signin component initialized");
  }

  signin() {
    this.authService.loginTransactor(this.email, this.password).subscribe({
      next: (res) => {
        // Save user id to localStorage if present
        if (res && res.id) {
          this.localStorage.setItem('userId', res.id);
          this.localStorage.setItem('userName', res.firstName + " " + res.lastName || 'User');
        }
        this.message = 'Login successful!';
        // Redirect to home or dashboard after login
        setTimeout(() => {
          this.router.navigate(['/']);
        }, 1500);
      },
      error: (err) => {
        this.message = (err.error && typeof err.error === 'string') ? err.error : 'Login failed.';
      }
    });
  }

  openCart(){
    this.router.navigate(['/cart']);
  }
}
