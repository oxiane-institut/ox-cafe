import {
  Component,
  EventEmitter,
  input,
  OnDestroy,
  Output,
} from '@angular/core';
import { Environment } from '../../../models/environment.model';
import { DatePipe, JsonPipe, NgClass } from '@angular/common';
import { WorkspaceStatus } from '../../../models/workspace-status';
import { ActionState } from '../../../models/types/action-state.model';
import { filter, Observable, Subject, takeUntil } from 'rxjs';
import { EnvironmentActionService } from '../../../services/environment-action.service';
import { ActionStatus } from '../../../models/enums/action-state.enum';
import { Action } from '../../../models/action-environment.model';
import { ConfirmActionDialogComponent } from '../../confirm-action-dialog/confirm-action-dialog.component';
import { DetailsSectionComponent } from '../details-section/details-section.component';
import { StateDisplayComponent } from '../state-display/state-display.component';
import { PasswordCopyComponent } from '../password-copy/password-copy.component';
import { EnvironmentActionsComponent } from '../environment-actions/environment-actions.component';
import { EnvironmentAction } from '../../../models/types/environment-action.model';

@Component({
  selector: 'oxi-environment-details',
  standalone: true,
  imports: [
    DatePipe,
    JsonPipe,
    StateDisplayComponent,
    ConfirmActionDialogComponent,
    DetailsSectionComponent,
    PasswordCopyComponent,
    EnvironmentActionsComponent,
  ],
  templateUrl: './environment-details.component.html',
  styleUrl: './environment-details.component.css',
})
export class EnvironmentDetailsComponent implements OnDestroy {
  @Output() refreshRequested: EventEmitter<void> = new EventEmitter<void>();
  environment = input<Environment>({} as Environment);
  state$: Observable<ActionState>;
  sendAction!: Action;

  showConfirmDialog = false;
  confirmAction: () => void = () => {};
  confirmMessage: string = '';

  private destroy$: Subject<void> = new Subject<void>();
  private showDTO: boolean = false;
  private showPlatformParams: boolean = false;

  private readonly iconMap: Record<string, string> = {
    start: 'bi-play-fill',
    stop: 'bi-stop-fill',
    delete: 'bi-trash-fill',
  };

  //
  cancelAction() {
    this.showConfirmDialog = false;
    this.confirmAction = () => {};
  }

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

  executeAction(environmentAction: EnvironmentAction): void {
    let action: Action = environmentAction.action;
    let message: string = environmentAction.message;
    this.showConfirmDialog = action.shouldBeConfirmed;
    if (this.showConfirmDialog) {
      this.sendAction = action;
      this.confirmMessage = message;
      this.confirmAction = () =>
        this.environmentActionService.executeAction(action.uri);
    } else {
      this.environmentActionService.executeAction(action.uri);
    }
  }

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
