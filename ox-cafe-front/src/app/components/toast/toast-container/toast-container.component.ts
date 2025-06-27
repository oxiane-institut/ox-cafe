import { Component, OnInit, OnDestroy } from '@angular/core';
import { Subscription, timer } from 'rxjs';
import { ToastType, ToastService } from '../../../services/toast.service';
import { ToastComponent } from '../toast.component';

@Component({
  selector: 'oxi-toast-container',
  standalone: true,
  imports: [ToastComponent],
  templateUrl: './toast-container.component.html',
})
export class ToastContainerComponent implements OnInit, OnDestroy {
  text = '';
  type: ToastType = 'success';
  visible = false;
  duration = 4000;

  private sub?: Subscription;
  private hideTimer?: Subscription;

  constructor(private toastService: ToastService) {}

  ngOnInit() {
    this.sub = this.toastService.toastState$.subscribe(({ text, type }) => {
      console.log('ToastContainerComponent');
      console.log('text:', text);
      console.log('type', type);
      this.text = text;
      this.type = type;
      this.visible = true;

      this.hideTimer?.unsubscribe();

      this.hideTimer = timer(this.duration).subscribe(() => {
        this.visible = false;
      });
    });
  }

  ngOnDestroy() {
    this.sub?.unsubscribe();
    this.hideTimer?.unsubscribe();
  }
}
