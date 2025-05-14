import { Component, OnDestroy, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { Observable, Subject, takeUntil } from 'rxjs';
import { LoadState } from '../../models/load-state.model';
import { EnvironmentService } from '../../services/environment.service';
import { LoadStatus } from '../../models/load-status.enum';
import { CommonModule } from '@angular/common';
import { EnvironmentDetailsComponent } from './environment-details.component';
import { Environment } from '../../models/environment.model';

@Component({
  selector: 'oxi-environment-details-container',
  standalone: true,
  imports: [CommonModule, EnvironmentDetailsComponent],
  templateUrl: './environment-details-container.component.html',
  styleUrl: './environment-details-container.component.css',
})
export class EnvironmentDetailsContainerComponent implements OnInit, OnDestroy {
  state$: Observable<LoadState<Environment>>;
  private destroy$ = new Subject<void>();
  LoadStatus = LoadStatus;

  constructor(
    private activatedRoute: ActivatedRoute,
    private environmentService: EnvironmentService,
  ) {
    this.state$ = environmentService.state$;
  }

  ngOnInit(): void {
    this.activatedRoute.params
      .pipe(takeUntil(this.destroy$))
      .subscribe((params) => {
        this.environmentService.loadEnvironment(params['id']);
      });
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }
}
