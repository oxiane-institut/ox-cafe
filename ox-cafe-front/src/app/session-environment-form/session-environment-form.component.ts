import { CommonModule } from '@angular/common';
import { Component, effect, OnInit, signal } from '@angular/core';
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
  defaultEnvironmentName = this.buildEnvironmentName(this.defaultFormattedToday, this.defaultStartTime);

  formStatus = signal<'submitted' | 'errorSubmission' | 'pending'>('pending');
  startdateSignal = signal<string>(this.defaultFormattedToday);
  starttimeSignal = signal<string>(this.defaultStartTime);

  passwordVisible: boolean = false;

  // à supprimer après la démo du 25/04
  dynamicText: string = "";

  constructor(private fb: FormBuilder) {
    effect(() => {
      const startdate = this.startdateSignal();
      const starttime = this.starttimeSignal();
      if (startdate && starttime) {
        const environmentName = `${startdate} ${starttime}`;
        this.form.get('environmentName')?.setValue(this.buildEnvironmentName(startdate, starttime));
      }
    });
  }

  ngOnInit(): void {
    this.form = this.fb.nonNullable.group({
      requesterEmail: ['', [Validators.required, Validators.email]],
      trainerEmail: ['', [Validators.required, Validators.email]],
      password: ['', Validators.required],
      startdate: [this.defaultFormattedToday, [Validators.required, minDateValidator()]],
      starttime: [this.defaultStartTime, Validators.required],
      duration: [1, [Validators.required, Validators.min(1)]],
      durationUnit: [this.defaultUnit],
      traineesEmails: ['', [Validators.required, emailListValidator()]],
      environmentType: ['', Validators.required],
      environmentName: [this.defaultEnvironmentName, Validators.required],
    });

    this.form.get('startdate')?.valueChanges.subscribe((newValue) => {
      this.startdateSignal.set(newValue);
    });

    this.form.get('starttime')?.valueChanges.subscribe((newValue) => {
      this.starttimeSignal.set(newValue);
    });
  }

  onToggleDurationUnit(event: Event) {
    const input = event.target as HTMLInputElement;
    const isChecked = input.checked;
    const value = isChecked ? 'hours' : 'days';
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
    passwordField.type = this.passwordVisible ? 'text' : 'password';
  }

  private convertDateToString(date: Date) {
    return date.toISOString().split('T')[0];
  }

  private buildEnvironmentName(startdate: string, starttime: string): string {
    return `${startdate} ${starttime}`;
  }

  submit() {
    if (this.form.valid) {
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
      this.formStatus.set('submitted');
      // à supprimer après la démo du 25/04
      this.dynamicText = "L'ordre de création de l'env. de session \"" + this.environmentName.value + "\" a été envoyé";
    } else {
      this.formStatus.set('errorSubmission');
    }
  }

  cancel() {
    this.form.reset();
    this.formStatus.set('pending');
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
