import { AbstractControl, ValidationErrors, ValidatorFn } from '@angular/forms';
import { EMAIL_REGEX, EMAIL_SEPARATOR_REGEX } from '../constants';

export function emailListValidator(): ValidatorFn {
    return (control: AbstractControl): ValidationErrors | null => {
        const rawValue = control.value;

        if (!rawValue || typeof rawValue !== 'string') {
            return { emptyEmailList: true };
        }

        // Normaliser les séparateurs : ; , espace, \n, \t, etc.
        const emails = rawValue
            .split(EMAIL_SEPARATOR_REGEX)
            .map(email => email.trim())
            .filter(email => email.length > 0);

        if (emails.length === 0) {
            return { emptyEmailList: true };
        }

        const hasInvalidEmail = emails.some(email => !EMAIL_REGEX.test(email));
        if (hasInvalidEmail) {
            return { invalidEmail: true };
        }

        return null;
    };
}
