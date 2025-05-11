import { CommonModule } from '@angular/common';
import { Component, effect, OnInit, OnDestroy, signal } from '@angular/core';
import { FormGroup, FormBuilder, Validators, ReactiveFormsModule } from '@angular/forms';
import { emailListValidator } from '../../validators/emails.validator';
import { minDateValidator } from '../../validators/min-date.validator';
import { EnvironmentService } from '../../services/environment.service';
import { EnvironmentPayload } from '../../models/environment-payload.model';
import { EMAIL_SEPARATOR_REGEX } from '../../constants';
import { notOnlyWhitespaceValidator } from '../../validators/not-only-whitespace.validator';
import { integerValidator } from '../../validators/integer.validator';
import { noSpaceValidator } from '../../validators/no-space.validator';
import { stricterEmailValidator } from '../../validators/stricter-email.validator';
import { Subject, takeUntil } from 'rxjs';
import { ApiResult } from '../../models/api.result.model';

@Component({
  selector: 'ox-environment-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './environment-form.component.html',
  styleUrl: './environment-form.component.css'
})
export class EnvironmentFormComponent implements OnInit, OnDestroy {
  private destroy$ = new Subject<void>();
  form!: FormGroup;
  today: Date = new Date();
  defaultUnit: string = 'days';

  defaultFormattedToday: string = this.today.toISOString().split('T')[0];
  defaultStartTime: string = '09:30';
  trainerName: string = '';
  defaultName = '';

  formStatus = signal<'submitted' | 'errorSubmission' | 'pending'>('pending');
  startdateSignal = signal<string>(this.defaultFormattedToday);
  starttimeSignal = signal<string>(this.defaultStartTime);
  trainerNameSignal = signal<string>(this.trainerName);

  passwordVisible: boolean = false;
  errorMessage: string = "";
  successMessage: string = "";

  constructor(private fb: FormBuilder, private environmentService: EnvironmentService) {
    effect(() => {
      const startdate = this.startdateSignal();
      const starttime = this.starttimeSignal();
      const trainerName = this.trainerNameSignal();

      if (startdate && starttime && trainerName) {
        this.form.get('name')?.setValue(this.buildEnvironmentName(startdate, starttime, trainerName));
      }
    });
  }

  ngOnInit(): void {
    this.form = this.fb.nonNullable.group({
      requesterEmail: ['', [Validators.required, stricterEmailValidator()]],
      trainerName: ['', [Validators.required, notOnlyWhitespaceValidator()]],
      trainerEmail: ['', [Validators.required, stricterEmailValidator()]],
      password: ['', [Validators.required, notOnlyWhitespaceValidator()]],
      startdate: [this.defaultFormattedToday, [Validators.required, minDateValidator()]],
      starttime: [this.defaultStartTime, Validators.required],
      duration: [1, [Validators.required, Validators.min(1), integerValidator()]],
      durationUnit: [this.defaultUnit],
      traineesEmails: ['', [Validators.required, emailListValidator()]],
      type: ['', [Validators.required, notOnlyWhitespaceValidator(), noSpaceValidator()]],
      name: [this.defaultName, [Validators.required, Validators.maxLength(32), notOnlyWhitespaceValidator(), noSpaceValidator()]],
    });

    this.form.get('startdate')?.valueChanges
      .pipe(takeUntil(this.destroy$))
      .subscribe((newValue) => {
        this.startdateSignal.set(newValue);
      });

    this.form.get('starttime')?.valueChanges
      .pipe(takeUntil(this.destroy$))
      .subscribe((newValue) => {
        this.starttimeSignal.set(newValue);
      });

    this.form.get('trainerName')?.valueChanges
      .pipe(takeUntil(this.destroy$))
      .subscribe((newValue) => {
        this.trainerNameSignal.set(newValue);
      });
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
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

  private formToPayload(): EnvironmentPayload {
    const raw = this.form.getRawValue();
    return {
      ...raw,
      trainees: raw.traineesEmails
        .split(EMAIL_SEPARATOR_REGEX)
        .map((email: string) => email.trim())
        .filter((email: string) => email.length > 0)
    };
  }

  private convertDateToString(date: Date) {
    return date.toISOString().split('T')[0];
  }

  private buildEnvironmentName(startdate: string, starttime: string, trainerTrigram: string): string {
    return `${this.generateTrigram(trainerTrigram)}-${startdate.replace(/\D/g, '')}-${starttime.replace(/\D/g, '')}`;
  }

  private generateTrigram(name: string): string {
    if (!name) return '';

    const normalized = name
      .normalize('NFD')
      .replace(/[\u0300-\u036f]/g, '')
      .toUpperCase()
      .replace(/[^A-Z\s]/g, '');

    const words = normalized
      .trim()
      .split(/\s+/)
      .filter(Boolean)
      .map(w => w.toUpperCase());

    if (words.length === 1) {
      return words[0].substring(0, 3);
    } else if (words.length === 2) {
      return words[0][0] + words[1].substring(0, 2);
    } else {
      return words[0][0] + words[1][0] + words[2][0];
    }
  }

  submit(): void {
    if (this.form.valid) {
      this.environmentService.createEnvironment(this.formToPayload()).subscribe((result: ApiResult<EnvironmentPayload>) => {
        if (result.success) {
          console.log('✅ Environnement créé :', result.data);
          this.form.disable();
          this.formStatus.set('submitted');
          // à supprimer après la démo du 25/04
          console.log("result:", result);
          this.successMessage = "L'environnement \"" + result.data.name + "\" est en cours de construction.";
        } else {
          console.error('❌ Erreur côté serveur :', result.error);
          this.formStatus.set('errorSubmission');
          this.errorMessage = result.error.status + " error - " + result.error.statusText + ". Please show console log.";
        }
      });
    }
  }

  cancel() {
    this.form.reset();
    this.form.enable();
    this.formStatus.set('pending');
    this.errorMessage = "";
    this.successMessage = "";
  }

  get name() {
    return this.form.get('name')!;
  }

}
