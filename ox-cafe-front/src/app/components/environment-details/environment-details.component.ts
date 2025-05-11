import { Component, OnDestroy, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { Subject, takeUntil } from 'rxjs';

@Component({
  selector: 'oxi-environment-details',
  standalone: true,
  imports: [],
  templateUrl: './environment-details.component.html',
  styleUrl: './environment-details.component.css'
})
export class EnvironmentDetailsComponent implements OnInit, OnDestroy {
  private destroy$ = new Subject<void>();
  id!: number;

  constructor(
    private activatedRoute: ActivatedRoute,
  ) { }

  ngOnInit(): void {
    this.activatedRoute.params
      .pipe(takeUntil(this.destroy$))
      .subscribe((params) => {
        this.id = params['id'];
      })
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }
}
