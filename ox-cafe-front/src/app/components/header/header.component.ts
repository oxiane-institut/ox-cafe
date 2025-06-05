import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'oxi-header',
  imports: [],
  templateUrl: './header.component.html',
  styleUrl: './header.component.css',
})
export class HeaderComponent {
  constructor(
    private router: Router,
    private authService: AuthService,
  ) {}

  onNewEnvironment(): void {
    this.router.navigate(['/environments/new']);
  }

  onEnvironmentsList(): void {
    this.router.navigate(['/environments']);
  }

  onLogout(): void {
    this.authService.logout();
  }
}
