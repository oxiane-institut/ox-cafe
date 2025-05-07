import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { EnvironmentFormComponent } from './components/environment-form/environment-form.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, EnvironmentFormComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'ox-cafe-front';
}
