import { Component, OnDestroy, OnInit } from '@angular/core';
import { EnvironmentDTO } from '../../models/environment-dto.model';
import { EnvironmentService } from '../../services/environment.service';
import { Subject, takeUntil } from 'rxjs';
import { ApiResult } from '../../models/api.result.model';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

@Component({
  selector: 'oxi-environment-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './environment-list.component.html',
  styleUrl: './environment-list.component.css'
})
export class EnvironmentListComponent implements OnInit, OnDestroy {
  private destroy$ = new Subject<void>();
  environments: EnvironmentDTO[] = [];

  isLoading: boolean = true;

  constructor(private environmentService: EnvironmentService, private router: Router) { }

  ngOnInit(): void {
    this.environmentService.getAllEnvironments()
      .pipe(takeUntil(this.destroy$))
      .subscribe((result: ApiResult<EnvironmentDTO[]>) => {
        this.isLoading = false;
        if (result.success) {
          this.environments = result.data
        } else {
          console.log(result.error);
        }
      });
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  onEnvironmentDetails(id: number) {
    this.router.navigate(['/environments', id]);
  }
}
