import { FormControl } from '@angular/forms';
import { notOnlyWhitespaceValidator } from './not-only-whitespace.validator';

describe('notOnlyWhitespaceValidator', () => {
    it('should return error if input is only whitespace', () => {
        const control = new FormControl('    ');
        const result = notOnlyWhitespaceValidator()(control);
        expect(result).toEqual({ onlyWhitespace: true });
    });

    it('should return null if input has non-whitespace characters', () => {
        const control = new FormControl('Hello');
        const result = notOnlyWhitespaceValidator()(control);
        expect(result).toBeNull();
    });

    it('should return null if input is null', () => {
        const control = new FormControl(null);
        const result = notOnlyWhitespaceValidator()(control);
        expect(result).toBeNull();
    });

    it('should return null if input is empty string', () => {
        const control = new FormControl('');
        const result = notOnlyWhitespaceValidator()(control);
        expect(result).toEqual({ onlyWhitespace: true });
    });
});