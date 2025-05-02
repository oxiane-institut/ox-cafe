import { AbstractControl, ValidationErrors, ValidatorFn } from '@angular/forms';
import { TRAINEES_SEPARATOR } from '../constants';

export function emailListValidator(): ValidatorFn {
    return (control: AbstractControl): ValidationErrors | null => {
        if (!control.value || control.value.replaceAll(TRAINEES_SEPARATOR, '').trim() === '') {
            return { emptyEmailList: true };
        }

        const emailPattern = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;
        const emails = control.value.trim().split(TRAINEES_SEPARATOR).map((email: string) => email.trim());

        for (const email of emails) {
            if (!emailPattern.test(email) && email.length !== 0) {
                return { invalidEmail: true };
            }
        }

        return null;
    };
}
