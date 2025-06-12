import { Component, EventEmitter, Input, OnInit, Output } from '@angular/core';
import { AppService } from '../../services/app.service';

@Component({
  selector: 'oxi-about-dialog',
  imports: [],
  templateUrl: './about-dialog.component.html',
  styleUrl: './about-dialog.component.css',
})
export class DialogComponent implements OnInit {
  @Input() contributors: { name: string; role: string }[] = [];
  @Output() close = new EventEmitter<void>();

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

  onClose() {
    this.close.emit();
  }
}
