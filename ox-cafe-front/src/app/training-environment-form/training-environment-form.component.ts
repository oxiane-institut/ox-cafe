import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'oxi-training-environment-form',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './training-environment-form.component.html',
  styleUrls: ['./training-environment-form.component.css'],
})
export class TrainingEnvironmentFormComponent {
  title: string = '';
  requester: string = '';
  trainer: string = '';
  password: string = '';
  startDate: string = '';
  startTime: string = '09:30';
  duration: number = 3;
  durationUnit: string = 'jours';
  trainees: string = '';
  environment: string = '';
  missingFields: string[] = []; // Track missing fields

  onSubmit() {
    // Reset missing fields
    this.missingFields = [];

    // Validate required fields
    if (!this.title) this.missingFields.push('Titre');
    if (!this.requester) this.missingFields.push('Nom du Demandeur');
    if (!this.trainer) this.missingFields.push('Nom Formateur');
    if (!this.password) this.missingFields.push('Mot de Passe');
    if (!this.startDate) this.missingFields.push('Date de Début');
    if (!this.startTime) this.missingFields.push('Heure de Début');
    if (!this.duration) this.missingFields.push('Durée');
    if (!this.trainees) this.missingFields.push('Liste des Stagiaires');
    if (!this.environment) this.missingFields.push('Type d\'Environnement');

    // If there are missing fields, stop submission
    if (this.missingFields.length > 0) {
      return;
    }

    // Prepare form data
    const formData = {
      title: this.title,
      requester: this.requester,
      trainer: this.trainer,
      password: this.password,
      startDate: this.startDate,
      startTime: this.startTime,
      duration: this.duration,
      durationUnit: this.durationUnit,
      trainees: this.trainees.split(',').map((email) => email.trim()),
      environment: this.environment,
    };

    console.log('Form submitted:', formData);

    // TODO: Replace this with a service call to send data to the backend
    // Example: this.trainingService.createEnvironment(formData).subscribe(...);
  }

  setTomorrow() {
    const tomorrow = new Date();
    tomorrow.setDate(tomorrow.getDate() + 1);
    this.startDate = tomorrow.toISOString().split('T')[0];
    
  }
}