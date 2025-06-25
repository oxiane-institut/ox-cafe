import { AfterContentInit, Component, Input, OnInit } from '@angular/core';
import { translateWorkspaceStatus } from '../../../models/workspace-status';
import { NgClass } from '@angular/common';

@Component({
  selector: 'oxi-state-display',
  standalone: true,
  imports: [NgClass],
  templateUrl: './state-display.component.html',
  styleUrl: './state-display.component.css',
})
export class StateDisplayComponent implements AfterContentInit {
  ngAfterContentInit(): void {
    this.statusLabel = translateWorkspaceStatus(this.status);
  }
  @Input() status: string = 'UNKNOWN';
  @Input() text?: string;
  statusLabel!: string;

  getStateIcon(): string {
    switch (this.status.toUpperCase()) {
      case 'RUNNING':
        return 'bi-play-circle-fill';
      case 'STOPPED':
        return 'bi-stop-circle';
      case 'STARTING':
        return 'bi-hourglass-split';
      case 'STOPPING':
        return 'bi-hourglass-top';
      case 'FAILED':
        return 'bi-x-circle-fill';
      case 'DELETED':
        return 'bi-trash-fill';
      case 'PAUSED':
        return 'bi-pause-circle-fill';
      case 'PENDING':
        return 'bi-clock';
      default:
        return 'bi-question-circle';
    }
  }
}
