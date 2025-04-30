import { AbstractControl, ValidationErrors, ValidatorFn } from '@angular/forms';

export function minDateValidator(): ValidatorFn {
    return (control: AbstractControl): ValidationErrors | null => {
        if (!control.value) {
            return null; // Si le champ est vide, pas d'erreur
        }

        const today = new Date();
        const selectedDate = new Date(control.value);

        // On fixe l'heure à 00:00:00 pour comparer uniquement les dates (pas l'heure)
        today.setHours(0, 0, 0, 0);
        selectedDate.setHours(0, 0, 0, 0);

        // Vérifie si la date sélectionnée est inférieure à la date d'aujourd'hui
        if (selectedDate < today) {
            return { minDate: true }; // Si la date est inférieure à aujourd'hui
        }

        return null; // Si la date est valide (>= aujourd'hui)
    };
}
