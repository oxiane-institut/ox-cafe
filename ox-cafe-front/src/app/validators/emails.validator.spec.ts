import { FormControl } from '@angular/forms';
import { emailListValidator } from './emails.validator';
import { TRAINEES_SEPARATOR } from '../constants';

describe('emailListValidator', () => {
    it('should return null for a list of valid emails', () => {
        const control = new FormControl(`john.doe@example.com${TRAINEES_SEPARATOR}jane.doe@test.org`);
        const result = emailListValidator()(control);
        expect(result).toBeNull();
    });

    it('should return error if the value is null or empty', () => {
        expect(emailListValidator()(new FormControl(null))).toEqual({ emptyEmailList: true });
        expect(emailListValidator()(new FormControl(''))).toEqual({ emptyEmailList: true });
    });

    it('should return error if the value is only white and ;', () => {
        expect(emailListValidator()(new FormControl('    '))).toEqual({ emptyEmailList: true });
        expect(emailListValidator()(new FormControl('   ;    ;'))).toEqual({ emptyEmailList: true });
    });

    it('should return error for at least one invalid email', () => {
        const control = new FormControl(`valid@example.com${TRAINEES_SEPARATOR}invalid-email`);
        const result = emailListValidator()(control);
        expect(result).toEqual({ invalidEmail: true });
    });

    it('should ignore empty entries but validate non-empty invalid ones', () => {
        const control = new FormControl(`${TRAINEES_SEPARATOR}invalid-email${TRAINEES_SEPARATOR}`);
        const result = emailListValidator()(control);
        expect(result).toEqual({ invalidEmail: true });
    });

    it('should trim emails before validation', () => {
        const control = new FormControl(`  valid@example.com  ${TRAINEES_SEPARATOR} test@test.com `);
        const result = emailListValidator()(control);
        expect(result).toBeNull();
    });
});