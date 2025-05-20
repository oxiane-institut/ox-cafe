import { Component, effect, OnInit, OnDestroy, signal } from '@angular/core';
import {
  FormGroup,
  FormBuilder,
  Validators,
  ReactiveFormsModule,
} from '@angular/forms';
import { emailListValidator } from '../../validators/emails.validator';
import { minDateValidator } from '../../validators/min-date.validator';
import { EnvironmentService } from '../../services/environment.service';
import { EnvironmentPayload } from '../../models/environment-payload.model';
import { EMAIL_SEPARATORS_REGEX } from '../../constants';
import { notOnlyWhitespaceValidator } from '../../validators/not-only-whitespace.validator';
import { integerValidator } from '../../validators/integer.validator';
import { noSpaceValidator } from '../../validators/no-space.validator';
import { stricterEmailValidator } from '../../validators/stricter-email.validator';
import { map, Observable, Subject, takeUntil } from 'rxjs';
import { LoadState } from '../../models/load-state.model';
import { LoadStatus } from '../../models/load-status.enum';
import { generateTrigram } from '../../utils/strings-utils';
import { convertDateToString } from '../../utils/date-utils';
import { Environment } from '../../models/environment.model';
import { AsyncPipe, NgClass } from '@angular/common';

@Component({
  selector: 'ox-environment-form',
  standalone: true,
  imports: [AsyncPipe, NgClass, ReactiveFormsModule],
  templateUrl: './environment-form.component.html',
  styleUrl: './environment-form.component.css',
})
export class EnvironmentFormComponent implements OnInit, OnDestroy {
  private destroy$ = new Subject<void>();
  form!: FormGroup;
  today: Date = new Date();
  defaultUnit: string = 'days';
  state$: Observable<LoadState<Environment>>;
  isSubmitDisabled$!: Observable<boolean>;

  defaultFormattedToday: string = this.today.toISOString().split('T')[0];
  defaultStartTime: string = '09:30';
  trainerName: string = '';
  defaultName = '';

  startdateSignal = signal<string>(this.defaultFormattedToday);
  starttimeSignal = signal<string>(this.defaultStartTime);
  trainerNameSignal = signal<string>(this.trainerName);

  passwordVisible: boolean = false;
  errorMessage: string = '';
  successMessage: string = '';

  LoadStatus = LoadStatus;

  constructor(
    private fb: FormBuilder,
    private environmentService: EnvironmentService,
  ) {
    this.state$ = this.environmentService.state$;

    effect(() => {
      const startdate = this.startdateSignal();
      const starttime = this.starttimeSignal();
      const trainerName = this.trainerNameSignal();

      if (startdate && starttime && trainerName) {
        this.form
          .get('name')
          ?.setValue(
            this.buildEnvironmentName(startdate, starttime, trainerName),
          );
      }
    });
  }

  ngOnInit(): void {
    this.environmentService.initState();
    this.isSubmitDisabled$ = this.state$.pipe(
      map((state: LoadState<Environment>) => state.status !== LoadStatus.Empty),
    );

    this.form = this.fb.nonNullable.group({
      requesterEmail: ['', [Validators.required, stricterEmailValidator()]],
      trainerName: ['', [Validators.required, notOnlyWhitespaceValidator()]],
      trainerEmail: ['', [Validators.required, stricterEmailValidator()]],
      password: ['', [Validators.required, notOnlyWhitespaceValidator()]],
      startdate: [
        this.defaultFormattedToday,
        [Validators.required, minDateValidator()],
      ],
      starttime: [this.defaultStartTime, Validators.required],
      duration: [
        1,
        [Validators.required, Validators.min(1), integerValidator()],
      ],
      durationUnit: [this.defaultUnit],
      traineesEmails: ['', [Validators.required, emailListValidator()]],
      type: [
        '',
        [Validators.required, notOnlyWhitespaceValidator(), noSpaceValidator()],
      ],
      name: [
        this.defaultName,
        [
          Validators.required,
          Validators.maxLength(32),
          notOnlyWhitespaceValidator(),
          noSpaceValidator(),
        ],
      ],
    });

    this.form
      .get('startdate')
      ?.valueChanges.pipe(takeUntil(this.destroy$))
      .subscribe((newValue) => {
        this.startdateSignal.set(newValue);
      });

    this.form
      .get('starttime')
      ?.valueChanges.pipe(takeUntil(this.destroy$))
      .subscribe((newValue) => {
        this.starttimeSignal.set(newValue);
      });

    this.form
      .get('trainerName')
      ?.valueChanges.pipe(takeUntil(this.destroy$))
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
    this.form.get('startdate')?.setValue(convertDateToString(tomorrow));
  }

  togglePasswordVisibility() {
    this.passwordVisible = !this.passwordVisible;
    const passwordField = document.getElementById(
      'password',
    ) as HTMLInputElement;
    passwordField.type = this.passwordVisible ? 'text' : 'password';
  }

  private formToPayload(): EnvironmentPayload {
    const raw = this.form.getRawValue();
    return {
      ...raw,
      trainees: raw.traineesEmails
        .split(EMAIL_SEPARATORS_REGEX)
        .map((email: string) => email.trim())
        .filter((email: string) => email.length > 0),
    };
  }

  private buildEnvironmentName(
    startdate: string,
    starttime: string,
    trainerTrigram: string,
  ): string {
    return `${generateTrigram(trainerTrigram)}-${startdate.replace(/\D/g, '')}-${starttime.replace(/\D/g, '')}`;
  }

  submit(): void {
    if (this.form.valid) {
      this.environmentService.createEnvironment(this.formToPayload());
    }
  }

  reset() {
    this.form.reset();
    this.form.enable();
    this.environmentService.initState();
    this.errorMessage = '';
    this.successMessage = '';
  }

  get name() {
    return this.form.get('name')!;
  }
}
