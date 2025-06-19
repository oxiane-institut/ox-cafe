import { Component, computed, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { DialogComponent } from '../about-dialog/about-dialog.component';
import { UserService } from '../../services/user-settings.service';
import { LoadStatus } from '../../models/enums/load-status.enum';
import { toSignal } from '@angular/core/rxjs-interop';
import { TrigramDisplayComponent } from "../trigram-display/trigram-display.component";

@Component({
  selector: 'oxi-header',
  imports: [DialogComponent, TrigramDisplayComponent],
  templateUrl: './header.component.html',
  styleUrl: './header.component.css',
})
export class HeaderComponent implements OnInit {
  constructor(
    private router: Router,
    private authService: AuthService,
    private userService: UserService,
  ) {}

  state = toSignal(this.userService.state$, {
    initialValue: {
      status: LoadStatus.Empty,
    },
  });

  trigram = computed(() => {
    const current = this.state();
    return current.status === LoadStatus.Success && current.data
      ? current.data.trigram
      : 'OX-Cafe';
  });

  ngOnInit(): void {
    this.userService.loadPreferences();
  }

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

  openDialog() {
    this.dialogOpen = true;
    document.body.style.overflow = 'hidden';
  }

  closeDialog() {
    this.dialogOpen = false;
    document.body.style.overflow = 'auto';
  }

  contributors = [
    { name: 'Alex Mustière', role: 'Domaine front' },
    { name: 'Aurélie De Paz', role: 'UX / UI' },
    { name: 'Christophe Marchand', role: 'Emetteur du besoin' },
    { name: 'Frédéric Lanic', role: 'Chef de projet / Tech Lead / Full Stack' },
    { name: 'Gilbert Minh', role: 'CICD / Coder' },
    { name: 'Jean-François Lefevre', role: 'Domaine back' },
  ];
}
