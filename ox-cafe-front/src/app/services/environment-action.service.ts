import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, catchError, map, Observable, of } from 'rxjs';
import { ActionStatus } from '../models/enums/action-state.enum';
import { ActionState } from '../models/types/action-state.model';
import { extractErrorMessage } from '../utils/error-utils';
import { ActionResponseDTO } from '../models/action-response.model';
import { ToastService } from './toast.service';

@Injectable({ providedIn: 'root' })
export class EnvironmentActionService {
  constructor(
    private http: HttpClient,
    private toastService: ToastService,
  ) {}

  private stateSubject = new BehaviorSubject<ActionState>({
    status: ActionStatus.Empty,
  });

  get state$() {
    return this.stateSubject.asObservable();
  }

  executeAction(url: string) {
    this.initState();

    this.http
      .post<ActionResponseDTO>(url, {})
      .pipe(
        map((response: ActionResponseDTO): ActionState => {
          this.toastService.show(response.message);
          return {
            status: ActionStatus.Success,
            response: response,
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
    this.stateSubject.next({ status: ActionStatus.Empty });
  }
}
