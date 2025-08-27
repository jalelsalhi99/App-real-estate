import { CommonModule } from '@angular/common';
import { HttpClientModule, provideHttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { LocalStorageHandlerService } from '../../services/local-storage-handler.service';
import { NavigationEnd, Router } from '@angular/router';
import { HeaderComponent } from '../../shared/header/header.component';
import { OfferService } from '../../services/offer/offer.service';
import { EnumStatus, Offer } from '../../models/offer/offer';
import { filter } from 'rxjs';
import { AttachedFileService } from '../../services/attachedFile/attached-file.service';
import { AttachedFile } from '../../models/attachedFile/attached-file';

@Component({
  selector: 'app-addoffer',
  standalone: true,
  imports: [FormsModule, CommonModule, HttpClientModule, HeaderComponent],
  providers: [OfferService , AttachedFileService  ],
  templateUrl: './addoffer.component.html',
  styleUrl: './addoffer.component.scss'
})
export class AddofferComponent {
  message: string = '';
  offer: Offer = new Offer();
  mode: 'Add' | 'Update' = 'Add';
  pickedFiles: File[] = [];
  uploading = false;

  constructor(private router: Router, private offerService: OfferService, 
    private localStorage: LocalStorageHandlerService , private attachedFileService : AttachedFileService    ) { }
   ngOnInit(): void {
    this.loadState();

    this.router.events
      .pipe(filter(event => event instanceof NavigationEnd))
      .subscribe(() => {
        this.loadState();
      });
  }

  loadState(): void {
    const state = history.state;
    console.log("State:", state);
    
    if (state && state.offer) {
      this.mode = 'Update';
      this.offer = state.offer;
    } else {
      this.mode = 'Add';
      this.offer = new Offer();
    }

    console.log('Mode:', this.mode);
  }

  manageOffer() {
    if(this.mode === 'Add') {
      this.addOffer();
    }
    else if(this.mode === 'Update') {
      this.updateOffer();
    }
  }

  private addOffer() {
    console.log('Adding offer:', this.offer);
    this.offer.transactorId = this.localStorage.getItem('userId') || '';
    this.offer.status = EnumStatus.PENDING;
    this.offerService.addOffer(this.offer).subscribe({
      next: (res) => {
        console.log('Add offer response:', res);

        this.message = res.message;
        setTimeout(() => {
          this.router.navigateByUrl('/cart');
        }, 2000);
      },
      error: (err) => {
        this.message = err.error || 'Failed to add offer.';

      }
    });
  }

  private updateOffer() {
    this.offerService.updateOffer(this.offer).subscribe({
      next: (res) => {
        console.log('Update offer response:', res);

        this.message = 'Offer updated successfully!';
        setTimeout(() => {
          this.router.navigateByUrl('/cart');
        }, 2000);
      },
      error: (err) => {
        this.message = err.error || 'Failed to update offer.';

      }
    });
  }

  openCart(){
    this.router.navigate(['/cart']);
  }

  isLoggedIn(): boolean {
    return !!this.localStorage.getItem('userId');
  }

  onFilePicked(ev: Event) {
    const input = ev.target as HTMLInputElement;
    this.pickedFiles = input.files ? Array.from(input.files) : [];
  }

  uploadPickedFiles() {
    if (!this.offer?.id) {
      alert('Save the offer first so it has an ID, then upload files.');
      return;
    }
    if (!this.pickedFiles.length) return;

    this.uploading = true;
    const queue = [...this.pickedFiles];
    let ok = 0, fail = 0;

    const next = () => {
      const f = queue.shift();
      if (!f) {
        this.uploading = false;
        this.pickedFiles = [];
        this.message = `Upload finished: ${ok} success, ${fail} failed.`;
        return;
      }
      this.attachedFileService.uploadFile(f, this.offer.id!)
        .subscribe({
          next: (_res: AttachedFile) => { ok++; next(); },
          error: (_err) => { fail++; next(); }
        });
    };
    next();
  }
}



