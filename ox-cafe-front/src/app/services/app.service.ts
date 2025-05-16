import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class AppService {
  private readonly apiUrl = '/api/app';

  constructor(private http: HttpClient) {}

  getVersion(): Observable<string> {
    return this.http.get(`${this.apiUrl}/version`, { responseType: 'text' });
  }
}
