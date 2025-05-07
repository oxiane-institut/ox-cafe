import { AbstractControl, ValidationErrors, ValidatorFn } from '@angular/forms';

export function integerValidator(): ValidatorFn {
    return (control: AbstractControl): ValidationErrors | null => {
        if (control.value === null || control.value === undefined || control.value === '') {
            return null;
        }

        const value = Number(control.value);
        if (!Number.isInteger(value)) {
            return { notInteger: true };
        }

        return null;
    };
}