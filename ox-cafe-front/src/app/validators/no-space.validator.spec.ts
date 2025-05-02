import { FormControl } from '@angular/forms';
import { noSpaceValidator } from './no-space.validator';

describe('noSpaceValidator', () => {
    it('should return null if there is no space in the value', () => {
        const control = new FormControl('validText');
        const result = noSpaceValidator()(control);
        expect(result).toBeNull();
    });

    it('should return an error object if there is a space in the value', () => {
        const control = new FormControl('invalid text');
        const result = noSpaceValidator()(control);
        expect(result).toEqual({ noSpace: true });
    });

    it('should return null if the value is empty', () => {
        const control = new FormControl('');
        const result = noSpaceValidator()(control);
        expect(result).toBeNull();
    });
});