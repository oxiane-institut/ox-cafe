import { Component, Input, OnInit } from '@angular/core';

@Component({
  selector: 'oxi-toast',
  standalone: true,
  imports: [],
  templateUrl: './toast.component.html',
  styleUrls: ['./toast.component.css'],
})
export class ToastComponent implements OnInit {
  ngOnInit(): void {
    console.log('ToastComponent');
  }
  @Input() text = '';
  @Input() type: 'success' | 'error' | 'warning' | 'info' = 'success';
  @Input() duration = 4000;
  @Input() position:
    | 'top-start'
    | 'top-center'
    | 'top-end'
    | 'bottom-start'
    | 'bottom-center'
    | 'bottom-end' = 'bottom-end';

  get typeClasses(): string {
    return (
      {
        success: 'text-bg-success',
        error: 'text-bg-danger',
        warning: 'text-bg-warning',
        info: 'text-bg-info',
      }[this.type] ?? 'text-bg-primary'
    );
  }

  get positionClasses(): string {
    const map: Record<string, string> = {
      'top-start': 'top-0 start-0',
      'top-center': 'top-0 start-50 translate-middle-x',
      'top-end': 'top-0 end-0',
      'bottom-start': 'bottom-0 start-0',
      'bottom-center': 'bottom-0 start-50 translate-middle-x',
      'bottom-end': 'bottom-0 end-0',
    };
    return map[this.position] ?? 'bottom-0 end-0';
  }
}
