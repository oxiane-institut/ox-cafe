import { DatePipe, NgClass } from '@angular/common';
import { Component, input } from '@angular/core';
import { Router } from '@angular/router';
import { Environment } from '../../../models/environment.model';
import { equalsIgnoreCase } from '../../../utils/strings-utils';
import { StateDisplayComponent } from '../state-display/state-display.component';

@Component({
  selector: 'oxi-environment-summary',
  standalone: true,
  imports: [NgClass, DatePipe, StateDisplayComponent],
  templateUrl: './environment-summary.component.html',
  styleUrl: './environment-summary.component.css',
})
export class EnvironmentSummaryComponent {
  [x: string]: any;
  environment = input<Environment>({} as Environment);

  equalsIgnoreCase = equalsIgnoreCase;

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
