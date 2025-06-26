import { Component, EventEmitter, Input, Output } from '@angular/core';
import { Action } from '../../../models/action-environment.model';
import { EnvironmentAction } from '../../../models/types/environment-action.model';

@Component({
  selector: 'oxi-environment-actions',
  imports: [],
  templateUrl: './environment-actions.component.html',
  styleUrl: './environment-actions.component.css',
})
export class EnvironmentActionsComponent {
  @Input() actions: Action[] = [];
  @Input() message: string = '';
  @Output() actionTriggered = new EventEmitter<EnvironmentAction>();

  private environmentAction!: EnvironmentAction;

  hasAction(type: string): boolean {
    return this.actions.some((a) => a.action === type);
  }

  trigger(type: string) {
    const action = this.actions.find((a) => a.action === type);
    if (action) {
      console.log('action:', action);

      this.environmentAction = {
        action,
        message: this.message,
      };

      this.actionTriggered.emit(this.environmentAction);
    }
  }
}
