import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, catchError, map, Observable, of } from 'rxjs';
import { ActionStatus } from '../models/enums/action-state.enum';
import { ActionState } from '../models/types/action-state.model';
import { extractErrorMessage } from '../utils/error-utils';

@Injectable({ providedIn: 'root' })
export class EnvironmentActionService {
  constructor(private http: HttpClient) {}

  private stateSubject = new BehaviorSubject<ActionState>({
    status: ActionStatus.Empty,
  });

  get state$() {
    return this.stateSubject.asObservable();
  }

  executeAction(url: string) {
    this.initState();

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

  initState() {
    this.updateState(ActionStatus.Empty);
  }

  private updateState(status: ActionStatus, error = ''): void {
    this.stateSubject.next({ status, error });
  }
}
