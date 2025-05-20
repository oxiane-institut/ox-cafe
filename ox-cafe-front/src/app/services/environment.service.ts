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
          (dto) =>
            ({
              status: LoadStatus.Success,
              data: mapDtoToEnvironment(dto),
            }) as LoadState<Environment>,
        ),
        catchError((err) => {
          const errorMsg = extractErrorMessage(err);
          return of({
            status: LoadStatus.Error,
            error: errorMsg,
          } as LoadState<Environment>);
        }),
      )
      .subscribe((state) => this.stateSubject.next(state));
  }

  loadEnvironment(id: number): void {
    this.updateState(LoadStatus.Loading);

    this.http
      .get<EnvironmentDTO>(`${this.apiUrl}/${id}`)
      .pipe(
        map((dto) => {
          if (!dto) {
            return {
              status: LoadStatus.Empty,
            } as LoadState<Environment>;
          }
          return {
            status: LoadStatus.Success,
            data: mapDtoToEnvironment(dto),
          } as LoadState<Environment>;
        }),
        catchError((err) => {
          const errorMsg = extractErrorMessage(err);
          return of({
            status: LoadStatus.Error,
            error: errorMsg,
          } as LoadState<Environment>);
        }),
      )
      .subscribe((state) => this.stateSubject.next(state));
  }

  loadEnvironments(): void {
    this.updateState(LoadStatus.Loading);

    this.http
      .get<EnvironmentDTO[]>(this.apiUrl) // retourne un observable
      .pipe(
        map((dtos): LoadState<Environment[]> => {
          if (dtos.length === 0) {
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
          // c'est pour ça qu'on a un observable ici
          const errorMsg = extractErrorMessage(err);
          return of({ status: LoadStatus.Error, error: errorMsg });
        }),
      )
      .subscribe((state) => this.stateSubject.next(state));
  }
}
