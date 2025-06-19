import { TestBed } from '@angular/core/testing';

import { UserLocalPreferencesService } from './user-local-preferences.service';

describe('UserPreferencesService', () => {
  let service: UserLocalPreferencesService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(UserLocalPreferencesService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
