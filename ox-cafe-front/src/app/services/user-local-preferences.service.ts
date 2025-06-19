import { Injectable } from '@angular/core';

export interface UserPreferences {
  showAbsent: boolean;
}

const STORAGE_KEY = 'userPreferences';

@Injectable({ providedIn: 'root' })
export class UserLocalPreferencesService {
  private preferences: UserPreferences = {
    showAbsent: false,
  };

  constructor() {
    this.load();
  }

  private load() {
    const stored = localStorage.getItem(STORAGE_KEY);
    if (stored) {
      try {
        this.preferences = JSON.parse(stored);
      } catch {
        console.warn('UserPreferences: données corrompues, réinitialisation');
        this.save();
      }
    } else {
      this.save();
    }
  }

  private save() {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(this.preferences));
  }

  getPreferences(): UserPreferences {
    return { ...this.preferences };
  }

  updatePreferences(newPrefs: Partial<UserPreferences>) {
    this.preferences = { ...this.preferences, ...newPrefs };
    this.save();
  }
}
