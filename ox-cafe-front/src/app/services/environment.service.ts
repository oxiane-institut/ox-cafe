import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, catchError, map, Observable, of } from 'rxjs';
import { EnvironmentPayload } from '../models/environment-payload.model';
import { EnvironmentDTO } from '../models/environment-dto.model';
import { extractErrorMessage } from '../utils/error-utils';
import { LoadStatus } from '../models/load-status.enum';
import { LoadState } from '../models/load-state.model';

@Injectable({ providedIn: 'root' })
export class EnvironmentService {
  private apiUrl = '/api/environments';

  constructor(private http: HttpClient) {}

  private updateState(
    status: LoadStatus,
    data: any = null,
    error: string = '',
  ): void {
    this.stateSubject.next({ status, data, error });
  }

  private stateSubject = new BehaviorSubject<LoadState<any>>({
    status: LoadStatus.Loading,
  });

  get state$() {
    return this.stateSubject.asObservable();
  }

  createEnvironment(payload: EnvironmentPayload): void {
    this.updateState(LoadStatus.Loading);

    this.http
      .post<EnvironmentDTO>(this.apiUrl, payload)
      .pipe(
        map(
          (data) =>
            ({ status: LoadStatus.Success, data }) as LoadState<EnvironmentDTO>,
        ),
        catchError((err) => {
          const errorMsg = extractErrorMessage(err);
          return of({
            status: LoadStatus.Error,
            error: errorMsg,
          } as LoadState<EnvironmentDTO>);
        }),
      )
      .subscribe((state) => this.stateSubject.next(state));
  }

  loadEnvironment(id: number): void {
    this.updateState(LoadStatus.Loading);

    this.http
      .get<EnvironmentDTO>(`${this.apiUrl}/${id}`)
      .pipe(
        map((data) => {
          if (!data) {
            return {
              status: LoadStatus.Empty,
            } as LoadState<EnvironmentDTO>;
          }
          return {
            status: LoadStatus.Success,
            data,
          } as LoadState<EnvironmentDTO>;
        }),
        catchError((err) => {
          const errorMsg = extractErrorMessage(err);
          return of({
            status: LoadStatus.Error,
            error: errorMsg,
          } as LoadState<EnvironmentDTO>);
        }),
      )
      .subscribe((state) => this.stateSubject.next(state));
  }

  loadEnvironments(): void {
    this.updateState(LoadStatus.Loading);

    this.http
      .get<EnvironmentDTO[]>(this.apiUrl)
      .pipe(
        map((data) => {
          if (data.length === 0) {
            return {
              status: LoadStatus.Empty,
            } as LoadState<EnvironmentDTO[]>;
          }
          return {
            status: LoadStatus.Success,
            data,
          } as LoadState<EnvironmentDTO[]>;
        }),
        catchError((err) => {
          const errorMsg = extractErrorMessage(err);
          return of({ status: LoadStatus.Error, error: errorMsg } as LoadState<
            EnvironmentDTO[]
          >);
        }),
      )
      .subscribe((state) => this.stateSubject.next(state));
  }
}
