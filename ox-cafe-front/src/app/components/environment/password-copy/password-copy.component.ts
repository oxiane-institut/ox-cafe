import { Component, Input } from '@angular/core';
import { ToastService } from '../../../services/toast.service';

@Component({
  selector: 'oxi-password-copy',
  imports: [],
  templateUrl: './password-copy.component.html',
  styleUrl: './password-copy.component.css',
})
export class PasswordCopyComponent {
  @Input() password: string | undefined;

  toastVisible = false;
  toastText = '';
  toastType: 'success' | 'error' = 'success';

  constructor(private toastService: ToastService) {}

  copyToClipboard() {
    if (!this.password) {
      this.toastService.show('Aucun mot de passe à copier', 'warning');
      return;
    }

    navigator.clipboard
      .writeText(this.password)
      .then(() => {
        this.toastService.show('Mot de passe copié', 'success');
      })
      .catch((err) => {
        console.error('Erreur lors de la copie : ', err);
        this.toastService.show('Erreur lors de la copie', 'error');
      });
  }
}
