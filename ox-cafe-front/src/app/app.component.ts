import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { TrainingEnvironmentFormComponent } from "./training-environment-form/training-environment-form.component";
import { SessionEnvironmentFormComponent } from './session-environment-form/session-environment-form.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, TrainingEnvironmentFormComponent, SessionEnvironmentFormComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'ox-cafe-front';
}
