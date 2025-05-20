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
export class FooterComponent implements OnInit {
  oxCafePlatformReleases: string = 'Chargement des versions';

  constructor(private appService: AppService) {}

  ngOnInit(): void {
    this.appService.getVersion().subscribe({
      next: (v) => (this.oxCafePlatformReleases = v),
      error: (err) => {
        console.error(err);
        this.oxCafePlatformReleases = 'Versions non détectées';
      },
    });
  }
}
