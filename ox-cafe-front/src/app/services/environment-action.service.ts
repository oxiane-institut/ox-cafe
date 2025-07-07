import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, catchError, map, Observable, of } from 'rxjs';
import { ActionStatus } from '../models/enums/action-state.enum';
import { ActionState } from '../models/types/action-state.model';
import { extractErrorMessage } from '../utils/error-utils';
import { ActionResponseDTO } from '../models/action-response.model';
import { ToastService } from './toast.service';
import { Action } from '../models/action-environment.model';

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

  executeAction(action: Action) {
    this.initState();

    const handlers: Record<string, (action: Action) => void> = {
      GET: this.handleGet.bind(this),
      POST: this.handlePost.bind(this),
      PUT: this.handlePut.bind(this),
      DELETE: this.handleDelete.bind(this),
    };

    const handler = handlers[action.method] || this.handleDefault.bind(this);
    handler(action);
  }

  // Exemple des handlers (à adapter à ton cas)
  handleGet(action: Action) {
    // code pour GET
    console.log('GET', action.href);
    // Appelle ici ta requête HTTP GET, etc.
  }

  handlePost(action: Action) {
    // code pour POST
    console.log('POST', action.href);

    this.http
      .post<ActionResponseDTO>(action.href, {})
      .pipe(
        map((response: ActionResponseDTO): ActionState => {
          this.toastService.show(response.message);
          return {
            status: ActionStatus.Success,
            response: response,
          };
        }),
        catchError((err): Observable<ActionState> => {
          console.error(err);
          const errorMsg = extractErrorMessage(err);
          this.toastService.show('[Erreur] ' + errorMsg);
          return of({ status: ActionStatus.Error, error: errorMsg });
        }),
      )
      .subscribe((state) => this.stateSubject.next(state));
  }

  handlePut(action: Action) {
    console.log('PUT', action.href);

    this.http
      .put<ActionResponseDTO>(action.href, {})
      .pipe(
        map((response: ActionResponseDTO): ActionState => {
          this.toastService.show(response.message);
          return {
            status: ActionStatus.Success,
            response: response,
          };
        }),
        catchError((err): Observable<ActionState> => {
          console.error(err);
          const errorMsg = extractErrorMessage(err);
          this.toastService.show('[Erreur] ' + errorMsg);
          return of({ status: ActionStatus.Error, error: errorMsg });
        }),
      )
      .subscribe((state) => this.stateSubject.next(state));
  }

  handleDelete(action: Action) {
    console.log('DELETE', action.href);
    // Appelle ta requête HTTP DELETE
  }

  handleDefault(action: Action) {
    console.warn('Méthode non supportée', action.method);
  }

  initState() {
    this.stateSubject.next({ status: ActionStatus.Empty });
  }
}
