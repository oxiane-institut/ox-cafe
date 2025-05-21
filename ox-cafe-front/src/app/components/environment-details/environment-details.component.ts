import { Component, input, Input } from '@angular/core';
import { Environment } from '../../models/environment.model';
import { AsyncPipe, DatePipe } from '@angular/common';

@Component({
  selector: 'oxi-environment-details',
  standalone: true,
  imports: [DatePipe],
  templateUrl: './environment-details.component.html',
  styleUrl: './environment-details.component.css',
})
export class EnvironmentDetailsComponent {
  environment = input<Environment>({} as Environment);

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
}
