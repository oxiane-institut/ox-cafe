import { Component, Input } from '@angular/core';
import { Environment } from '../../models/environment.model';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

@Component({
  selector: 'oxi-environment-summary',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './environment-summary.component.html',
  styleUrl: './environment-summary.component.css',
})
export class EnvironmentSummaryComponent {
  @Input() environment!: Environment;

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

  getStatusClass(status: string): string {
    switch (status || '') {
      case 'pending':
        return 'status-pending';
      case 'starting':
        return 'status-starting';
      case 'running':
        return 'status-running';
      case 'stopping':
        return 'status-stopping';
      case 'stopped':
        return 'status-stopped';
      case 'failed':
        return 'status-failed';
      case 'canceling':
        return 'status-canceling';
      case 'canceled':
        return 'status-canceled';
      case 'deleting':
        return 'status-deleting';
      case 'deleted':
        return 'status-deleted';
      case 'not_found':
        return 'status-not-found';
      case 'unknown':
        return 'status-unknown';
      default:
        return 'status-unknown';
    }
  }
}
