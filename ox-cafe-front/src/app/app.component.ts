import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { SessionEnvironmentFormComponent } from './components/session-environment-form/session-environment-form.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, SessionEnvironmentFormComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'ox-cafe-front';
}
