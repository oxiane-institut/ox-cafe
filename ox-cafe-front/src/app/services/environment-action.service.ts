import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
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

  handleGet(action: Action) {
    // 17/07/2à25 : pour l'instant, on n'a qu'un get de l'environnement pour avoir sa verion en PDF et HTML
    console.log('GET', action.href);

    const headers = new HttpHeaders({ Accept: action.rel });

    this.http
      .get(action.href, {
        headers,
        responseType: 'blob',
      })
      .subscribe({
        next: (blob) => {
          const fileURL = URL.createObjectURL(blob);
          window.open(fileURL, '_blank'); // 👈 Ouvre le PDF dans un nouvel onglet
        },
        error: (err) => {
          console.error('Erreur lors du téléchargement du PDF', err);
        },
      });
  }

  handlePost(action: Action) {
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
  }

  handleDefault(action: Action) {
    console.warn('Méthode non supportée', action.method);
  }

  initState() {
    this.stateSubject.next({ status: ActionStatus.Empty });
  }
}
