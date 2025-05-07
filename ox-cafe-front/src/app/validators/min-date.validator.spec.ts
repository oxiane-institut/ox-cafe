import { FormControl } from '@angular/forms';
import { minDateValidator } from './min-date.validator';

describe('minDateValidator', () => {
    const validator = minDateValidator();

    it('should return { emptyDate: true } if value is null', () => {
        const control = new FormControl(null);
        expect(validator(control)).toEqual({ emptyDate: true });
    });

    it('should return { emptyDate: true } if value is empty string', () => {
        const control = new FormControl('');
        expect(validator(control)).toEqual({ emptyDate: true });
    });

    it('should return { minDate: true } if value is before today', () => {
        const yesterday = new Date();
        yesterday.setDate(yesterday.getDate() - 1);
        const control = new FormControl(yesterday.toISOString().split('T')[0]);
        expect(validator(control)).toEqual({ minDate: true });
    });

    it('should return null if value is today', () => {
        const today = new Date();
        const control = new FormControl(today.toISOString().split('T')[0]);
        expect(validator(control)).toBeNull();
    });

    it('should return null if value is after today', () => {
        const tomorrow = new Date();
        tomorrow.setDate(tomorrow.getDate() + 1);
        const control = new FormControl(tomorrow.toISOString().split('T')[0]);
        expect(validator(control)).toBeNull();
    });
});