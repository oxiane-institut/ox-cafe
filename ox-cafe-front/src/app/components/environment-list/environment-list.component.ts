import { Component, OnDestroy, OnInit } from '@angular/core';
import { EnvironmentService } from '../../services/environment.service';
import { Observable, Subject, takeUntil } from 'rxjs';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { LoadStatus } from '../../models/load-status.enum';
import { LoadState } from '../../models/load-state.model';
import { Environment } from '../../models/environment.model';
import { EnvironmentSummaryComponent } from '../environment-summary/environment-summary.component';
import { LoadingDisplayComponent } from "../loading-display/loading-display.component";

@Component({
  selector: 'oxi-environment-list',
  standalone: true,
  imports: [CommonModule, EnvironmentSummaryComponent, LoadingDisplayComponent],
  templateUrl: './environment-list.component.html',
  styleUrl: './environment-list.component.css',
})
export class EnvironmentListComponent implements OnInit {
  state$: Observable<LoadState<Environment[]>>;
  LoadStatus = LoadStatus;

  constructor(
    private environmentService: EnvironmentService,
    private router: Router,
  ) {
    this.state$ = this.environmentService.state$;
  }

  ngOnInit(): void {
    this.reloadData();
  }

  reloadData(): void {
    this.environmentService.loadEnvironments();
  }
}
