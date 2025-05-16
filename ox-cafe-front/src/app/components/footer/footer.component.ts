import { Component, OnInit } from '@angular/core';
import { AppService } from '../../services/app.service';

@Component({
  selector: 'oxi-footer',
  standalone: true,
  imports: [],
  templateUrl: './footer.component.html',
  styleUrl: './footer.component.css',
})
export class FooterComponent implements OnInit {
  oxCafeRelease: string = 'Version non détectée01';

  constructor(private appService: AppService) {}

  ngOnInit(): void {
    this.appService.getVersion().subscribe({
      next: (v) => (this.oxCafeRelease = v),
      error: (err) => {
        this.oxCafeRelease = 'Version non détectée';
      },
    });
  }
}
