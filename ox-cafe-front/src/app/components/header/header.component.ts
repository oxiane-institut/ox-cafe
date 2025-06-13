import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { DialogComponent } from '../about-dialog/about-dialog.component';

@Component({
  selector: 'oxi-header',
  imports: [DialogComponent],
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

  dialogOpen = false;

  contributors = [
    { name: 'Alex Mustière', role: 'Domaine front' },
    { name: 'Aurélie De Paz', role: 'UX / UI' },
    { name: 'Christophe Marchand', role: 'Emetteur du besoin' },
    { name: 'Frédéric Lanic', role: 'Chef de projet / Tech Lead / Full Stack' },
    { name: 'Gilbert Minh', role: 'CICD / Coder' },
    { name: 'Jean-François Lefevre', role: 'Domaine back' },
  ];

  openDialog() {
    this.dialogOpen = true;
    document.body.style.overflow = 'hidden';
  }

  closeDialog() {
    this.dialogOpen = false;
    document.body.style.overflow = 'auto';
  }
}
