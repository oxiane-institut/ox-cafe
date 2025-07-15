import { Component, Input } from '@angular/core';
import { ToastService } from '../../../services/toast.service';

@Component({
  selector: 'oxi-email-copy',
  imports: [],
  templateUrl: './email-copy.component.html',
  styleUrl: './email-copy.component.css',
})
export class EmailCopyComponent {
  @Input() email: string | undefined;

  toastVisible = false;
  toastText = '';
  toastType: 'success' | 'error' = 'success';

  constructor(private toastService: ToastService) {}

  copyToClipboard() {
    if (!this.email) {
      this.toastService.show('Aucun email à copier', 'warning');
      return;
    }

    navigator.clipboard
      .writeText(this.email)
      .then(() => {
        this.toastService.show('Email copié', 'success');
      })
      .catch((err) => {
        console.error('Erreur lors de la copie : ', err);
        this.toastService.show('Erreur lors de la copie', 'error');
      });
  }
}
