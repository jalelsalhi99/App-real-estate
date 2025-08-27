import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { HeaderComponent } from '../../shared/header/header.component';

@Component({
  selector: 'app-about',
  imports: [CommonModule,HeaderComponent],
  templateUrl: './about.component.html',
  styleUrl: './about.component.scss'
})
export class AboutComponent {

  constructor(private router: Router) { }
  ngOnInit(): void {
    console.log("About component initialized");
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
