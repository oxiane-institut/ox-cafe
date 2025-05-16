import { Component } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  selector: 'oxi-header',
  standalone: true,
  imports: [],
  templateUrl: './header.component.html',
  styleUrl: './header.component.css',
})
export class HeaderComponent {
  constructor(private router: Router) {}

  onNewEnvironment(): void {
    this.router.navigate(['/environments/new']);
  }

  onEnvironmentsList(): void {
    this.router.navigate(['/environments']);
  }
}
