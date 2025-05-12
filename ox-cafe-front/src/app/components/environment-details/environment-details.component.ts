import { Component, OnDestroy, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { Observable, Subject, takeUntil } from 'rxjs';
import { EnvironmentDTO } from '../../models/environment-dto.model';
import { LoadState } from '../../models/load-state.model';
import { EnvironmentService } from '../../services/environment.service';
import { LoadStatus } from '../../models/load-status.enum';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'oxi-environment-details',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './environment-details.component.html',
  styleUrl: './environment-details.component.css',
})
export class EnvironmentDetailsComponent implements OnInit, OnDestroy {
  state$: Observable<LoadState<EnvironmentDTO>>;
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
