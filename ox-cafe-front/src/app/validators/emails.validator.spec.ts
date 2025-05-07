import { FormControl } from '@angular/forms';
import { emailListValidator } from './emails.validator';

describe('emailListValidator', () => {
    it('should return null for a valid comma-separated list', () => {
        const control = new FormControl('user1@example.com,user2@example.com', emailListValidator());
        expect(control.errors).toBeNull();
    });

    it('should return null for a valid list with mixed separators', () => {
        const control = new FormControl('user1@example.com; user2@example.com\nuser3@example.com\tuser4@example.com', emailListValidator());
        expect(control.errors).toBeNull();
    });

    it('should return an error if the list is empty', () => {
        const control = new FormControl('', emailListValidator());
        expect(control.errors).toEqual({ emptyEmailList: true });
    });

    it('should return an error if the list contains only separators', () => {
        const control = new FormControl(', ; \n\t', emailListValidator());
        expect(control.errors).toEqual({ emptyEmailList: true });
    });

    it('should return an error if one of the emails is invalid', () => {
        const control = new FormControl('user1@example.com, invalid-email', emailListValidator());
        expect(control.errors).toEqual({ invalidEmail: true });
    });

    it('should trim spaces and still validate properly', () => {
        const control = new FormControl('  user1@example.com ,  user2@example.com  ', emailListValidator());
        expect(control.errors).toBeNull();
    });

    it('should ignore empty segments between separators', () => {
        const control = new FormControl('user1@example.com,,user2@example.com', emailListValidator());
        expect(control.errors).toBeNull();
    });

    it('should return invalidEmail if all are invalid', () => {
        const control = new FormControl('foo@@bar, bar.com', emailListValidator());
        expect(control.errors).toEqual({ invalidEmail: true });
    });
});