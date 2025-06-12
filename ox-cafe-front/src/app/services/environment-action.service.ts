import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, catchError, map, Observable, of } from 'rxjs';
import { ActionStatus } from '../models/action-state.enum';
import { ActionState } from '../models/action-status.model';
import { extractErrorMessage } from '../utils/error-utils';

@Injectable({ providedIn: 'root' })
export class EnvironmentActionService {
  private apiUrl = '/api/environments';

  constructor(private http: HttpClient) {}

  private updateState(status: ActionStatus, error = ''): void {
    this.stateSubject.next({ status, error });
  }

  private stateSubject = new BehaviorSubject<ActionState>({
    status: ActionStatus.Empty,
  });

  get state$() {
    return this.stateSubject.asObservable();
  }

  initState() {
    this.updateState(ActionStatus.Empty);
  }

  stopEnvironment(id: number) {
    this.updateState(ActionStatus.Empty);

    this.http
      .post(`${this.apiUrl}/${id}/stop`, {})
      .pipe(
        map((): ActionState => {
          return {
            status: ActionStatus.Success,
          };
        }),
        catchError((err): Observable<ActionState> => {
          const errorMsg = extractErrorMessage(err);
          return of({ status: ActionStatus.Error, error: errorMsg });
        }),
      )
      .subscribe((state) => this.stateSubject.next(state));
  }

  startEnvironment(id: number) {
    this.updateState(ActionStatus.Empty);

    this.http
      .post(`${this.apiUrl}/${id}/start`, {})
      .pipe(
        map((): ActionState => {
          return {
            status: ActionStatus.Success,
          };
        }),
        catchError((err): Observable<ActionState> => {
          const errorMsg = extractErrorMessage(err);
          return of({ status: ActionStatus.Error, error: errorMsg });
        }),
      )
      .subscribe((state) => this.stateSubject.next(state));
  }

  executeAction(url: string) {
    this.updateState(ActionStatus.Empty);

    this.http
      .post(url, {})
      .pipe(
        map((): ActionState => {
          return {
            status: ActionStatus.Success,
          };
        }),
        catchError((err): Observable<ActionState> => {
          const errorMsg = extractErrorMessage(err);
          return of({ status: ActionStatus.Error, error: errorMsg });
        }),
      )
      .subscribe((state) => this.stateSubject.next(state));
  }
}
