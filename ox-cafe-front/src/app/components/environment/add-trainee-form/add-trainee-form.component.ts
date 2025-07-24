import { Component, EventEmitter, Input, input, Output } from '@angular/core';
import {
  ReactiveFormsModule,
  FormBuilder,
  FormGroup,
  Validators,
} from '@angular/forms';
import { AddTraineeDTO } from '../../../models/dtos/add-trainee-dto';
import { stricterEmailValidator } from '../../../validators/stricter-email.validator';
import { ToastService } from '../../../services/toast.service';
import { Action } from '../../../models/action-environment.model';
import { EnvironmentAction } from '../../../models/types/environment-action.model';

@Component({
  selector: 'oxi-trainee-adding',
  imports: [ReactiveFormsModule],
  templateUrl: './add-trainee-form.component.html',
  styleUrl: './add-trainee-form.component.css',
})
export class AddTraineeFormComponent {
  environmentId = input<number>(0);

  @Input() actions: Action[] = [];
  @Input() message: string = '';
  @Output() actionTriggered = new EventEmitter<EnvironmentAction>();

  traineeForm: FormGroup;

  private environmentAction!: EnvironmentAction;

  constructor(
    private fb: FormBuilder,
    private toastService: ToastService,
  ) {
    this.traineeForm = this.fb.group({
      email: ['', [Validators.required, stricterEmailValidator()]],
    });
  }

  trigger(type: string) {
    const action = this.actions.find((a) => a.rel === type);
    if (action) {
      action.content = { email: this.traineeForm.value.email } as AddTraineeDTO;
      this.environmentAction = {
        action,
        message: '',
      };
      this.actionTriggered.emit(this.environmentAction);
    }
  }

  getActionLabel(type: string): string {
    const labels: Record<string, string> = {
      'add-trainee': 'Ajouter',
    };
    return labels[type] || 'Action';
  }
}
