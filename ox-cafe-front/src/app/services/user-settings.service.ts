import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, catchError, map, Observable, of } from 'rxjs';
import { extractErrorMessage } from '../utils/error-utils';
import { LoadStatus } from '../models/enums/load-status.enum';
import { LoadState } from '../models/types/load-state.model';
import { UserSettingsDTO } from '../models/dtos/user-settings-dto.model';
import { UserSettings } from '../models/user-settings.model';
import { mapDtoToUser } from '../mappers/user.mapper';

@Injectable({ providedIn: 'root' })
export class UserService {
  private apiUrl = '/api/user';

  constructor(private http: HttpClient) {}

  private stateSubject = new BehaviorSubject<LoadState<any>>({
    status: LoadStatus.Empty,
  });

  get state$() {
    return this.stateSubject.asObservable();
  }

  loadPreferences(): void {
    this.initState();

    this.http
      .get<UserSettingsDTO>(`${this.apiUrl}/settings`)
      .pipe(
        map((dto): LoadState<UserSettings> => {
          console.log('dto:', dto);
          return {
            status: LoadStatus.Success,
            data: mapDtoToUser(dto),
          };
        }),
        catchError((err): Observable<LoadState<UserSettings>> => {
          const errorMsg = extractErrorMessage(err);
          return of({
            status: LoadStatus.Error,
            error: errorMsg,
          });
        }),
      )
      .subscribe((state) => this.stateSubject.next(state));
  }

  initState() {
    this.updateState(LoadStatus.Loading);
  }

  private updateState(status: LoadStatus, data = null, error = ''): void {
    this.stateSubject.next({ status, data, error });
  }
}
