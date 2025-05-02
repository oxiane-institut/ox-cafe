import { AbstractControl, ValidationErrors, ValidatorFn } from '@angular/forms';

export function notOnlyWhitespaceValidator(): ValidatorFn {
    return (control: AbstractControl): ValidationErrors | null => {
        if (typeof control.value === 'string' && control.value.trim().length === 0) {
            return { onlyWhitespace: true };
        }
        return null;
    };
}