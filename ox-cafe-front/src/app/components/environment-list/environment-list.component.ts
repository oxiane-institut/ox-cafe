import { Component, OnDestroy, OnInit } from '@angular/core';
import { EnvironmentDTO } from '../../models/environment-dto.model';
import { EnvironmentService } from '../../services/environment.service';
import { Observable, Subject, takeUntil } from 'rxjs';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { LoadStatus } from '../../models/load-status.enum';
import { LoadState } from '../../models/load-state.model';

@Component({
  selector: 'oxi-environment-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './environment-list.component.html',
  styleUrl: './environment-list.component.css',
})
export class EnvironmentListComponent implements OnInit {
  state$: Observable<LoadState<EnvironmentDTO[]>>;
  LoadStatus = LoadStatus;

  constructor(
    private environmentService: EnvironmentService,
    private router: Router,
  ) {
    this.state$ = this.environmentService.state$;
  }

  ngOnInit(): void {
    this.environmentService.loadEnvironments();
  }

  onEnvironmentDetails(id: number) {
    this.router.navigate(['/environments', id]);
  }
}
