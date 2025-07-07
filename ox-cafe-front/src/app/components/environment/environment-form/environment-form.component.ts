import { AsyncPipe, NgClass } from '@angular/common';
import { Component, effect, OnDestroy, OnInit, signal } from '@angular/core';
import {
  FormBuilder,
  FormGroup,
  ReactiveFormsModule,
  Validators,
} from '@angular/forms';
import { map, Observable, Subject, takeUntil } from 'rxjs';
import { EMAIL_SEPARATORS_REGEX } from '../../../constants';
import { EnvironmentPayload } from '../../../models/environment-payload.model';
import { Environment } from '../../../models/environment.model';
import { LoadState } from '../../../models/types/load-state.model';
import { LoadStatus } from '../../../models/enums/load-status.enum';
import { EnvironmentService } from '../../../services/environment.service';
import { convertDateToString } from '../../../utils/date-utils';
import { generateTrigram } from '../../../utils/strings-utils';
import { emailListValidator } from '../../../validators/emails.validator';
import { integerValidator } from '../../../validators/integer.validator';
import { minDateValidator } from '../../../validators/min-date.validator';
import { noSpaceValidator } from '../../../validators/no-space.validator';
import { notOnlyWhitespaceValidator } from '../../../validators/not-only-whitespace.validator';
import { stricterEmailValidator } from '../../../validators/stricter-email.validator';
import { ToastService } from '../../../services/toast.service';

@Component({
  selector: 'ox-environment-form',
  standalone: true,
  imports: [AsyncPipe, NgClass, ReactiveFormsModule],
  templateUrl: './environment-form.component.html',
  styleUrl: './environment-form.component.css',
})
export class EnvironmentFormComponent implements OnInit, OnDestroy {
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

  LoadStatus = LoadStatus;

  private destroy$ = new Subject<void>();

  constructor(
    private fb: FormBuilder,
    private environmentService: EnvironmentService,
    private toastService: ToastService,
  ) {
    this.state$ = this.environmentService.state$;

    effect(() => {
      this.state$.pipe(takeUntil(this.destroy$)).subscribe((state) => {
        if (state.status === LoadStatus.Success && state.data) {
          this.toastService.show(
            `L'environnement "${state.data.name}" est en cours de création`,
          );
          this.reset();
        } else if (state.status === LoadStatus.Error && state.error) {
          console.log(state.error);
          this.toastService.show(`Erreur : ${state.error}`, 'error');
        }
      });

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

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  ngOnInit(): void {
    this.environmentService.initState();
    this.isSubmitDisabled$ = this.state$.pipe(
      map(
        (state: LoadState<Environment>) => state.status !== LoadStatus.Loading,
      ),
    );

    this.form = this.fb.nonNullable.group({
      logicalName: ['', [Validators.required, notOnlyWhitespaceValidator()]],
      trainerName: ['', [Validators.required, notOnlyWhitespaceValidator()]],
      trainerEmail: ['', [Validators.required, stricterEmailValidator()]],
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

    this.form.get('startdate')?.valueChanges.subscribe((newValue) => {
      this.startdateSignal.set(newValue);
    });

    this.form.get('starttime')?.valueChanges.subscribe((newValue) => {
      this.starttimeSignal.set(newValue);
    });

    this.form.get('trainerName')?.valueChanges.subscribe((newValue) => {
      this.trainerNameSignal.set(newValue);
    });
  }

  onToggleDurationUnit(event: Event) {
    const input = event.target as HTMLInputElement;
    const isChecked = input.checked;
    const value = isChecked ? 'hours' : 'days';
    this.form.controls['durationUnit'].setValue(value);
  }

  setTomorrow(): void {
    const tomorrow: Date = this.getTodayPlusDaysate(1);
    this.form.get('startdate')?.setValue(convertDateToString(tomorrow));
  }

  setToday(): void {
    const today: Date = this.getTodayPlusDaysate(0);
    this.form.get('startdate')?.setValue(convertDateToString(today));
  }

  private getTodayPlusDaysate(days: number): Date {
    const date = new Date();
    date.setDate(date.getDate() + days);
    return date;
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
    trainerName: string,
  ): string {
    return `${generateTrigram(trainerName)}-${startdate.replace(/\D/g, '')}-${starttime.replace(/\D/g, '')}`;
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
  }
}
