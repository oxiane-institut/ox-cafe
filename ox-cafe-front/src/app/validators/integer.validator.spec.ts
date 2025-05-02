// integer.validator.spec.ts
import { FormControl } from '@angular/forms';
import { integerValidator } from './integer.validator';

describe('integerValidator', () => {
    it('should return null for valid integers', () => {
        expect(integerValidator()(new FormControl(5))).toBeNull();
        expect(integerValidator()(new FormControl('42'))).toBeNull();
    });

    it('should return error for non-integers', () => {
        expect(integerValidator()(new FormControl('3.14'))).toEqual({ notInteger: true });
        expect(integerValidator()(new FormControl('abc'))).toEqual({ notInteger: true });
        expect(integerValidator()(new FormControl(''))).toBeNull(); // handled as optional
    });
});