import { Component, OnInit } from '@angular/core';
import { LocalStorageHandlerService } from '../../services/local-storage-handler.service';
import { AuthService } from '../services/auth.service';
import { HttpClientModule } from '@angular/common/http';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Transactor } from '../../models/transactor/transactor';
import { HeaderComponent } from '../../shared/header/header.component';

@Component({
  selector: 'app-customerprofile',
  imports: [HttpClientModule, CommonModule,
    FormsModule, HeaderComponent],
  providers: [LocalStorageHandlerService, AuthService],
  templateUrl: './customerprofile.component.html',
  styleUrl: './customerprofile.component.scss'
})
export class CustomerprofileComponent implements OnInit{
  transactor: Transactor = {
    id: '',
    firstName: '',
    lastName: '',
    email: '',
    password: '',
    birthday: new Date(),
    address: '',
    phoneNumber: ''
  };

  constructor(private localStorage: LocalStorageHandlerService, 
    private authService: AuthService,
    private router: Router) { }

  
  ngOnInit(): void {
    const userId = this.localStorage.getItem('userId');
    if (userId) {
      this.authService.getTransactorById(userId).subscribe(transactor => {
        this.transactor = transactor;
        console.log('Customer loaded:', transactor);
      }, error => {
        console.error('Error loading customer:', error);
      });
    }
  }

  isLoggedIn(): boolean {
    if (typeof window === 'undefined') return false;
    return !!localStorage.getItem('userId');
  }

   openCart(){
    this.router.navigate(['/cart']);
  }

  custumerProfile(){
    this.router.navigateByUrl('/customerprofile');
  }
  goToSubscription() {
  this.router.navigate(['/subscription']);
}
}
