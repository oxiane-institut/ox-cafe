import {
  AfterViewInit,
  Component,
  EventEmitter,
  input,
  Input,
  OnInit,
  Output,
} from '@angular/core';
import { Environment } from '../../models/environment.model';
import { AsyncPipe, DatePipe, JsonPipe } from '@angular/common';
import { EnvironmentService } from '../../services/environment.service';
import { StateDisplayComponent } from '../state-display/state-display.component';
import { WorkspaceStatus } from '../../models/workspace-status';

@Component({
  selector: 'oxi-environment-details',
  standalone: true,
  imports: [DatePipe, JsonPipe, StateDisplayComponent],
  templateUrl: './environment-details.component.html',
  styleUrl: './environment-details.component.css',
})
export class EnvironmentDetailsComponent {
  environment = input<Environment>({} as Environment);

  constructor(private environmentService: EnvironmentService) {}

  private showDTO: boolean = false;
  private showPlatformParams: boolean = false;

  @Output() refreshRequested = new EventEmitter<void>();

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

  finishEnvironment(id: number) {
    this.environmentService.finishEnvironment(id);
  }

  showHideDto(): void {
    this.showDTO = !this.showDTO;
  }

  showHidePlatformParams(): void {
    this.showPlatformParams = !this.showPlatformParams;
  }

  showDto(): boolean {
    return this.showDTO;
  }

  isShowingPlatformParams(): boolean {
    return this.showPlatformParams;
  }

  goToVM(url: string): void {
    window.open(url, '_blank');
  }

  reload(): void {
    this.refreshRequested.emit();
  }

  isUnfound(): boolean {
    console.log(this.environment().status);
    return this.environment().status === WorkspaceStatus.Unfound;
  }
}
