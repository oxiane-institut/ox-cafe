import { Component, input, Input, InputSignal } from '@angular/core';
import { Environment } from '../../models/environment.model';
import { DatePipe, NgClass } from '@angular/common';
import { Router } from '@angular/router';
import { StateDisplayComponent } from '../state-display/state-display.component';

@Component({
  selector: 'oxi-environment-summary',
  standalone: true,
  imports: [NgClass, DatePipe, StateDisplayComponent],
  templateUrl: './environment-summary.component.html',
  styleUrl: './environment-summary.component.css',
})
export class EnvironmentSummaryComponent {
  // environment!: InputSignal<Environment>;
  environment = input<Environment>({} as Environment);

  constructor(private router: Router) {}

  durationLabel(duration: number, unit: 'days' | 'hours'): string {
    const unitLabel =
      unit === 'days'
        ? duration > 1
          ? 'jours'
          : 'jour'
        : duration > 1
          ? 'heures'
          : 'heure';
    return `${duration} ${unitLabel}`;
  }

  onEnvironmentDetails(id: number) {
    this.router.navigate(['/environments', id]);
  }
}
