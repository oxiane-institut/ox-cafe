import { Injectable } from '@angular/core';
import { CanActivate, Router } from '@angular/router';
import { AuthService } from './services/auth.service';
import { SESSION_TOKEN } from './constants';

@Injectable({
  providedIn: 'root',
})
export class AuthGuard implements CanActivate {
  constructor(private authService: AuthService) {}

  canActivate(): boolean {
    const token = localStorage.getItem(SESSION_TOKEN);

    if (token) {
      return true;
    } else {
      this.authService.logout();
      return false;
    }
  }
}
