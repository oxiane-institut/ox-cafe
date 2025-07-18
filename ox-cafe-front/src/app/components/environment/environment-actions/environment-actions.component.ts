import { Component, EventEmitter, Input, Output } from '@angular/core';
import { Action } from '../../../models/action-environment.model';
import { EnvironmentAction } from '../../../models/types/environment-action.model';
import { NgClass } from '@angular/common';

@Component({
  selector: 'oxi-environment-actions',
  imports: [NgClass],
  templateUrl: './environment-actions.component.html',
  styleUrl: './environment-actions.component.css',
})
export class EnvironmentActionsComponent {
  @Input() actions: Action[] = [];
  @Input() message: string = '';
  @Output() actionTriggered = new EventEmitter<EnvironmentAction>();

  private environmentAction!: EnvironmentAction;

  trigger(type: string) {
    const action = this.actions.find((a) => a.rel === type);
    if (action) {
      this.environmentAction = {
        action,
        message: this.message,
      };
      this.actionTriggered.emit(this.environmentAction);
    }
  }

  getActionIcon(type: string): string {
    const icons: Record<string, string> = {
      start: 'bi-play-fill',
      stop: 'bi-stop-fill',
      delete: 'bi-trash-fill',
      'application/pdf': 'bi-file-pdf',
      'text/html': 'bi-filetype-html',
    };
    return icons[type] || 'bi-question-circle';
  }

  getActionLabel(type: string): string {
    const labels: Record<string, string> = {
      start: 'Démarrer',
      stop: 'Arrêter',
      delete: 'Supprimer',
      'application/pdf': 'PDF',
      'text/html': 'HTML',
    };
    return labels[type] || 'Action';
  }
}
