import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormGroup, FormBuilder, Validators, ReactiveFormsModule } from '@angular/forms';

@Component({
  selector: 'oxi-session-environment-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './session-environment-form.component.html',
  styleUrl: './session-environment-form.component.css'
})
export class SessionEnvironmentFormComponent implements OnInit {
  form!: FormGroup;
  today: Date = new Date();
  durationUnits = ['jours', 'heures'];

  constructor(private fb: FormBuilder) {
  }

  ngOnInit(): void {
    const formattedToday: string = this.today.toISOString().split('T')[0];
    const defaultStarttime: string = '09:30';

    this.form = this.fb.group({
      title: ['', Validators.required],
      requesterName: ['', Validators.required],
      trainerEmail: ['', [Validators.required, , Validators.email]],
      password: ['', Validators.required],
      startdate: [formattedToday, Validators.required],
      starttime: [defaultStarttime, Validators.required],
      duration: ['1', [Validators.required, Validators.min(1)]],
      durationUnit: [this.durationUnits[0], Validators.required],
      trainees: ['', Validators.required],
      environment: ['', Validators.required],
    });
  }

  get title() {
    return this.form.get('title')!;
  }

  get requesterName() {
    return this.form.get('requesterName')!;
  }

  get trainerEmail() {
    return this.form.get('trainerEmail')!;
  }

  get password() {
    return this.form.get('password')!;
  }

  get startdate() {
    return this.form.get('startdate')!;
  }

  get starttime() {
    return this.form.get('starttime')!;
  }

  get duration() {
    return this.form.get('duration')!;
  }

  get durationUnit() {
    return this.form.get('durationUnit')!;
  }

  get trainees() {
    return this.form.get('trainees')!;
  }

  get environment() {
    return this.form.get('environment')!;
  }

  setTomorrow() {
    const tomorrow = new Date();
    tomorrow.setDate(tomorrow.getDate() + 1);
    this.form.get('startdate')?.setValue(this.convertDateToString(tomorrow));
  }

  convertDateToString(date: Date) {
    return date.toISOString().split('T')[0];
  }

  submit() {
    console.log('title saisi :', this.title.value);
    console.log('requesterName saisi :', this.requesterName.value);
    console.log('trainerEmail saisi :', this.trainerEmail.value);
    console.log('password saisi :', this.password.value);
    console.log('startdate saisi :', this.startdate.value);
    console.log('starttime saisi :', this.starttime.value);
    console.log('duration saisi :', this.duration.value);
    console.log('durationUnit saisi :', this.durationUnit.value);
    console.log('trainees saisi :', this.trainees.value);
    console.log('environment saisi :', this.environment.value);
  }

  cancel() {
    alert('todo: reinit form ou rappel url formulaire qd on aura une route, faites un refresh de la page en attendant');
  }
}
