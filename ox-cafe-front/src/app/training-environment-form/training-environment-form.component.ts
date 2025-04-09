import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-training-environment-form',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './training-environment-form.component.html',
  styleUrl: './training-environment-form.component.css'
})
export class TrainingEnvironmentFormComponent {
  title: string = '';
  requester: string = '';
  trainer: string = '';
  password: string = '';
  startDate: string = '';
  startTime: string = '';
  duration: number = 0;
  durationUnit: string = 'jours';
  trainees: string = '';
  environment: string = '';
}
