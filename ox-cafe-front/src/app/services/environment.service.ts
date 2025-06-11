import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, catchError, map, Observable, of } from 'rxjs';
import { EnvironmentPayload } from '../models/environment-payload.model';
import { EnvironmentDTO } from '../models/environment-dto.model';
import { extractErrorMessage } from '../utils/error-utils';
import { LoadStatus } from '../models/load-status.enum';
import { LoadState } from '../models/load-state.model';
import { Environment } from '../models/environment.model';
import {
  mapDtoToEnvironment,
  mapDtoToEnvironments,
} from '../mappers/environment.mapper';

@Injectable({ providedIn: 'root' })
export class EnvironmentService {
  private apiUrl = '/api/environments';

  constructor(private http: HttpClient) {}

  private updateState(status: LoadStatus, data = null, error = ''): void {
    this.stateSubject.next({ status, data, error });
  }

  private stateSubject = new BehaviorSubject<LoadState<any>>({
    status: LoadStatus.Loading,
  });

  get state$() {
    return this.stateSubject.asObservable();
  }

  initState() {
    this.updateState(LoadStatus.Empty);
  }

  createEnvironment(payload: EnvironmentPayload): void {
    this.updateState(LoadStatus.Loading);

    this.http
      .post<EnvironmentDTO>(this.apiUrl, payload)
      .pipe(
        map(
          (dto): LoadState<Environment> => ({
            status: LoadStatus.Success,
            data: mapDtoToEnvironment(dto),
          }),
        ),
        catchError((err): Observable<LoadState<Environment>> => {
          const errorMsg = extractErrorMessage(err);
          return of({
            status: LoadStatus.Error,
            error: errorMsg,
          });
        }),
      )
      .subscribe((state) => this.stateSubject.next(state));
  }

  loadEnvironment(id: number): void {
    this.updateState(LoadStatus.Loading);

    this.http
      .get<EnvironmentDTO>(`${this.apiUrl}/${id}`)
      .pipe(
        map((dto): LoadState<Environment> => {
          if (!dto) {
            return {
              status: LoadStatus.Empty,
            };
          }
          return {
            status: LoadStatus.Success,
            data: mapDtoToEnvironment(dto),
          };
        }),
        catchError((err): Observable<LoadState<Environment>> => {
          const errorMsg = extractErrorMessage(err);
          return of({
            status: LoadStatus.Error,
            error: errorMsg,
          });
        }),
      )
      .subscribe((state) => this.stateSubject.next(state));
  }

  loadEnvironments(): void {
    this.updateState(LoadStatus.Loading);

    this.http
      .get<EnvironmentDTO[]>(this.apiUrl)
      .pipe(
        map((dtos): LoadState<Environment[]> => {
          if (dtos == null || dtos.length === 0) {
            return {
              status: LoadStatus.Empty,
            };
          }
          return {
            status: LoadStatus.Success,
            data: mapDtoToEnvironments(dtos),
          };
        }),
        catchError((err): Observable<LoadState<Environment[]>> => {
          const errorMsg = extractErrorMessage(err);
          return of({ status: LoadStatus.Error, error: errorMsg });
        }),
      )
      .subscribe((state) => this.stateSubject.next(state));
  }

  stopEnvironment(id: number) {
    this.http.post(`${this.apiUrl}/${id}/stop`, {}).subscribe({
      next: () => {
        console.log('Environnement marqué comme "en cours d’arret"');
      },
      error: (err) => {
        console.error('Erreur lors de l’arret de l’environnement :', err);
      },
    });
  }

  startEnvironment(id: number) {
    this.http.post(`${this.apiUrl}/${id}/start`, {}).subscribe({
      next: () => {
        console.log('Environnement marqué comme "en cours d’arret"');
      },
      error: (err) => {
        console.error('Erreur lors de l’arret de l’environnement :', err);
      },
    });
  }

  finishEnvironment(id: number): void {
    this.http.post(`${this.apiUrl}/${id}/complete`, {}).subscribe({
      next: () => {
        console.log('Environnement marqué comme complet avec succès.');
      },
      error: (err) => {
        console.error(
          'Erreur lors de la finalisation de l’environnement :',
          err,
        );
      },
    });
  }
}
