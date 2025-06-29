import { Component, computed, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { DialogComponent } from '../about-dialog/about-dialog.component';
import { UserService } from '../../services/user-settings.service';
import { LoadStatus } from '../../models/enums/load-status.enum';
import { toSignal } from '@angular/core/rxjs-interop';
import { UserSettings } from '../../models/user-settings.model';
import { HouseBurgerMenuComponent } from "../house-burger-menu/house-burger-menu.component";

@Component({
  selector: 'oxi-header',
  imports: [DialogComponent, HouseBurgerMenuComponent],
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

  userSettings = computed<UserSettings>(() => {
    const current = this.state();
    return current.status === LoadStatus.Success && current.data
      ? current.data
      : { trigram: 'OXC', email: 'no@email.fr' };
  });

  menuOpen = false;
  aboutOpen = false;

  ngOnInit(): void {
    this.userService.loadPreferences();
  }

  createEnvironment(): void {
    this.router.navigate(['/environments/new']);
    this.closeMenu();
  }

  listEnvironments(): void {
    this.router.navigate(['/environments']);
    this.closeMenu();
  }

  openAbout() {
    this.aboutOpen = true;
    document.body.style.overflow = 'hidden';
    this.closeMenu();
  }

  closeAbout() {
    this.aboutOpen = false;
    document.body.style.overflow = 'auto';
  }

  contributors = [
    { name: 'Alex Mustière', role: 'Domaine front' },
    { name: 'Aurélie de Paz', role: 'UX / UI' },
    { name: 'Christophe Marchand', role: 'Emetteur du besoin' },
    { name: 'Frédéric Lanic', role: 'Chef de projet / Tech Lead / Full Stack' },
    { name: 'Gilbert Minh', role: 'CICD / Coder' },
    { name: 'Jean-François Lefevre', role: 'Domaine back' },
  ];

  openMenu() {
    this.menuOpen = true;
  }

  closeMenu() {
    this.menuOpen = false;
  }

  showAbout() {
    this.closeMenu();
  }

  logout() {
    this.authService.logout();
    this.closeMenu();
  }
}
