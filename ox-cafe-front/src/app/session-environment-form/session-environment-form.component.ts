import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormGroup, FormBuilder, Validators, ReactiveFormsModule } from '@angular/forms';
import { emailListValidator } from '../customValidators/emailsValidators';
import { minDateValidator } from '../customValidators/minDateValidator';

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
  defaultUnit: string = 'days';

  defaultFormattedToday: string = this.today.toISOString().split('T')[0];
  defaultStartTime: string = '09:30';

  // à supprimer après la démo du 25/04
  dynamicText: string = "";

  constructor(private fb: FormBuilder) {
  }

  passwordVisible: boolean = false; // Par défaut, on masque le mot de passe

  ngOnInit(): void {
    this.form = this.fb.group({
      requesterEmail: ['', [Validators.required, Validators.email]],
      trainerEmail: ['', [Validators.required, Validators.email]],
      password: ['', Validators.required],
      startdate: [this.defaultFormattedToday, [Validators.required, minDateValidator()]],
      starttime: [this.defaultStartTime, Validators.required],
      duration: ['1', [Validators.required, Validators.min(1)]],
      durationUnit: [this.defaultUnit],
      traineesEmails: ['', [Validators.required, emailListValidator()]],
      environmentType: ['', Validators.required],
      environmentName: ['', Validators.required],
    });
    this.updateEnvironmentName();

    // Écouter les changements de startdate et starttime et mettre à jour environmentName
    this.form.get('startdate')?.valueChanges.subscribe(() => {
      this.updateEnvironmentName();
    });

    this.form.get('starttime')?.valueChanges.subscribe(() => {
      this.updateEnvironmentName();
    });
  }

  // Mettre à jour environmentName en concaténant startdate et starttime
  updateEnvironmentName() {
    const startdate = this.form.get('startdate')?.value;
    const starttime = this.form.get('starttime')?.value;
    if (startdate && starttime) {
      const environmentName = `${startdate} ${starttime}`;
      this.form.get('environmentName')?.setValue(environmentName);
    }
  }

  onToggleDurationUnit(event: Event) {
    const input = event.target as HTMLInputElement;
    const isChecked = input.checked;
    const value = isChecked ? 'heures' : 'jours';
    this.form.controls['durationUnit'].setValue(value);
  }

  setTomorrow() {
    const tomorrow = new Date();
    tomorrow.setDate(tomorrow.getDate() + 1);
    this.form.get('startdate')?.setValue(this.convertDateToString(tomorrow));
  }

  togglePasswordVisibility() {
    this.passwordVisible = !this.passwordVisible;
    const passwordField = document.getElementById('password') as HTMLInputElement;
    passwordField.type = this.passwordVisible ? 'text' : 'password'; // Change le type de l'input
  }

  convertDateToString(date: Date) {
    return date.toISOString().split('T')[0];
  }

  submit() {
    console.log('requesterEmail saisi :', this.requesterEmail.value);
    console.log('trainerEmail saisi :', this.trainerEmail.value);
    console.log('password saisi :', this.password.value);
    console.log('startdate saisi :', this.startdate.value);
    console.log('starttime saisi :', this.starttime.value);
    console.log('duration saisi :', this.duration.value);
    console.log('durationUnit saisi :', this.durationUnit.value);
    console.log('trainees saisi :', this.traineesEmails.value);
    console.log('environmentType saisi :', this.environmentType.value);
    console.log('title saisi :', this.environmentName.value);
    // à supprimer après la démo du 25/04
    this.dynamicText = "L'ordre de création de l'env. de session \"" + this.environmentName.value + "\" a été envoyé";
  }

  cancel() {
    this.form.reset({
      requesterEmail: '',
      trainerEmail: '',
      password: '',
      startdate: this.defaultFormattedToday,
      starttime: this.defaultStartTime,
      duration: '1',
      durationUnit: this.defaultUnit,
      trainees: '',
      environmentType: '',
      environmentName: '',
    });
    this.updateEnvironmentName();
    // à supprimer après la démo du 25/04
    this.dynamicText = "";
  }

  get requesterEmail() {
    return this.form.get('requesterEmail')!;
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

  get traineesEmails() {
    return this.form.get('traineesEmails')!;
  }

  get environmentType() {
    return this.form.get('environmentType')!;
  }

  get environmentName() {
    return this.form.get('environmentName')!;
  }

}
