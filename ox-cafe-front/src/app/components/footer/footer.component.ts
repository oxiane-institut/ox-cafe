import { Component, OnDestroy, OnInit } from '@angular/core';
import { AppService } from '../../services/app.service';
import { Subject, takeUntil } from 'rxjs';

@Component({
  selector: 'oxi-footer',
  standalone: true,
  imports: [],
  templateUrl: './footer.component.html',
  styleUrl: './footer.component.css',
})
export class FooterComponent implements OnInit, OnDestroy {
  oxCafePlatformReleases: string = 'Chargement de la version';

  private destroy$ = new Subject<void>();

  constructor(private appService: AppService) {}

  ngOnInit(): void {
    this.appService
      .getVersion()
      .pipe(takeUntil(this.destroy$))
      .subscribe({
        next: (v) => (this.oxCafePlatformReleases = v),
        error: (err) => {
          console.error(err);
          this.oxCafePlatformReleases = 'Versions non détectées';
        },
      });
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }
}
