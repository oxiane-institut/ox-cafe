import {
  Component,
  EventEmitter,
  input,
  OnDestroy,
  Output,
} from '@angular/core';
import { Environment } from '../../models/environment.model';
import { DatePipe, JsonPipe, NgClass } from '@angular/common';
import { StateDisplayComponent } from '../state-display/state-display.component';
import { WorkspaceStatus } from '../../models/workspace-status';
import { ActionState } from '../../models/action-status.model';
import { filter, Observable, Subject, takeUntil } from 'rxjs';
import { EnvironmentActionService } from '../../services/environment-action.service';
import { ActionStatus } from '../../models/action-state.enum';

@Component({
  selector: 'oxi-environment-details',
  standalone: true,
  imports: [DatePipe, JsonPipe, StateDisplayComponent, NgClass],
  templateUrl: './environment-details.component.html',
  styleUrl: './environment-details.component.css',
})
export class EnvironmentDetailsComponent implements OnDestroy {
  @Output() refreshRequested: EventEmitter<void> = new EventEmitter<void>();
  environment = input<Environment>({} as Environment);
  state$: Observable<ActionState>;

  private destroy$: Subject<void> = new Subject<void>();
  private showDTO: boolean = false;
  private showPlatformParams: boolean = false;

  private readonly iconMap: Record<string, string> = {
    START: 'bi-play-fill',
    STOP: 'bi-stop-fill',
    DELETE: 'bi-trash-fill',
    CANCEL: 'bi-x-circle-fill',
  };

  constructor(private environmentActionService: EnvironmentActionService) {
    this.state$ = this.environmentActionService.state$;

    this.state$
      .pipe(
        filter((state) => state.status === ActionStatus.Success),
        takeUntil(this.destroy$),
      )
      .subscribe(() => this.reloadEnvironmentDetails());
  }
  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  stopEnvironment(id: number): void {
    this.environmentActionService.stopEnvironment(id);
  }

  startEnvironment(id: number): void {
    this.environmentActionService.startEnvironment(id);
  }

  executeAction(url: string): void {
    this.environmentActionService.executeAction(url);
  }

  //

  reloadEnvironmentDetails(): void {
    this.refreshRequested.emit();
  }

  showHideDto(): void {
    this.showDTO = !this.showDTO;
  }

  isShowingDto(): boolean {
    return this.showDTO;
  }

  showHidePlatformParams(): void {
    this.showPlatformParams = !this.showPlatformParams;
  }

  isShowingPlatformParams(): boolean {
    return this.showPlatformParams;
  }

  goToTraineeVM(url: string): void {
    window.open(url, '_blank');
  }

  getActionIcon(action: string): string {
    return this.iconMap[action] ?? 'bi-question-circle-fill';
  }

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

  isUnfoundEnvironment(): boolean {
    return this.environment().status === WorkspaceStatus.Unfound;
  }
}
