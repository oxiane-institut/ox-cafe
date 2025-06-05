import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Router } from '@angular/router';
import { catchError, tap, throwError } from 'rxjs';
import { SESSION_TOKEN } from '../constants';

export interface AuthRequest {
  email: string;
  password: string;
}

export interface AuthResponse {
  session_token: string;
}

@Injectable({ providedIn: 'root' })
export class AuthService {
  constructor(
    private http: HttpClient,
    private router: Router,
  ) {}

  login(email: string, password: string) {
    return this.http
      .post<AuthResponse>('/api/auth/login', { email, password })
      .pipe(
        tap((response) => {
          localStorage.setItem(SESSION_TOKEN, response.session_token);
        }),
        catchError((error) => {
          return throwError(
            () =>
              new Error('Échec de la connexion. Vérifiez vos identifiants.'),
          );
        }),
      );
  }

  logout(): void {
    localStorage.removeItem(SESSION_TOKEN);
    this.router.navigate(['/login']).then(() => {
      window.location.reload();
    });
  }

  getToken(): string | null {
    return localStorage.getItem(SESSION_TOKEN);
  }
}
