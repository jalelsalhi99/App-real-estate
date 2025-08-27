import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AttachedFile } from '../../models/attachedFile/attached-file';

@Injectable({ providedIn: 'root' })
export class AttachedFileService {
  private readonly baseUrl = 'http://localhost:8050/appRealEstate/attached-file';

  constructor(private http: HttpClient) {}

  uploadFile(file: File, offerId: string): Observable<AttachedFile> {
    const form = new FormData();
    form.append('file', file);    
    form.append('offerId', offerId); 
    return this.http.post<AttachedFile>(`${this.baseUrl}/upload`, form);
  }
}
