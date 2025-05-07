import { AbstractControl, ValidationErrors, ValidatorFn } from '@angular/forms';
import { EMAIL_REGEX } from '../constants';

export function stricterEmailValidator(): ValidatorFn {
    return (control: AbstractControl): ValidationErrors | null => {
        const value = control.value;

        if (value === null || value === undefined || value === '') {
            return { emptyEmail: true };
        }

        return EMAIL_REGEX.test(value) ? null : { invalidEmail: true };
    };
}