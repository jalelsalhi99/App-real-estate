import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { HeaderComponent } from '../../shared/header/header.component';

@Component({
  selector: 'app-contact',
  imports: [CommonModule, HeaderComponent],
  templateUrl: './contact.component.html',
  styleUrl: './contact.component.scss'
})
export class ContactComponent {

  
  constructor(private router: Router) { }
  ngOnInit(): void {
    console.log("Contact component initialized");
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
