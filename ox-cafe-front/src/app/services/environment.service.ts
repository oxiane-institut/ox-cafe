import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { catchError, map, Observable, of } from 'rxjs';
import { EnvironmentPayload } from '../models/environment-payload.model';
import { EnvironmentDTO } from '../models/environment-dto.model';
import { ApiResult } from '../models/api.result.model';

@Injectable({ providedIn: 'root' })
export class EnvironmentService {
  private apiUrl = '/api/environments';

  constructor(private http: HttpClient) { }

  createEnvironment(payload: EnvironmentPayload): Observable<ApiResult<EnvironmentDTO>> {
    return this.http.post<EnvironmentDTO>(this.apiUrl, payload).pipe(
      map((data) => ({ success: true, data }) as const),
      catchError((error) => of({ success: false, error } as const))
    );
  }

  getAllEnvironments(): Observable<ApiResult<EnvironmentDTO[]>> {
    return this.http.get<EnvironmentDTO[]>(this.apiUrl).pipe(
      map((data) => ({ success: true, data }) as const),
      catchError((error) => of({ success: false, error } as const))
    );
  }
}