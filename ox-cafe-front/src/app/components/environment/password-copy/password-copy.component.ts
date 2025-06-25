import { Component, Input } from '@angular/core';

@Component({
  selector: 'oxi-password-copy',
  imports: [],
  templateUrl: './password-copy.component.html',
  styleUrl: './password-copy.component.css',
})
export class PasswordCopyComponent {
  @Input() password: string | undefined;

  copyToClipboard() {
    if (!this.password) return;

    navigator.clipboard
      .writeText(this.password)
      .then(() => {
        alert('Mot de passe copié !');
      })
      .catch((err) => {
        console.error('Erreur lors de la copie : ', err);
      });
  }
}
