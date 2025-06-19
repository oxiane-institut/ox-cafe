import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, catchError, map, Observable, of } from 'rxjs';
import { EnvironmentPayload } from '../models/environment-payload.model';
import { EnvironmentDTO } from '../models/dtos/environment-dto.model';
import { extractErrorMessage } from '../utils/error-utils';
import { LoadStatus } from '../models/enums/load-status.enum';
import { LoadState } from '../models/types/load-state.model';
import { Environment } from '../models/environment.model';
import {
  mapDtoToEnvironment,
  mapDtoToEnvironments,
} from '../mappers/environment.mapper';

@Injectable({ providedIn: 'root' })
export class EnvironmentService {
  private apiUrl = '/api/environments';

  constructor(private http: HttpClient) {}

  private stateSubject = new BehaviorSubject<LoadState<any>>({
    status: LoadStatus.Loading,
  });

  get state$() {
    return this.stateSubject.asObservable();
  }

  createEnvironment(payload: EnvironmentPayload): void {
    this.initState();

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
    this.initState();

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

  loadEnvironments(includeAbsent: boolean): void {
    this.initState();

    this.http
      .get<EnvironmentDTO[]>(`/api/environments?includeAbsent=${includeAbsent}`)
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

  initState() {
    this.updateState(LoadStatus.Loading);
  }

  private updateState(status: LoadStatus, data = null, error = ''): void {
    this.stateSubject.next({ status, data, error });
  }
}
