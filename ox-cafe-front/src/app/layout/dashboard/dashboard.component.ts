import { Component } from '@angular/core';
import { HeaderComponent } from '../../header/header.component';
import { FooterComponent } from '../../footer/footer.component';
import { TrainingEnvironmentFormComponent } from '../../training-environment-form/training-environment-form.component';
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'oxi-dashboard',
  standalone: true,
  imports: [RouterOutlet, HeaderComponent, FooterComponent, TrainingEnvironmentFormComponent],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.css'
})
export class DashboardComponent {

}
