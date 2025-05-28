import { AsyncPipe, JsonPipe } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { Observable } from 'rxjs';
import { Environment } from '../../models/environment.model';
import { LoadState } from '../../models/load-state.model';
import { LoadStatus } from '../../models/load-status.enum';
import { EnvironmentService } from '../../services/environment.service';
import { EnvironmentSummaryComponent } from '../environment-summary/environment-summary.component';
import { LoadingDisplayComponent } from '../loading-display/loading-display.component';

@Component({
  selector: 'oxi-environment-list',
  standalone: true,
  imports: [
    JsonPipe,
    AsyncPipe,
    EnvironmentSummaryComponent,
    LoadingDisplayComponent,
  ],
  templateUrl: './environment-list.component.html',
  styleUrl: './environment-list.component.css',
})
export class EnvironmentListComponent implements OnInit {
  state$: Observable<LoadState<Environment[]>>;
  LoadStatus = LoadStatus;

  private showDTO: boolean = false;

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
    this.environmentService.initState();
    this.environmentService.loadEnvironments();
  }

  showHideDto(): void {
    this.showDTO = !this.showDTO;
  }

  showDto(): boolean {
    return this.showDTO;
  }
}
