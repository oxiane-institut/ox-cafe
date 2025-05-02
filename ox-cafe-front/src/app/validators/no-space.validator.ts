import { AbstractControl, ValidationErrors, ValidatorFn } from '@angular/forms';

export function noSpaceValidator(): ValidatorFn {
    return (control: AbstractControl): ValidationErrors | null => {
        if (!control.value) {
            return null; // Si le champ est vide, on ne le valide pas
        }

        const hasSpace = /\s/.test(control.value); // Vérifie s'il y a un espace
        return hasSpace ? { noSpace: true } : null;
    };
}