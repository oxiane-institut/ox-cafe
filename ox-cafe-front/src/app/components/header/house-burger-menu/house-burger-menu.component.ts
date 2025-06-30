import { Component, EventEmitter, Output } from '@angular/core';

@Component({
  selector: 'oxi-house-burger-menu',
  imports: [],
  templateUrl: './house-burger-menu.component.html',
  styleUrl: './house-burger-menu.component.css',
})
export class HouseBurgerMenuComponent {
  menuOpen = false;

  @Output() create = new EventEmitter<void>();
  @Output() list = new EventEmitter<void>();
  @Output() about = new EventEmitter<void>();
  @Output() logout = new EventEmitter<void>();

  openMenu() {
    this.menuOpen = true;
  }

  closeMenu() {
    this.menuOpen = false;
  }

  onClick(action: 'create' | 'list' | 'about' | 'logout') {
    switch (action) {
      case 'create':
        this.create.emit();
        break;
      case 'list':
        this.list.emit();
        break;
      case 'about':
        this.about.emit();
        break;
      case 'logout':
        this.logout.emit();
        break;
    }
    this.closeMenu();
  }
}
