import { FormControl } from '@angular/forms';
import { stricterEmailValidator } from './stricter-email.validator'; // Remplace par le bon chemin

describe('stricterEmailValidator', () => {

    it('should return null for a valid email', () => {
        const control = new FormControl('test@example.com');
        const result = stricterEmailValidator()(control);
        expect(result).toBeNull();  // Aucun message d'erreur, validation réussie
    });

    it('should return invalidEmail error for an invalid email', () => {
        const control = new FormControl('invalid-email');
        const result = stricterEmailValidator()(control);
        expect(result).toEqual({ invalidEmail: true });
    });

    it('should return emptyEmail error for an empty string', () => {
        const control = new FormControl('');
        const result = stricterEmailValidator()(control);
        expect(result).toEqual({ emptyEmail: true });
    });

    it('should return emptyEmail error for null', () => {
        const control = new FormControl(null);
        const result = stricterEmailValidator()(control);
        expect(result).toEqual({ emptyEmail: true });
    });

    it('should return emptyEmail error for undefined', () => {
        const control = new FormControl(undefined);
        const result = stricterEmailValidator()(control);
        expect(result).toEqual({ emptyEmail: true });
    });
});