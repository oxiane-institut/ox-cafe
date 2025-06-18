import {
  Component,
  EventEmitter,
  HostListener,
  Input,
  Output,
} from '@angular/core';
import { Action } from '../../models/action-environment.model';

@Component({
  selector: 'oxi-confirm-action-dialog',
  templateUrl: './confirm-action-dialog.component.html',
  styleUrls: ['./confirm-action-dialog.component.css'],
})
export class ConfirmActionDialogComponent {
  @Input() environmentName: string = '';
  @Input() action!: Action;

  @Output() cancel = new EventEmitter<void>();
  @Output() confirm = new EventEmitter<Action>();

  onCancel(): void {
    this.cancel.emit();
  }

  onConfirm(): void {
    this.confirm.emit(this.action);
  }

  @HostListener('document:keydown.escape', ['$event'])
  handleEscape(event: KeyboardEvent) {
    event.preventDefault();
    this.onCancel();
  }
}
