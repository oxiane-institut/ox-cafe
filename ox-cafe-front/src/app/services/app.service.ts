import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class AppService {
  private readonly apiUrl = '/api';

  constructor(private http: HttpClient) {}

  getVersions(): Observable<string> {
    return this.http.get(`${this.apiUrl}/public/versions`, {
      responseType: 'text',
    });
  }

  getVersion(): Observable<string> {
    return this.http.get(`${this.apiUrl}/public/version`, {
      responseType: 'text',
    });
  }
}
