import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { catchError, map, of } from 'rxjs';
import { EnvironmentPayload } from '../models/environment-payload.model';

@Injectable({ providedIn: 'root' })
export class EnvironmentService {
  private apiUrl = '/api/environments';

  constructor(private http: HttpClient) { }

  createEnvironment(payload: EnvironmentPayload) {
    return this.http.post<EnvironmentPayload>(this.apiUrl, payload).pipe(
      map((data) => ({ success: true, data }) as const),
      catchError((error) => of({ success: false, error } as const))
    );
  }
}