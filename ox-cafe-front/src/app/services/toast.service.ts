import { Injectable } from '@angular/core';
import { Subject } from 'rxjs';

export type ToastType = 'success' | 'error' | 'warning' | 'info';

@Injectable({ providedIn: 'root' })
export class ToastService {
  private toastSubject = new Subject<{ text: string; type: ToastType }>();
  toastState$ = this.toastSubject.asObservable();

  show(text: string, type: ToastType = 'success') {
    console.log('show');
    this.toastSubject.next({ text, type });
  }
}
